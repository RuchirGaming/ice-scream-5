package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class mb {
    private static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        /* synthetic */ a(int i, int i2, int i3, int i4, byte b) {
            this(i, i2, i3, i4);
        }

        private a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.c = 2;
            this.b = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public static le a(yk ykVar, String str, String str2, nk nkVar) {
        ykVar.d(1);
        return le.a(str, MimeTypes.AUDIO_AC4, -1, -1, 2, ((ykVar.g() & 32) >> 5) == 1 ? OpusUtil.SAMPLE_RATE : 44100, null, nkVar, str2);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    public static a a(yj yjVar) {
        int i;
        int i2;
        int iC;
        int iC2 = yjVar.c(16);
        int iC3 = yjVar.c(16);
        if (iC3 == 65535) {
            iC3 = yjVar.c(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iC3 + i;
        if (iC2 == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iC4 = yjVar.c(2);
        if (iC4 == 3) {
            int i5 = 0;
            while (true) {
                iC = i5 + yjVar.c(2);
                if (!yjVar.e()) {
                    break;
                }
                i5 = (iC + 1) << 2;
            }
            iC4 += iC;
        }
        int iC5 = yjVar.c(10);
        if (yjVar.e() && yjVar.c(3) > 0) {
            yjVar.b(2);
        }
        int i6 = yjVar.e() ? OpusUtil.SAMPLE_RATE : 44100;
        int iC6 = yjVar.c(4);
        if (i6 == 44100 && iC6 == 13) {
            i2 = a[iC6];
        } else if (i6 == 48000) {
            int[] iArr = a;
            if (iC6 < iArr.length) {
                int i7 = iArr[iC6];
                int i8 = iC5 % 5;
                if (i8 == 1) {
                    if (iC6 != 3 || iC6 == 8) {
                        i7++;
                    }
                } else if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 == 4 && (iC6 == 3 || iC6 == 8 || iC6 == 11)) {
                            i7++;
                        }
                    } else if (iC6 != 3) {
                        i7++;
                    } else {
                        i7++;
                    }
                } else if (iC6 == 8 || iC6 == 11) {
                    i7++;
                }
                i2 = i7;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        return new a(iC4, i6, i4, i2, (byte) 0);
    }

    public static int a(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    public static int a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return a(new yj(bArr)).e;
    }

    public static void a(int i, yk ykVar) {
        ykVar.a(7);
        ykVar.a[0] = -84;
        ykVar.a[1] = SignedBytes.MAX_POWER_OF_TWO;
        ykVar.a[2] = -1;
        ykVar.a[3] = -1;
        ykVar.a[4] = (byte) ((i >> 16) & 255);
        ykVar.a[5] = (byte) ((i >> 8) & 255);
        ykVar.a[6] = (byte) (i & 255);
    }
}
