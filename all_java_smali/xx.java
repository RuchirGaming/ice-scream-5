package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xx {
    private static final byte[] a = {0, 0, 0, 1};
    private static final int[] b = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
    private static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static Pair<Integer, Integer> a(byte[] bArr) throws lk {
        return a(new yj(bArr), false);
    }

    public static Pair<Integer, Integer> a(yj yjVar, boolean z) throws lk {
        int iA = a(yjVar);
        int iB = b(yjVar);
        int iC = yjVar.c(4);
        if (iA == 5 || iA == 29) {
            iB = b(yjVar);
            iA = a(yjVar);
            if (iA == 22) {
                iC = yjVar.c(4);
            }
        }
        if (z) {
            if (iA != 1 && iA != 2 && iA != 3 && iA != 4 && iA != 6 && iA != 7 && iA != 17) {
                switch (iA) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw new lk("Unsupported audio object type: ".concat(String.valueOf(iA)));
                }
            }
            a(yjVar, iA, iC);
            switch (iA) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iC2 = yjVar.c(2);
                    if (iC2 == 2 || iC2 == 3) {
                        throw new lk("Unsupported epConfig: ".concat(String.valueOf(iC2)));
                    }
                    break;
            }
        }
        int i = c[iC];
        xu.a(i != -1);
        return Pair.create(Integer.valueOf(iB), Integer.valueOf(i));
    }

    public static Pair<Integer, Integer> b(byte[] bArr) {
        yk ykVar = new yk(bArr);
        ykVar.c(9);
        int iG = ykVar.g();
        ykVar.c(20);
        return Pair.create(Integer.valueOf(ykVar.u()), Integer.valueOf(iG));
    }

    public static String b(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, a.length, i2);
        return bArr3;
    }

    private static int a(yj yjVar) {
        int iC = yjVar.c(5);
        return iC == 31 ? yjVar.c(6) + 32 : iC;
    }

    private static int b(yj yjVar) {
        int iC = yjVar.c(4);
        if (iC == 15) {
            return yjVar.c(24);
        }
        xu.a(iC < 13);
        return b[iC];
    }

    private static void a(yj yjVar, int i, int i2) {
        yjVar.b(1);
        if (yjVar.e()) {
            yjVar.b(14);
        }
        boolean zE = yjVar.e();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            yjVar.b(3);
        }
        if (zE) {
            if (i == 22) {
                yjVar.b(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                yjVar.b(3);
            }
            yjVar.b(1);
        }
    }
}
