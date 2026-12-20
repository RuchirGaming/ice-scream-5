package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.MediaFormatUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.common.Scopes;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private Surface dummySurface;
    private final VideoRendererEventListener.EventDispatcher eventDispatcher;
    private VideoFrameMetadataListener frameMetadataListener;
    private final VideoFrameReleaseHelper frameReleaseHelper;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastBufferPresentationTimeUs;
    private long lastRenderRealtimeUs;
    private final int maxDroppedFramesToNotify;
    private boolean mayRenderFirstFrameAfterEnableIfNotStarted;
    private boolean renderedFirstFrameAfterEnable;
    private boolean renderedFirstFrameAfterReset;
    private int reportedHeight;
    private float reportedPixelWidthHeightRatio;
    private int reportedUnappliedRotationDegrees;
    private int reportedWidth;
    private int scalingMode;
    private Surface surface;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;
    private int videoFrameProcessingOffsetCount;

    private static boolean isBufferLate(long j) {
        return j < -30000;
    }

    private static boolean isBufferVeryLate(long j) {
        return j < -500000;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return TAG;
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, 0L);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j) {
        this(context, mediaCodecSelector, j, null, null, -1);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, Handler handler, VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, false, handler, videoRendererEventListener, i);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, z, handler, videoRendererEventListener, i);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i) {
        super(2, factory, mediaCodecSelector, z, 30.0f);
        this.allowedJoiningTimeMs = j;
        this.maxDroppedFramesToNotify = i;
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.frameReleaseHelper = new VideoFrameReleaseHelper(applicationContext);
        this.eventDispatcher = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.deviceNeedsNoPostProcessWorkaround = deviceNeedsNoPostProcessWorkaround();
        this.joiningDeadlineMs = C.TIME_UNSET;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.scalingMode = 1;
        this.tunnelingAudioSessionId = 0;
        clearReportedVideoSize();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int supportsFormat(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        int i = 0;
        if (!MimeTypes.isVideo(format.sampleMimeType)) {
            return RendererCapabilities.CC.create(0);
        }
        boolean z = format.drmInitData != null;
        List<MediaCodecInfo> decoderInfos = getDecoderInfos(mediaCodecSelector, format, z, false);
        if (z && decoderInfos.isEmpty()) {
            decoderInfos = getDecoderInfos(mediaCodecSelector, format, false, false);
        }
        if (decoderInfos.isEmpty()) {
            return RendererCapabilities.CC.create(1);
        }
        if (!supportsFormatDrm(format)) {
            return RendererCapabilities.CC.create(2);
        }
        MediaCodecInfo mediaCodecInfo = decoderInfos.get(0);
        boolean zIsFormatSupported = mediaCodecInfo.isFormatSupported(format);
        int i2 = mediaCodecInfo.isSeamlessAdaptationSupported(format) ? 16 : 8;
        if (zIsFormatSupported) {
            List<MediaCodecInfo> decoderInfos2 = getDecoderInfos(mediaCodecSelector, format, z, true);
            if (!decoderInfos2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo2 = decoderInfos2.get(0);
                if (mediaCodecInfo2.isFormatSupported(format) && mediaCodecInfo2.isSeamlessAdaptationSupported(format)) {
                    i = 32;
                }
            }
        }
        return RendererCapabilities.CC.create(zIsFormatSupported ? 4 : 3, i2, i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return getDecoderInfos(mediaCodecSelector, format, z, this.tunneling);
    }

    private static List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException {
        Pair<Integer, Integer> codecProfileAndLevel;
        String str = format.sampleMimeType;
        if (str == null) {
            return Collections.emptyList();
        }
        List<MediaCodecInfo> decoderInfosSortedByFormatSupport = MediaCodecUtil.getDecoderInfosSortedByFormatSupport(mediaCodecSelector.getDecoderInfos(str, z, z2), format);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                decoderInfosSortedByFormatSupport.addAll(mediaCodecSelector.getDecoderInfos(MimeTypes.VIDEO_H265, z, z2));
            } else if (iIntValue == 512) {
                decoderInfosSortedByFormatSupport.addAll(mediaCodecSelector.getDecoderInfos(MimeTypes.VIDEO_H264, z, z2));
            }
        }
        return Collections.unmodifiableList(decoderInfosSortedByFormatSupport);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    protected void onEnabled(boolean z, boolean z2) throws ExoPlaybackException {
        super.onEnabled(z, z2);
        boolean z3 = getConfiguration().tunneling;
        Assertions.checkState((z3 && this.tunnelingAudioSessionId == 0) ? false : true);
        if (this.tunneling != z3) {
            this.tunneling = z3;
            releaseCodec();
        }
        this.eventDispatcher.enabled(this.decoderCounters);
        this.frameReleaseHelper.onEnabled();
        this.mayRenderFirstFrameAfterEnableIfNotStarted = z2;
        this.renderedFirstFrameAfterEnable = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    protected void onPositionReset(long j, boolean z) throws ExoPlaybackException {
        super.onPositionReset(j, z);
        clearRenderedFirstFrame();
        this.frameReleaseHelper.onPositionReset();
        this.lastBufferPresentationTimeUs = C.TIME_UNSET;
        this.initialPositionUs = C.TIME_UNSET;
        this.consecutiveDroppedFrameCount = 0;
        if (z) {
            setJoiningDeadlineMs();
        } else {
            this.joiningDeadlineMs = C.TIME_UNSET;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.renderedFirstFrameAfterReset || (((surface = this.dummySurface) != null && this.surface == surface) || getCodec() == null || this.tunneling))) {
            this.joiningDeadlineMs = C.TIME_UNSET;
            return true;
        }
        if (this.joiningDeadlineMs == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
        }
        this.joiningDeadlineMs = C.TIME_UNSET;
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    protected void onStarted() {
        super.onStarted();
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.totalVideoFrameProcessingOffsetUs = 0L;
        this.videoFrameProcessingOffsetCount = 0;
        this.frameReleaseHelper.onStarted();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    protected void onStopped() {
        this.joiningDeadlineMs = C.TIME_UNSET;
        maybeNotifyDroppedFrames();
        maybeNotifyVideoFrameProcessingOffset();
        this.frameReleaseHelper.onStopped();
        super.onStopped();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    protected void onDisabled() {
        clearReportedVideoSize();
        clearRenderedFirstFrame();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.frameReleaseHelper.onDisabled();
        this.tunnelingOnFrameRenderedListener = null;
        try {
            super.onDisabled();
        } finally {
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    protected void onReset() {
        try {
            super.onReset();
        } finally {
            Surface surface = this.dummySurface;
            if (surface != null) {
                if (this.surface == surface) {
                    this.surface = null;
                }
                this.dummySurface.release();
                this.dummySurface = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            setSurface((Surface) obj);
            return;
        }
        if (i == 4) {
            this.scalingMode = ((Integer) obj).intValue();
            MediaCodecAdapter codec = getCodec();
            if (codec != null) {
                codec.setVideoScalingMode(this.scalingMode);
                return;
            }
            return;
        }
        if (i == 6) {
            this.frameMetadataListener = (VideoFrameMetadataListener) obj;
            return;
        }
        if (i == 102) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.tunnelingAudioSessionId != iIntValue) {
                this.tunnelingAudioSessionId = iIntValue;
                if (this.tunneling) {
                    releaseCodec();
                    return;
                }
                return;
            }
            return;
        }
        super.handleMessage(i, obj);
    }

    private void setSurface(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.dummySurface;
            if (surface2 != null) {
                surface = surface2;
            } else {
                MediaCodecInfo codecInfo = getCodecInfo();
                if (codecInfo != null && shouldUseDummySurface(codecInfo)) {
                    surface = DummySurface.newInstanceV17(this.context, codecInfo.secure);
                    this.dummySurface = surface;
                }
            }
        }
        if (this.surface != surface) {
            this.surface = surface;
            this.frameReleaseHelper.onSurfaceChanged(surface);
            this.haveReportedFirstFrameRenderedForCurrentSurface = false;
            int state = getState();
            MediaCodecAdapter codec = getCodec();
            if (codec != null) {
                if (Util.SDK_INT >= 23 && surface != null && !this.codecNeedsSetOutputSurfaceWorkaround) {
                    setOutputSurfaceV23(codec, surface);
                } else {
                    releaseCodec();
                    maybeInitCodecOrBypass();
                }
            }
            if (surface != null && surface != this.dummySurface) {
                maybeRenotifyVideoSizeChanged();
                clearRenderedFirstFrame();
                if (state == 2) {
                    setJoiningDeadlineMs();
                    return;
                }
                return;
            }
            clearReportedVideoSize();
            clearRenderedFirstFrame();
            return;
        }
        if (surface == null || surface == this.dummySurface) {
            return;
        }
        maybeRenotifyVideoSizeChanged();
        maybeRenotifyRenderedFirstFrame();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return this.surface != null || shouldUseDummySurface(mediaCodecInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean getCodecNeedsEosPropagation() {
        return this.tunneling && Util.SDK_INT < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodecAdapter mediaCodecAdapter, Format format, MediaCrypto mediaCrypto, float f) {
        String str = mediaCodecInfo.codecMimeType;
        CodecMaxValues codecMaxValues = getCodecMaxValues(mediaCodecInfo, format, getStreamFormats());
        this.codecMaxValues = codecMaxValues;
        MediaFormat mediaFormat = getMediaFormat(format, str, codecMaxValues, f, this.deviceNeedsNoPostProcessWorkaround, this.tunneling ? this.tunnelingAudioSessionId : 0);
        if (this.surface == null) {
            if (!shouldUseDummySurface(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.dummySurface == null) {
                this.dummySurface = DummySurface.newInstanceV17(this.context, mediaCodecInfo.secure);
            }
            this.surface = this.dummySurface;
        }
        mediaCodecAdapter.configure(mediaFormat, this.surface, mediaCrypto, 0);
        if (Util.SDK_INT < 23 || !this.tunneling) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(mediaCodecAdapter);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i = decoderReuseEvaluationCanReuseCodec.discardReasons;
        if (format2.width > this.codecMaxValues.width || format2.height > this.codecMaxValues.height) {
            i |= 256;
        }
        if (getMaxInputSize(mediaCodecInfo, format2) > this.codecMaxValues.inputSize) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.name, format, format2, i2 != 0 ? 0 : decoderReuseEvaluationCanReuseCodec.result, i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.buffersInCodecCount = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public void setPlaybackSpeed(float f, float f2) throws ExoPlaybackException {
        super.setPlaybackSpeed(f, f2);
        this.frameReleaseHelper.onPlaybackSpeed(f);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected float getCodecOperatingRateV23(float f, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f2 = format2.frameRate;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onCodecInitialized(String str, long j, long j2) {
        this.eventDispatcher.decoderInitialized(str, j, j2);
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
        this.codecHandlesHdr10PlusOutOfBandMetadata = ((MediaCodecInfo) Assertions.checkNotNull(getCodecInfo())).isHdr10PlusOutOfBandMetadataSupported();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onCodecReleased(String str) {
        this.eventDispatcher.decoderReleased(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected DecoderReuseEvaluation onInputFormatChanged(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluationOnInputFormatChanged = super.onInputFormatChanged(formatHolder);
        this.eventDispatcher.inputFormatChanged(formatHolder.format, decoderReuseEvaluationOnInputFormatChanged);
        return decoderReuseEvaluationOnInputFormatChanged;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (!this.tunneling) {
            this.buffersInCodecCount++;
        }
        if (Util.SDK_INT >= 23 || !this.tunneling) {
            return;
        }
        onProcessedTunneledBuffer(decoderInputBuffer.timeUs);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onOutputFormatChanged(Format format, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        MediaCodecAdapter codec = getCodec();
        if (codec != null) {
            codec.setVideoScalingMode(this.scalingMode);
        }
        if (this.tunneling) {
            this.currentWidth = format.width;
            this.currentHeight = format.height;
        } else {
            Assertions.checkNotNull(mediaFormat);
            boolean z = mediaFormat.containsKey(KEY_CROP_RIGHT) && mediaFormat.containsKey(KEY_CROP_LEFT) && mediaFormat.containsKey(KEY_CROP_BOTTOM) && mediaFormat.containsKey(KEY_CROP_TOP);
            if (z) {
                integer = (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1;
            } else {
                integer = mediaFormat.getInteger("width");
            }
            this.currentWidth = integer;
            if (z) {
                integer2 = (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1;
            } else {
                integer2 = mediaFormat.getInteger("height");
            }
            this.currentHeight = integer2;
        }
        this.currentPixelWidthHeightRatio = format.pixelWidthHeightRatio;
        if (Util.SDK_INT >= 21) {
            if (format.rotationDegrees == 90 || format.rotationDegrees == 270) {
                int i = this.currentWidth;
                this.currentWidth = this.currentHeight;
                this.currentHeight = i;
                this.currentPixelWidthHeightRatio = 1.0f / this.currentPixelWidthHeightRatio;
            }
        } else {
            this.currentUnappliedRotationDegrees = format.rotationDegrees;
        }
        this.frameReleaseHelper.onFormatChanged(format.frameRate);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.supplementalData);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    setHdr10PlusInfoV29(getCodec(), bArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean processOutputBuffer(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        Assertions.checkNotNull(mediaCodecAdapter);
        if (this.initialPositionUs == C.TIME_UNSET) {
            this.initialPositionUs = j;
        }
        if (j3 != this.lastBufferPresentationTimeUs) {
            this.frameReleaseHelper.onNextFrame(j3);
            this.lastBufferPresentationTimeUs = j3;
        }
        long outputStreamOffsetUs = getOutputStreamOffsetUs();
        long j4 = j3 - outputStreamOffsetUs;
        if (z && !z2) {
            skipOutputBuffer(mediaCodecAdapter, i, j4);
            return true;
        }
        double playbackSpeed = getPlaybackSpeed();
        boolean z3 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        double d = j3 - j;
        Double.isNaN(d);
        Double.isNaN(playbackSpeed);
        long j5 = (long) (d / playbackSpeed);
        if (z3) {
            j5 -= jElapsedRealtime - j2;
        }
        if (this.surface == this.dummySurface) {
            if (!isBufferLate(j5)) {
                return false;
            }
            skipOutputBuffer(mediaCodecAdapter, i, j4);
            updateVideoFrameProcessingOffsetCounters(j5);
            return true;
        }
        if (this.joiningDeadlineMs == C.TIME_UNSET && j >= outputStreamOffsetUs && ((this.renderedFirstFrameAfterEnable ? !this.renderedFirstFrameAfterReset : !(!z3 && !this.mayRenderFirstFrameAfterEnableIfNotStarted)) || (z3 && shouldForceRenderOutputBuffer(j5, jElapsedRealtime - this.lastRenderRealtimeUs)))) {
            long jNanoTime = System.nanoTime();
            notifyFrameMetadataListener(j4, jNanoTime, format);
            if (Util.SDK_INT >= 21) {
                renderOutputBufferV21(mediaCodecAdapter, i, j4, jNanoTime);
            } else {
                renderOutputBuffer(mediaCodecAdapter, i, j4);
            }
            updateVideoFrameProcessingOffsetCounters(j5);
            return true;
        }
        if (z3 && j != this.initialPositionUs) {
            long jNanoTime2 = System.nanoTime();
            long jAdjustReleaseTime = this.frameReleaseHelper.adjustReleaseTime((j5 * 1000) + jNanoTime2);
            long j6 = (jAdjustReleaseTime - jNanoTime2) / 1000;
            boolean z4 = this.joiningDeadlineMs != C.TIME_UNSET;
            if (shouldDropBuffersToKeyframe(j6, j2, z2) && maybeDropBuffersToKeyframe(j, z4)) {
                return false;
            }
            if (shouldDropOutputBuffer(j6, j2, z2)) {
                if (z4) {
                    skipOutputBuffer(mediaCodecAdapter, i, j4);
                } else {
                    dropOutputBuffer(mediaCodecAdapter, i, j4);
                }
                updateVideoFrameProcessingOffsetCounters(j6);
                return true;
            }
            if (Util.SDK_INT >= 21) {
                if (j6 < 50000) {
                    notifyFrameMetadataListener(j4, jAdjustReleaseTime, format);
                    renderOutputBufferV21(mediaCodecAdapter, i, j4, jAdjustReleaseTime);
                    updateVideoFrameProcessingOffsetCounters(j6);
                    return true;
                }
            } else if (j6 < 30000) {
                if (j6 > 11000) {
                    try {
                        Thread.sleep((j6 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                notifyFrameMetadataListener(j4, jAdjustReleaseTime, format);
                renderOutputBuffer(mediaCodecAdapter, i, j4);
                updateVideoFrameProcessingOffsetCounters(j6);
                return true;
            }
        }
        return false;
    }

    private void notifyFrameMetadataListener(long j, long j2, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.onVideoFrameAboutToBeRendered(j, j2, format, getCodecOutputMediaFormat());
        }
    }

    protected void onProcessedTunneledBuffer(long j) throws ExoPlaybackException {
        updateOutputFormatForTime(j);
        maybeNotifyVideoSizeChanged();
        this.decoderCounters.renderedOutputBufferCount++;
        maybeNotifyRenderedFirstFrame();
        onProcessedOutputBuffer(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProcessedTunneledEndOfStream() {
        setPendingOutputEndOfStream();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onProcessedOutputBuffer(long j) {
        super.onProcessedOutputBuffer(j);
        if (this.tunneling) {
            return;
        }
        this.buffersInCodecCount--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void onProcessedStreamChange() {
        super.onProcessedStreamChange();
        clearRenderedFirstFrame();
    }

    protected boolean shouldDropOutputBuffer(long j, long j2, boolean z) {
        return isBufferLate(j) && !z;
    }

    protected boolean shouldDropBuffersToKeyframe(long j, long j2, boolean z) {
        return isBufferVeryLate(j) && !z;
    }

    protected boolean shouldForceRenderOutputBuffer(long j, long j2) {
        return isBufferLate(j) && j2 > 100000;
    }

    protected void skipOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, false);
        TraceUtil.endSection();
        this.decoderCounters.skippedOutputBufferCount++;
    }

    protected void dropOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, false);
        TraceUtil.endSection();
        updateDroppedBufferCounters(1);
    }

    protected boolean maybeDropBuffersToKeyframe(long j, boolean z) throws ExoPlaybackException {
        int iSkipSource = skipSource(j);
        if (iSkipSource == 0) {
            return false;
        }
        this.decoderCounters.droppedToKeyframeCount++;
        int i = this.buffersInCodecCount + iSkipSource;
        if (z) {
            this.decoderCounters.skippedOutputBufferCount += i;
        } else {
            updateDroppedBufferCounters(i);
        }
        flushOrReinitializeCodec();
        return true;
    }

    protected void updateDroppedBufferCounters(int i) {
        this.decoderCounters.droppedBufferCount += i;
        this.droppedFrames += i;
        this.consecutiveDroppedFrameCount += i;
        this.decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(this.consecutiveDroppedFrameCount, this.decoderCounters.maxConsecutiveDroppedBufferCount);
        int i2 = this.maxDroppedFramesToNotify;
        if (i2 <= 0 || this.droppedFrames < i2) {
            return;
        }
        maybeNotifyDroppedFrames();
    }

    protected void updateVideoFrameProcessingOffsetCounters(long j) {
        this.decoderCounters.addVideoFrameProcessingOffset(j);
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    protected void renderOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, true);
        TraceUtil.endSection();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        maybeNotifyRenderedFirstFrame();
    }

    protected void renderOutputBufferV21(MediaCodecAdapter mediaCodecAdapter, int i, long j, long j2) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, j2);
        TraceUtil.endSection();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        maybeNotifyRenderedFirstFrame();
    }

    private boolean shouldUseDummySurface(MediaCodecInfo mediaCodecInfo) {
        return Util.SDK_INT >= 23 && !this.tunneling && !codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) && (!mediaCodecInfo.secure || DummySurface.isSecureSupported(this.context));
    }

    private void setJoiningDeadlineMs() {
        this.joiningDeadlineMs = this.allowedJoiningTimeMs > 0 ? SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs : C.TIME_UNSET;
    }

    private void clearRenderedFirstFrame() {
        MediaCodecAdapter codec;
        this.renderedFirstFrameAfterReset = false;
        if (Util.SDK_INT < 23 || !this.tunneling || (codec = getCodec()) == null) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(codec);
    }

    void maybeNotifyRenderedFirstFrame() {
        this.renderedFirstFrameAfterEnable = true;
        if (this.renderedFirstFrameAfterReset) {
            return;
        }
        this.renderedFirstFrameAfterReset = true;
        this.eventDispatcher.renderedFirstFrame(this.surface);
        this.haveReportedFirstFrameRenderedForCurrentSurface = true;
    }

    private void maybeRenotifyRenderedFirstFrame() {
        if (this.haveReportedFirstFrameRenderedForCurrentSurface) {
            this.eventDispatcher.renderedFirstFrame(this.surface);
        }
    }

    private void clearReportedVideoSize() {
        this.reportedWidth = -1;
        this.reportedHeight = -1;
        this.reportedPixelWidthHeightRatio = -1.0f;
        this.reportedUnappliedRotationDegrees = -1;
    }

    private void maybeNotifyVideoSizeChanged() {
        if (this.currentWidth == -1 && this.currentHeight == -1) {
            return;
        }
        if (this.reportedWidth == this.currentWidth && this.reportedHeight == this.currentHeight && this.reportedUnappliedRotationDegrees == this.currentUnappliedRotationDegrees && this.reportedPixelWidthHeightRatio == this.currentPixelWidthHeightRatio) {
            return;
        }
        this.eventDispatcher.videoSizeChanged(this.currentWidth, this.currentHeight, this.currentUnappliedRotationDegrees, this.currentPixelWidthHeightRatio);
        this.reportedWidth = this.currentWidth;
        this.reportedHeight = this.currentHeight;
        this.reportedUnappliedRotationDegrees = this.currentUnappliedRotationDegrees;
        this.reportedPixelWidthHeightRatio = this.currentPixelWidthHeightRatio;
    }

    private void maybeRenotifyVideoSizeChanged() {
        if (this.reportedWidth == -1 && this.reportedHeight == -1) {
            return;
        }
        this.eventDispatcher.videoSizeChanged(this.reportedWidth, this.reportedHeight, this.reportedUnappliedRotationDegrees, this.reportedPixelWidthHeightRatio);
    }

    private void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.droppedFrames(this.droppedFrames, jElapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = jElapsedRealtime;
        }
    }

    private void maybeNotifyVideoFrameProcessingOffset() {
        int i = this.videoFrameProcessingOffsetCount;
        if (i != 0) {
            this.eventDispatcher.reportVideoFrameProcessingOffset(this.totalVideoFrameProcessingOffsetUs, i);
            this.totalVideoFrameProcessingOffsetUs = 0L;
            this.videoFrameProcessingOffsetCount = 0;
        }
    }

    private static void setHdr10PlusInfoV29(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.setParameters(bundle);
    }

    protected void setOutputSurfaceV23(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.setOutputSurface(surface);
    }

    private static void configureTunnelingV21(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    protected MediaFormat getMediaFormat(Format format, String str, CodecMaxValues codecMaxValues, float f, boolean z, int i) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.width);
        mediaFormat.setInteger("max-height", codecMaxValues.height);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", codecMaxValues.inputSize);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            configureTunnelingV21(mediaFormat, i);
        }
        return mediaFormat;
    }

    protected CodecMaxValues getCodecMaxValues(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int codecMaxInputSize;
        int iMax = format.width;
        int iMax2 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (maxInputSize != -1 && (codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format.sampleMimeType, format.width, format.height)) != -1) {
                maxInputSize = Math.min((int) (maxInputSize * INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR), codecMaxInputSize);
            }
            return new CodecMaxValues(iMax, iMax2, maxInputSize);
        }
        int length = formatArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            Format formatBuild = formatArr[i];
            if (format.colorInfo != null && formatBuild.colorInfo == null) {
                formatBuild = formatBuild.buildUpon().setColorInfo(format.colorInfo).build();
            }
            if (mediaCodecInfo.canReuseCodec(format, formatBuild).result != 0) {
                z |= formatBuild.width == -1 || formatBuild.height == -1;
                iMax = Math.max(iMax, formatBuild.width);
                iMax2 = Math.max(iMax2, formatBuild.height);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, formatBuild));
            }
        }
        if (z) {
            Log.w(TAG, "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point codecMaxSize = getCodecMaxSize(mediaCodecInfo, format);
            if (codecMaxSize != null) {
                iMax = Math.max(iMax, codecMaxSize.x);
                iMax2 = Math.max(iMax2, codecMaxSize.y);
                maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize(mediaCodecInfo, format.sampleMimeType, iMax, iMax2));
                Log.w(TAG, "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new CodecMaxValues(iMax, iMax2, maxInputSize);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException createDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.surface);
    }

    private static Point getCodecMaxSize(MediaCodecInfo mediaCodecInfo, Format format) {
        boolean z = format.height > format.width;
        int i = z ? format.height : format.width;
        int i2 = z ? format.width : format.height;
        float f = i2 / i;
        for (int i3 : STANDARD_LONG_EDGE_VIDEO_PX) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                break;
            }
            if (Util.SDK_INT >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point pointAlignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i5, i3);
                if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, format.frameRate)) {
                    return pointAlignVideoSizeV21;
                }
            } else {
                try {
                    int iCeilDivide = Util.ceilDivide(i3, 16) * 16;
                    int iCeilDivide2 = Util.ceilDivide(i4, 16) * 16;
                    if (iCeilDivide * iCeilDivide2 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                        int i6 = z ? iCeilDivide2 : iCeilDivide;
                        if (!z) {
                            iCeilDivide = iCeilDivide2;
                        }
                        return new Point(i6, iCeilDivide);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    protected static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize != -1) {
            int size = format.initializationData.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                length += format.initializationData.get(i).length;
            }
            return format.maxInputSize + length;
        }
        return getCodecMaxInputSize(mediaCodecInfo, format.sampleMimeType, format.width, format.height);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    private static int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        int iCeilDivide;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iCeilDivide = i * i2;
                i3 = 2;
                return (iCeilDivide * 3) / (i3 * 2);
            case "video/dolby-vision":
            case "video/avc":
                if ("BRAVIA 4K 2015".equals(Util.MODEL) || ("Amazon".equals(Util.MANUFACTURER) && ("KFSOWI".equals(Util.MODEL) || ("AFTS".equals(Util.MODEL) && mediaCodecInfo.secure)))) {
                    return -1;
                }
                iCeilDivide = Util.ceilDivide(i, 16) * Util.ceilDivide(i2, 16) * 16 * 16;
                i3 = 2;
                return (iCeilDivide * 3) / (i3 * 2);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iCeilDivide = i * i2;
                return (iCeilDivide * 3) / (i3 * 2);
            default:
                return -1;
        }
    }

    private static boolean deviceNeedsNoPostProcessWorkaround() {
        return "NVIDIA".equals(Util.MANUFACTURER);
    }

    protected boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                deviceNeedsSetOutputSurfaceWorkaround = evaluateDeviceNeedsSetOutputSurfaceWorkaround();
                evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    protected Surface getSurface() {
        return this.surface;
    }

    protected static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            this.inputSize = i3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:462:0x0704  */
    private static boolean evaluateDeviceNeedsSetOutputSurfaceWorkaround() {
        byte b = 4;
        byte b2 = -1;
        if (Util.SDK_INT <= 28) {
            switch (Util.DEVICE) {
                case "dangal":
                case "dangalUHD":
                case "dangalFHD":
                case "magnolia":
                case "machuca":
                case "once":
                case "oneday":
                    return true;
            }
        }
        if (Util.SDK_INT <= 27 && "HWEML".equals(Util.DEVICE)) {
            return true;
        }
        if (Util.SDK_INT <= 26) {
            String str = Util.DEVICE;
            switch (str.hashCode()) {
                case -2144781245:
                    if (!str.equals("GIONEE_SWW1609")) {
                        b = -1;
                    } else {
                        b = 54;
                    }
                    break;
                case -2144781185:
                    if (!str.equals("GIONEE_SWW1627")) {
                        b = -1;
                    } else {
                        b = 55;
                    }
                    break;
                case -2144781160:
                    if (!str.equals("GIONEE_SWW1631")) {
                        b = -1;
                    } else {
                        b = 56;
                    }
                    break;
                case -2097309513:
                    if (!str.equals("K50a40")) {
                        b = -1;
                    } else {
                        b = 74;
                    }
                    break;
                case -2022874474:
                    if (!str.equals("CP8676_I02")) {
                        b = -1;
                    } else {
                        b = Ascii.SYN;
                    }
                    break;
                case -1978993182:
                    if (!str.equals("NX541J")) {
                        b = -1;
                    } else {
                        b = 89;
                    }
                    break;
                case -1978990237:
                    if (!str.equals("NX573J")) {
                        b = -1;
                    } else {
                        b = 90;
                    }
                    break;
                case -1936688988:
                    if (!str.equals("PGN528")) {
                        b = -1;
                    } else {
                        b = 101;
                    }
                    break;
                case -1936688066:
                    if (!str.equals("PGN610")) {
                        b = -1;
                    } else {
                        b = 102;
                    }
                    break;
                case -1936688065:
                    if (!str.equals("PGN611")) {
                        b = -1;
                    } else {
                        b = 103;
                    }
                    break;
                case -1931988508:
                    if (!str.equals("AquaPowerM")) {
                        b = -1;
                    } else {
                        b = Ascii.CR;
                    }
                    break;
                case -1885099851:
                    if (!str.equals("RAIJIN")) {
                        b = -1;
                    } else {
                        b = 116;
                    }
                    break;
                case -1696512866:
                    if (!str.equals("XT1663")) {
                        b = -1;
                    } else {
                        b = 137;
                    }
                    break;
                case -1680025915:
                    if (!str.equals("ComioS1")) {
                        b = -1;
                    } else {
                        b = Ascii.NAK;
                    }
                    break;
                case -1615810839:
                    if (!str.equals("Phantom6")) {
                        b = -1;
                    } else {
                        b = 104;
                    }
                    break;
                case -1600724499:
                    if (!str.equals("pacificrim")) {
                        b = -1;
                    } else {
                        b = 95;
                    }
                    break;
                case -1554255044:
                    if (!str.equals("vernee_M5")) {
                        b = -1;
                    } else {
                        b = 130;
                    }
                    break;
                case -1481772737:
                    if (!str.equals("panell_dl")) {
                        b = -1;
                    } else {
                        b = 97;
                    }
                    break;
                case -1481772730:
                    if (!str.equals("panell_ds")) {
                        b = -1;
                    } else {
                        b = 98;
                    }
                    break;
                case -1481772729:
                    if (!str.equals("panell_dt")) {
                        b = -1;
                    } else {
                        b = 99;
                    }
                    break;
                case -1320080169:
                    if (!str.equals("GiONEE_GBL7319")) {
                        b = -1;
                    } else {
                        b = 52;
                    }
                    break;
                case -1217592143:
                    if (!str.equals("BRAVIA_ATV2")) {
                        b = -1;
                    } else {
                        b = Ascii.DC2;
                    }
                    break;
                case -1180384755:
                    if (!str.equals("iris60")) {
                        b = -1;
                    } else {
                        b = 70;
                    }
                    break;
                case -1139198265:
                    if (!str.equals("Slate_Pro")) {
                        b = -1;
                    } else {
                        b = 118;
                    }
                    break;
                case -1052835013:
                    if (!str.equals("namath")) {
                        b = -1;
                    } else {
                        b = 87;
                    }
                    break;
                case -993250464:
                    if (!str.equals("A10-70F")) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case -993250458:
                    if (!str.equals("A10-70L")) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case -965403638:
                    if (!str.equals("s905x018")) {
                        b = -1;
                    } else {
                        b = 120;
                    }
                    break;
                case -958336948:
                    if (!str.equals("ELUGA_Ray_X")) {
                        b = -1;
                    } else {
                        b = 34;
                    }
                    break;
                case -879245230:
                    if (!str.equals("tcl_eu")) {
                        b = -1;
                    } else {
                        b = 126;
                    }
                    break;
                case -842500323:
                    if (!str.equals("nicklaus_f")) {
                        b = -1;
                    } else {
                        b = 88;
                    }
                    break;
                case -821392978:
                    if (!str.equals("A7000-a")) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case -797483286:
                    if (!str.equals("SVP-DTV15")) {
                        b = -1;
                    } else {
                        b = 119;
                    }
                    break;
                case -794946968:
                    if (!str.equals("watson")) {
                        b = -1;
                    } else {
                        b = 131;
                    }
                    break;
                case -788334647:
                    if (!str.equals("whyred")) {
                        b = -1;
                    } else {
                        b = 132;
                    }
                    break;
                case -782144577:
                    if (!str.equals("OnePlus5T")) {
                        b = -1;
                    } else {
                        b = 91;
                    }
                    break;
                case -575125681:
                    if (!str.equals("GiONEE_CBL7513")) {
                        b = -1;
                    } else {
                        b = 51;
                    }
                    break;
                case -521118391:
                    if (!str.equals("GIONEE_GBL7360")) {
                        b = -1;
                    } else {
                        b = 53;
                    }
                    break;
                case -430914369:
                    if (!str.equals("Pixi4-7_3G")) {
                        b = -1;
                    } else {
                        b = 105;
                    }
                    break;
                case -290434366:
                    if (!str.equals("taido_row")) {
                        b = -1;
                    } else {
                        b = 121;
                    }
                    break;
                case -282781963:
                    if (!str.equals("BLACK-1X")) {
                        b = -1;
                    } else {
                        b = 17;
                    }
                    break;
                case -277133239:
                    if (!str.equals("Z12_PRO")) {
                        b = -1;
                    } else {
                        b = 138;
                    }
                    break;
                case -173639913:
                    if (!str.equals("ELUGA_A3_Pro")) {
                        b = -1;
                    } else {
                        b = Ascii.US;
                    }
                    break;
                case -56598463:
                    if (!str.equals("woods_fn")) {
                        b = -1;
                    } else {
                        b = 134;
                    }
                    break;
                case 2126:
                    if (!str.equals("C1")) {
                        b = -1;
                    } else {
                        b = Ascii.DC4;
                    }
                    break;
                case 2564:
                    if (!str.equals("Q5")) {
                        b = -1;
                    } else {
                        b = 113;
                    }
                    break;
                case 2715:
                    if (!str.equals("V1")) {
                        b = -1;
                    } else {
                        b = 127;
                    }
                    break;
                case 2719:
                    if (!str.equals("V5")) {
                        b = -1;
                    } else {
                        b = 129;
                    }
                    break;
                case 3091:
                    if (!str.equals("b5")) {
                        b = -1;
                    } else {
                        b = Ascii.DLE;
                    }
                    break;
                case 3483:
                    if (!str.equals("mh")) {
                        b = -1;
                    } else {
                        b = 84;
                    }
                    break;
                case 73405:
                    if (!str.equals("JGZ")) {
                        b = -1;
                    } else {
                        b = 73;
                    }
                    break;
                case 75537:
                    if (!str.equals("M04")) {
                        b = -1;
                    } else {
                        b = 79;
                    }
                    break;
                case 75739:
                    if (!str.equals("M5c")) {
                        b = -1;
                    } else {
                        b = 80;
                    }
                    break;
                case 76779:
                    if (!str.equals("MX6")) {
                        b = -1;
                    } else {
                        b = 86;
                    }
                    break;
                case 78669:
                    if (!str.equals("P85")) {
                        b = -1;
                    } else {
                        b = 94;
                    }
                    break;
                case 79305:
                    if (!str.equals("PLE")) {
                        b = -1;
                    } else {
                        b = 107;
                    }
                    break;
                case 80618:
                    if (!str.equals("QX1")) {
                        b = -1;
                    } else {
                        b = 115;
                    }
                    break;
                case 88274:
                    if (!str.equals("Z80")) {
                        b = -1;
                    } else {
                        b = 139;
                    }
                    break;
                case 98846:
                    if (!str.equals("cv1")) {
                        b = -1;
                    } else {
                        b = Ascii.SUB;
                    }
                    break;
                case 98848:
                    if (!str.equals("cv3")) {
                        b = -1;
                    } else {
                        b = Ascii.ESC;
                    }
                    break;
                case 99329:
                    if (!str.equals("deb")) {
                        b = -1;
                    } else {
                        b = Ascii.FS;
                    }
                    break;
                case 101481:
                    if (!str.equals("flo")) {
                        b = -1;
                    } else {
                        b = 49;
                    }
                    break;
                case 1513190:
                    if (!str.equals("1601")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 1514184:
                    if (!str.equals("1713")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 1514185:
                    if (!str.equals("1714")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 2133089:
                    if (!str.equals("F01H")) {
                        b = -1;
                    } else {
                        b = 36;
                    }
                    break;
                case 2133091:
                    if (!str.equals("F01J")) {
                        b = -1;
                    } else {
                        b = 37;
                    }
                    break;
                case 2133120:
                    if (!str.equals("F02H")) {
                        b = -1;
                    } else {
                        b = 38;
                    }
                    break;
                case 2133151:
                    if (!str.equals("F03H")) {
                        b = -1;
                    } else {
                        b = 39;
                    }
                    break;
                case 2133182:
                    if (!str.equals("F04H")) {
                        b = -1;
                    } else {
                        b = 40;
                    }
                    break;
                case 2133184:
                    if (!str.equals("F04J")) {
                        b = -1;
                    } else {
                        b = 41;
                    }
                    break;
                case 2436959:
                    if (!str.equals("P681")) {
                        b = -1;
                    } else {
                        b = 93;
                    }
                    break;
                case 2463773:
                    if (!str.equals("Q350")) {
                        b = -1;
                    } else {
                        b = 109;
                    }
                    break;
                case 2464648:
                    if (!str.equals("Q427")) {
                        b = -1;
                    } else {
                        b = 111;
                    }
                    break;
                case 2689555:
                    if (!str.equals("XE2X")) {
                        b = -1;
                    } else {
                        b = 136;
                    }
                    break;
                case 3154429:
                    if (!str.equals("fugu")) {
                        b = -1;
                    } else {
                        b = 50;
                    }
                    break;
                case 3284551:
                    if (!str.equals("kate")) {
                        b = -1;
                    } else {
                        b = 75;
                    }
                    break;
                case 3351335:
                    if (!str.equals("mido")) {
                        b = -1;
                    } else {
                        b = 85;
                    }
                    break;
                case 3386211:
                    if (!str.equals("p212")) {
                        b = -1;
                    } else {
                        b = 92;
                    }
                    break;
                case 41325051:
                    if (!str.equals("MEIZU_M5")) {
                        b = -1;
                    } else {
                        b = 83;
                    }
                    break;
                case 51349633:
                    if (!str.equals("601LV")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 51350594:
                    if (!str.equals("602LV")) {
                        b = -1;
                    }
                    break;
                case 55178625:
                    if (!str.equals("Aura_Note_2")) {
                        b = -1;
                    } else {
                        b = Ascii.SI;
                    }
                    break;
                case 61542055:
                    if (!str.equals("A1601")) {
                        b = -1;
                    } else {
                        b = 7;
                    }
                    break;
                case 65355429:
                    if (!str.equals("E5643")) {
                        b = -1;
                    } else {
                        b = Ascii.RS;
                    }
                    break;
                case 66214468:
                    if (!str.equals("F3111")) {
                        b = -1;
                    } else {
                        b = 42;
                    }
                    break;
                case 66214470:
                    if (!str.equals("F3113")) {
                        b = -1;
                    } else {
                        b = 43;
                    }
                    break;
                case 66214473:
                    if (!str.equals("F3116")) {
                        b = -1;
                    } else {
                        b = 44;
                    }
                    break;
                case 66215429:
                    if (!str.equals("F3211")) {
                        b = -1;
                    } else {
                        b = 45;
                    }
                    break;
                case 66215431:
                    if (!str.equals("F3213")) {
                        b = -1;
                    } else {
                        b = 46;
                    }
                    break;
                case 66215433:
                    if (!str.equals("F3215")) {
                        b = -1;
                    } else {
                        b = 47;
                    }
                    break;
                case 66216390:
                    if (!str.equals("F3311")) {
                        b = -1;
                    } else {
                        b = 48;
                    }
                    break;
                case 76402249:
                    if (!str.equals("PRO7S")) {
                        b = -1;
                    } else {
                        b = 108;
                    }
                    break;
                case 76404105:
                    if (!str.equals("Q4260")) {
                        b = -1;
                    } else {
                        b = 110;
                    }
                    break;
                case 76404911:
                    if (!str.equals("Q4310")) {
                        b = -1;
                    } else {
                        b = 112;
                    }
                    break;
                case 80963634:
                    if (!str.equals("V23GB")) {
                        b = -1;
                    } else {
                        b = 128;
                    }
                    break;
                case 82882791:
                    if (!str.equals("X3_HK")) {
                        b = -1;
                    } else {
                        b = 135;
                    }
                    break;
                case 98715550:
                    if (!str.equals("i9031")) {
                        b = -1;
                    } else {
                        b = 67;
                    }
                    break;
                case 101370885:
                    if (!str.equals("l5460")) {
                        b = -1;
                    } else {
                        b = 76;
                    }
                    break;
                case 102844228:
                    if (!str.equals("le_x6")) {
                        b = -1;
                    } else {
                        b = 77;
                    }
                    break;
                case 165221241:
                    if (!str.equals("A2016a40")) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case 182191441:
                    if (!str.equals("CPY83_I00")) {
                        b = -1;
                    } else {
                        b = Ascii.EM;
                    }
                    break;
                case 245388979:
                    if (!str.equals("marino_f")) {
                        b = -1;
                    } else {
                        b = 82;
                    }
                    break;
                case 287431619:
                    if (!str.equals("griffin")) {
                        b = -1;
                    } else {
                        b = 60;
                    }
                    break;
                case 307593612:
                    if (!str.equals("A7010a48")) {
                        b = -1;
                    } else {
                        b = Ascii.VT;
                    }
                    break;
                case 308517133:
                    if (!str.equals("A7020a48")) {
                        b = -1;
                    } else {
                        b = Ascii.FF;
                    }
                    break;
                case 316215098:
                    if (!str.equals("TB3-730F")) {
                        b = -1;
                    } else {
                        b = 122;
                    }
                    break;
                case 316215116:
                    if (!str.equals("TB3-730X")) {
                        b = -1;
                    } else {
                        b = 123;
                    }
                    break;
                case 316246811:
                    if (!str.equals("TB3-850F")) {
                        b = -1;
                    } else {
                        b = 124;
                    }
                    break;
                case 316246818:
                    if (!str.equals("TB3-850M")) {
                        b = -1;
                    } else {
                        b = 125;
                    }
                    break;
                case 407160593:
                    if (!str.equals("Pixi5-10_4G")) {
                        b = -1;
                    } else {
                        b = 106;
                    }
                    break;
                case 507412548:
                    if (!str.equals("QM16XE_U")) {
                        b = -1;
                    } else {
                        b = 114;
                    }
                    break;
                case 793982701:
                    if (!str.equals("GIONEE_WBL5708")) {
                        b = -1;
                    } else {
                        b = 57;
                    }
                    break;
                case 794038622:
                    if (!str.equals("GIONEE_WBL7365")) {
                        b = -1;
                    } else {
                        b = 58;
                    }
                    break;
                case 794040393:
                    if (!str.equals("GIONEE_WBL7519")) {
                        b = -1;
                    } else {
                        b = 59;
                    }
                    break;
                case 835649806:
                    if (!str.equals("manning")) {
                        b = -1;
                    } else {
                        b = 81;
                    }
                    break;
                case 917340916:
                    if (!str.equals("A7000plus")) {
                        b = -1;
                    } else {
                        b = 10;
                    }
                    break;
                case 958008161:
                    if (!str.equals("j2xlteins")) {
                        b = -1;
                    } else {
                        b = 72;
                    }
                    break;
                case 1060579533:
                    if (!str.equals("panell_d")) {
                        b = -1;
                    } else {
                        b = 96;
                    }
                    break;
                case 1150207623:
                    if (!str.equals("LS-5017")) {
                        b = -1;
                    } else {
                        b = 78;
                    }
                    break;
                case 1176899427:
                    if (!str.equals("itel_S41")) {
                        b = -1;
                    } else {
                        b = 71;
                    }
                    break;
                case 1280332038:
                    if (!str.equals("hwALE-H")) {
                        b = -1;
                    } else {
                        b = 62;
                    }
                    break;
                case 1306947716:
                    if (!str.equals("EverStar_S")) {
                        b = -1;
                    } else {
                        b = 35;
                    }
                    break;
                case 1349174697:
                    if (!str.equals("htc_e56ml_dtul")) {
                        b = -1;
                    } else {
                        b = 61;
                    }
                    break;
                case 1522194893:
                    if (!str.equals("woods_f")) {
                        b = -1;
                    } else {
                        b = 133;
                    }
                    break;
                case 1691543273:
                    if (!str.equals("CPH1609")) {
                        b = -1;
                    } else {
                        b = Ascii.ETB;
                    }
                    break;
                case 1691544261:
                    if (!str.equals("CPH1715")) {
                        b = -1;
                    } else {
                        b = Ascii.CAN;
                    }
                    break;
                case 1709443163:
                    if (!str.equals("iball8735_9806")) {
                        b = -1;
                    } else {
                        b = 68;
                    }
                    break;
                case 1865889110:
                    if (!str.equals("santoni")) {
                        b = -1;
                    } else {
                        b = 117;
                    }
                    break;
                case 1906253259:
                    if (!str.equals("PB2-670M")) {
                        b = -1;
                    } else {
                        b = 100;
                    }
                    break;
                case 1977196784:
                    if (!str.equals("Infinix-X572")) {
                        b = -1;
                    } else {
                        b = 69;
                    }
                    break;
                case 2006372676:
                    if (!str.equals("BRAVIA_ATV3_4K")) {
                        b = -1;
                    } else {
                        b = 19;
                    }
                    break;
                case 2019281702:
                    if (!str.equals("DM-01K")) {
                        b = -1;
                    } else {
                        b = Ascii.GS;
                    }
                    break;
                case 2029784656:
                    if (!str.equals("HWBLN-H")) {
                        b = -1;
                    } else {
                        b = 63;
                    }
                    break;
                case 2030379515:
                    if (!str.equals("HWCAM-H")) {
                        b = -1;
                    } else {
                        b = SignedBytes.MAX_POWER_OF_TWO;
                    }
                    break;
                case 2033393791:
                    if (!str.equals("ASUS_X00AD_2")) {
                        b = -1;
                    } else {
                        b = Ascii.SO;
                    }
                    break;
                case 2047190025:
                    if (!str.equals("ELUGA_Note")) {
                        b = -1;
                    } else {
                        b = 32;
                    }
                    break;
                case 2047252157:
                    if (!str.equals("ELUGA_Prim")) {
                        b = -1;
                    } else {
                        b = 33;
                    }
                    break;
                case 2048319463:
                    if (!str.equals("HWVNS-H")) {
                        b = -1;
                    } else {
                        b = 65;
                    }
                    break;
                case 2048855701:
                    if (!str.equals("HWWAS-H")) {
                        b = -1;
                    } else {
                        b = 66;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                case 87:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                case 107:
                case 108:
                case 109:
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                case 115:
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                case 121:
                case 122:
                case 123:
                case 124:
                case 125:
                case 126:
                case 127:
                case 128:
                case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                case 131:
                case 132:
                case 133:
                case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                case 136:
                case 137:
                case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                case 139:
                    return true;
                default:
                    String str2 = Util.MODEL;
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -594534941) {
                        if (iHashCode != 2006354) {
                            if (iHashCode == 2006367 && str2.equals("AFTN")) {
                                b2 = 1;
                            }
                        } else if (str2.equals("AFTA")) {
                            b2 = 0;
                        }
                    } else if (str2.equals("JSN-L21")) {
                        b2 = 2;
                    }
                    if (b2 == 0 || b2 == 1 || b2 == 2) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    private final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {
        private static final int HANDLE_FRAME_RENDERED = 0;
        private final Handler handler;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.handler = handlerCreateHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        public void onFrameRendered(MediaCodecAdapter mediaCodecAdapter, long j, long j2) {
            if (Util.SDK_INT < 30) {
                this.handler.sendMessageAtFrontOfQueue(Message.obtain(this.handler, 0, (int) (j >> 32), (int) j));
            } else {
                handleFrameRendered(j);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            handleFrameRendered(Util.toLong(message.arg1, message.arg2));
            return true;
        }

        private void handleFrameRendered(long j) {
            if (this != MediaCodecVideoRenderer.this.tunnelingOnFrameRenderedListener) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                MediaCodecVideoRenderer.this.onProcessedTunneledEndOfStream();
                return;
            }
            try {
                MediaCodecVideoRenderer.this.onProcessedTunneledBuffer(j);
            } catch (ExoPlaybackException e) {
                MediaCodecVideoRenderer.this.setPendingPlaybackException(e);
            }
        }
    }
}
