package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class og {

    public static final class a {
        public long a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0094, please report this as an issue */
    public static boolean a(yk ykVar, yc ycVar, int i, a aVar) {
        boolean z;
        int iD = ykVar.d();
        long jM = ykVar.m();
        long j = jM >>> 16;
        if (j != i) {
            return false;
        }
        boolean z2 = (j & 1) == 1;
        int i2 = (int) ((jM >> 12) & 15);
        int i3 = (int) ((jM >> 8) & 15);
        int i4 = (int) (15 & (jM >> 4));
        int i5 = (int) ((jM >> 1) & 7);
        boolean z3 = (jM & 1) == 1;
        if (i4 > 7 ? !(i4 > 10 || ycVar.g != 2) : i4 == ycVar.g - 1) {
            if ((i5 == 0 || i5 == ycVar.i) && !z3 && a(ykVar, ycVar, z2, aVar)) {
                int iA = a(ykVar, i2);
                if (iA != -1 && iA <= ycVar.b) {
                    int i6 = ycVar.e;
                    if (i3 != 0) {
                        if (i3 <= 11) {
                            if (i3 == ycVar.f) {
                            }
                        } else if (i3 != 12) {
                            if (i3 <= 14) {
                                int iH = ykVar.h();
                                if (i3 == 14) {
                                    iH *= 10;
                                }
                                z = iH == i6;
                            }
                        } else if (ykVar.g() * 1000 == i6) {
                        }
                    }
                    if (z) {
                        if (ykVar.g() == yw.a(ykVar.a, iD, ykVar.d() - 1, 0)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean a(oc ocVar, yc ycVar, int i, a aVar) throws InterruptedException, IOException {
        long jB = ocVar.b();
        byte[] bArr = new byte[2];
        ocVar.d(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            ocVar.a();
            ocVar.c((int) (jB - ocVar.c()));
            return false;
        }
        yk ykVar = new yk(16);
        System.arraycopy(bArr, 0, ykVar.a, 0, 2);
        ykVar.b(oe.a(ocVar, ykVar.a, 2, 14));
        ocVar.a();
        ocVar.c((int) (jB - ocVar.c()));
        return a(ykVar, ycVar, i, aVar);
    }

    public static long a(oc ocVar, yc ycVar) throws InterruptedException, IOException {
        ocVar.a();
        ocVar.c(1);
        byte[] bArr = new byte[1];
        ocVar.d(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        ocVar.c(2);
        int i = z ? 7 : 6;
        yk ykVar = new yk(i);
        ykVar.b(oe.a(ocVar, ykVar.a, 0, i));
        ocVar.a();
        a aVar = new a();
        if (!a(ykVar, ycVar, z, aVar)) {
            throw new lk();
        }
        return aVar.a;
    }

    public static int a(yk ykVar, int i) {
        switch (i) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return ykVar.g() + 1;
            case 7:
                return ykVar.h() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    private static boolean a(yk ykVar, yc ycVar, boolean z, a aVar) {
        try {
            long jZ = ykVar.z();
            if (!z) {
                jZ *= (long) ycVar.b;
            }
            aVar.a = jZ;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
