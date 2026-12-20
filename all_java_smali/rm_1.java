package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rm {
    public static int a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long a(yk ykVar, int i, int i2) {
        ykVar.c(i);
        if (ykVar.b() < 5) {
            return C.TIME_UNSET;
        }
        int iO = ykVar.o();
        if ((8388608 & iO) != 0 || ((2096896 & iO) >> 8) != i2) {
            return C.TIME_UNSET;
        }
        if (((iO & 32) != 0) && ykVar.g() >= 7 && ykVar.b() >= 7) {
            if ((ykVar.g() & 16) == 16) {
                byte[] bArr = new byte[6];
                ykVar.a(bArr, 0, 6);
                return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
            }
        }
        return C.TIME_UNSET;
    }
}
