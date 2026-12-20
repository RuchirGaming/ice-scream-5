package com.google.android.exoplayer2.transformer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaFormatUtil;
import com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class MediaCodecAdapterWrapper {
    private static final int MEDIA_CODEC_PCM_ENCODING = 2;
    private final MediaCodecAdapter codec;
    private boolean inputStreamEnded;
    private ByteBuffer outputBuffer;
    private Format outputFormat;
    private boolean outputStreamEnded;
    private final MediaCodec.BufferInfo outputBufferInfo = new MediaCodec.BufferInfo();
    private int inputBufferIndex = -1;
    private int outputBufferIndex = -1;

    public static MediaCodecAdapterWrapper createForAudioDecoding(Format format) throws Exception {
        MediaCodec mediaCodecCreateDecoderByType;
        Exception e;
        MediaCodecAdapter mediaCodecAdapterCreateAdapter;
        try {
            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType((String) Assertions.checkNotNull(format.sampleMimeType));
            try {
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(format.sampleMimeType, format.sampleRate, format.channelCount);
                MediaFormatUtil.maybeSetInteger(mediaFormatCreateAudioFormat, "max-input-size", format.maxInputSize);
                MediaFormatUtil.setCsdBuffers(mediaFormatCreateAudioFormat, format.initializationData);
                mediaCodecAdapterCreateAdapter = new SynchronousMediaCodecAdapter.Factory().createAdapter(mediaCodecCreateDecoderByType);
                try {
                    mediaCodecAdapterCreateAdapter.configure(mediaFormatCreateAudioFormat, null, null, 0);
                    mediaCodecAdapterCreateAdapter.start();
                    return new MediaCodecAdapterWrapper(mediaCodecAdapterCreateAdapter);
                } catch (Exception e2) {
                    e = e2;
                    if (mediaCodecAdapterCreateAdapter != null) {
                        mediaCodecAdapterCreateAdapter.release();
                    } else if (mediaCodecCreateDecoderByType != null) {
                        mediaCodecCreateDecoderByType.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodecAdapterCreateAdapter = null;
            }
        } catch (Exception e4) {
            mediaCodecCreateDecoderByType = null;
            e = e4;
            mediaCodecAdapterCreateAdapter = null;
        }
    }

    public static MediaCodecAdapterWrapper createForAudioEncoding(Format format) throws Exception {
        MediaCodec mediaCodecCreateEncoderByType;
        Exception e;
        MediaCodecAdapter mediaCodecAdapterCreateAdapter;
        try {
            mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType((String) Assertions.checkNotNull(format.sampleMimeType));
            try {
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(format.sampleMimeType, format.sampleRate, format.channelCount);
                mediaFormatCreateAudioFormat.setInteger("bitrate", format.bitrate);
                mediaCodecAdapterCreateAdapter = new SynchronousMediaCodecAdapter.Factory().createAdapter(mediaCodecCreateEncoderByType);
                try {
                    mediaCodecAdapterCreateAdapter.configure(mediaFormatCreateAudioFormat, null, null, 1);
                    mediaCodecAdapterCreateAdapter.start();
                    return new MediaCodecAdapterWrapper(mediaCodecAdapterCreateAdapter);
                } catch (Exception e2) {
                    e = e2;
                    if (mediaCodecAdapterCreateAdapter != null) {
                        mediaCodecAdapterCreateAdapter.release();
                    } else if (mediaCodecCreateEncoderByType != null) {
                        mediaCodecCreateEncoderByType.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodecAdapterCreateAdapter = null;
            }
        } catch (Exception e4) {
            mediaCodecCreateEncoderByType = null;
            e = e4;
            mediaCodecAdapterCreateAdapter = null;
        }
    }

    private MediaCodecAdapterWrapper(MediaCodecAdapter mediaCodecAdapter) {
        this.codec = mediaCodecAdapter;
    }

    @EnsuresNonNullIf(expression = {"#1.data"}, result = true)
    public boolean maybeDequeueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        if (this.inputStreamEnded) {
            return false;
        }
        if (this.inputBufferIndex < 0) {
            int iDequeueInputBufferIndex = this.codec.dequeueInputBufferIndex();
            this.inputBufferIndex = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            decoderInputBuffer.data = this.codec.getInputBuffer(iDequeueInputBufferIndex);
            decoderInputBuffer.clear();
        }
        Assertions.checkNotNull(decoderInputBuffer.data);
        return true;
    }

    public void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        int iPosition;
        int iRemaining;
        int i;
        Assertions.checkState(!this.inputStreamEnded, "Input buffer can not be queued after the input stream has ended.");
        if (decoderInputBuffer.data == null || !decoderInputBuffer.data.hasRemaining()) {
            iPosition = 0;
            iRemaining = 0;
        } else {
            iPosition = decoderInputBuffer.data.position();
            iRemaining = decoderInputBuffer.data.remaining();
        }
        if (decoderInputBuffer.isEndOfStream()) {
            this.inputStreamEnded = true;
            i = 4;
        } else {
            i = 0;
        }
        this.codec.queueInputBuffer(this.inputBufferIndex, iPosition, iRemaining, decoderInputBuffer.timeUs, i);
        this.inputBufferIndex = -1;
        decoderInputBuffer.data = null;
    }

    public Format getOutputFormat() {
        maybeDequeueOutputBuffer();
        return this.outputFormat;
    }

    public ByteBuffer getOutputBuffer() {
        if (maybeDequeueOutputBuffer()) {
            return this.outputBuffer;
        }
        return null;
    }

    public MediaCodec.BufferInfo getOutputBufferInfo() {
        if (maybeDequeueOutputBuffer()) {
            return this.outputBufferInfo;
        }
        return null;
    }

    public void releaseOutputBuffer() {
        this.outputBuffer = null;
        this.codec.releaseOutputBuffer(this.outputBufferIndex, false);
        this.outputBufferIndex = -1;
    }

    public boolean isEnded() {
        return this.outputStreamEnded && this.outputBufferIndex == -1;
    }

    public void release() {
        this.outputBuffer = null;
        this.codec.release();
    }

    private boolean maybeDequeueOutputBuffer() {
        if (this.outputBufferIndex >= 0) {
            return true;
        }
        if (this.outputStreamEnded) {
            return false;
        }
        int iDequeueOutputBufferIndex = this.codec.dequeueOutputBufferIndex(this.outputBufferInfo);
        this.outputBufferIndex = iDequeueOutputBufferIndex;
        if (iDequeueOutputBufferIndex < 0) {
            if (iDequeueOutputBufferIndex == -2) {
                this.outputFormat = getFormat(this.codec.getOutputFormat());
            }
            return false;
        }
        if ((this.outputBufferInfo.flags & 4) != 0) {
            this.outputStreamEnded = true;
            if (this.outputBufferInfo.size == 0) {
                releaseOutputBuffer();
                return false;
            }
        }
        if ((this.outputBufferInfo.flags & 2) != 0) {
            releaseOutputBuffer();
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(this.codec.getOutputBuffer(this.outputBufferIndex));
        this.outputBuffer = byteBuffer;
        byteBuffer.position(this.outputBufferInfo.offset);
        this.outputBuffer.limit(this.outputBufferInfo.offset + this.outputBufferInfo.size);
        return true;
    }

    private static Format getFormat(MediaFormat mediaFormat) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int i = 0;
        while (true) {
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-" + i);
            if (byteBuffer == null) {
                break;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            builder.add(bArr);
            i++;
        }
        String string = mediaFormat.getString("mime");
        Format.Builder initializationData = new Format.Builder().setSampleMimeType(mediaFormat.getString("mime")).setInitializationData(builder.build());
        if (MimeTypes.isVideo(string)) {
            initializationData.setWidth(mediaFormat.getInteger("width")).setHeight(mediaFormat.getInteger("height"));
        } else if (MimeTypes.isAudio(string)) {
            initializationData.setChannelCount(mediaFormat.getInteger("channel-count")).setSampleRate(mediaFormat.getInteger("sample-rate")).setPcmEncoding(2);
        }
        return initializationData.build();
    }
}
