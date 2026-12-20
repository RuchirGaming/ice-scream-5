package com.yandex.mobile.ads.impl;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rs {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    private final boolean l;

    public static rs a(String str) {
        return new rs(str, null, null, null, true, false, true, false, false, false);
    }

    public static rs a(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new rs(str, str2, str3, codecCapabilities, false, z, z2, z3, z4, z5);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    private rs(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        this.a = (String) xu.b(str);
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        boolean z9 = true;
        if (z5 || codecCapabilities == null) {
            z7 = false;
        } else {
            if (yw.a >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback")) {
                z7 = true;
            } else {
                z7 = false;
            }
        }
        this.e = z7;
        if (codecCapabilities == null) {
            z8 = false;
        } else {
            if (yw.a >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback")) {
                z8 = true;
            } else {
                z8 = false;
            }
        }
        this.f = z8;
        if (!z6) {
            if (codecCapabilities == null) {
                z9 = false;
            } else {
                if (!(yw.a >= 21 && codecCapabilities.isFeatureSupported("secure-playback"))) {
                    z9 = false;
                }
            }
        }
        this.g = z9;
        this.l = yh.b(str2);
    }

    public final String toString() {
        return this.a;
    }

    public final MediaCodecInfo.CodecProfileLevel[] a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : this.d.profileLevels;
    }

    public final boolean b(le leVar) {
        if (this.l) {
            return this.e;
        }
        Pair<Integer, Integer> pairA = rv.a(leVar);
        return pairA != null && ((Integer) pairA.first).intValue() == 42;
    }

    public final boolean a(le leVar, le leVar2, boolean z) {
        if (this.l) {
            return leVar.i.equals(leVar2.i) && leVar.q == leVar2.q && (this.e || (leVar.n == leVar2.n && leVar.o == leVar2.o)) && ((!z && leVar2.u == null) || yw.a(leVar.u, leVar2.u));
        }
        if (MimeTypes.AUDIO_AAC.equals(this.b) && leVar.i.equals(leVar2.i) && leVar.v == leVar2.v && leVar.w == leVar2.w) {
            Pair<Integer, Integer> pairA = rv.a(leVar);
            Pair<Integer, Integer> pairA2 = rv.a(leVar2);
            if (pairA != null && pairA2 != null) {
                int iIntValue = ((Integer) pairA.first).intValue();
                int iIntValue2 = ((Integer) pairA2.first).intValue();
                if (iIntValue == 42 && iIntValue2 == 42) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean a(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            b("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            b("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i, i2, d)) {
            return true;
        }
        if (i >= i2 || !d(this.a) || !a(videoCapabilities, i2, i, d)) {
            b("sizeAndRate.support, " + i + "x" + i2 + "x" + d);
            return false;
        }
        c("sizeAndRate.rotated, " + i + "x" + i2 + "x" + d);
        return true;
    }

    public final Point a(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return a(videoCapabilities, i, i2);
    }

    private void b(String str) {
        ye.a(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + yw.e + Constants.RequestParameters.RIGHT_BRACKETS);
    }

    private void c(String str) {
        ye.a(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + yw.e + Constants.RequestParameters.RIGHT_BRACKETS);
    }

    private static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointA = a(videoCapabilities, i, i2);
        int i3 = pointA.x;
        int i4 = pointA.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        return videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    private static Point a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(yw.a(i, widthAlignment) * widthAlignment, yw.a(i2, heightAlignment) * heightAlignment);
    }

    private static final boolean d(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(yw.b)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01f5 A[RETURN] */
    public final boolean a(le leVar) throws rv.b {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        String strE;
        if (leVar.f == null || this.b == null || (strE = yh.e(leVar.f)) == null) {
            z = true;
        } else {
            if (!this.b.equals(strE)) {
                b("codec.mime " + leVar.f + ", " + strE);
            } else {
                Pair<Integer, Integer> pairA = rv.a(leVar);
                if (pairA != null) {
                    int iIntValue = ((Integer) pairA.first).intValue();
                    int iIntValue2 = ((Integer) pairA.second).intValue();
                    if (this.l || iIntValue == 42) {
                        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrA = a();
                        int length = codecProfileLevelArrA.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArrA[i2];
                                if (codecProfileLevel.profile != iIntValue || codecProfileLevel.level < iIntValue2) {
                                    i2++;
                                }
                            } else {
                                b("codec.profileLevel, " + leVar.f + ", " + strE);
                            }
                        }
                    }
                }
                z = true;
            }
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.l) {
            if (leVar.n <= 0 || leVar.o <= 0) {
                return true;
            }
            if (yw.a >= 21) {
                return a(leVar.n, leVar.o, leVar.p);
            }
            boolean z4 = leVar.n * leVar.o <= rv.b();
            if (!z4) {
                b("legacyFrameSize, " + leVar.n + "x" + leVar.o);
            }
            return z4;
        }
        if (yw.a >= 21) {
            if (leVar.w != -1) {
                int i3 = leVar.w;
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (codecCapabilities == null) {
                    b("sampleRate.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        b("sampleRate.aCaps");
                    } else {
                        if (audioCapabilities.isSampleRateSupported(i3)) {
                            z3 = true;
                        } else {
                            b("sampleRate.support, ".concat(String.valueOf(i3)));
                        }
                        if (z3) {
                        }
                        return false;
                    }
                }
                z3 = false;
                if (z3) {
                }
                return false;
            }
            if (leVar.v != -1) {
                int i4 = leVar.v;
                MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.d;
                if (codecCapabilities2 == null) {
                    b("channelCount.caps");
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        b("channelCount.aCaps");
                    } else {
                        String str = this.a;
                        String str2 = this.b;
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && ((yw.a < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
                            if (MimeTypes.AUDIO_AC3.equals(str2)) {
                                i = 6;
                            } else {
                                i = MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                            }
                            ye.c(com.google.android.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i + Constants.RequestParameters.RIGHT_BRACKETS);
                            maxInputChannelCount = i;
                        }
                        if (maxInputChannelCount < i4) {
                            b("channelCount.support, ".concat(String.valueOf(i4)));
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            return false;
                        }
                    }
                }
                z2 = false;
                if (z2) {
                    return false;
                }
            }
        }
        return true;
    }
}
