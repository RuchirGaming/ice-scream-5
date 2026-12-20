package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class zc {
    public final List<byte[]> a;
    public final int b;

    public static zc a(yk ykVar) throws lk {
        try {
            ykVar.d(21);
            int iG = ykVar.g() & 3;
            int iG2 = ykVar.g();
            int iD = ykVar.d();
            int i = 0;
            for (int i2 = 0; i2 < iG2; i2++) {
                ykVar.d(1);
                int iH = ykVar.h();
                for (int i3 = 0; i3 < iH; i3++) {
                    int iH2 = ykVar.h();
                    i += iH2 + 4;
                    ykVar.d(iH2);
                }
            }
            ykVar.c(iD);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < iG2; i5++) {
                ykVar.d(1);
                int iH3 = ykVar.h();
                for (int i6 = 0; i6 < iH3; i6++) {
                    int iH4 = ykVar.h();
                    System.arraycopy(yi.a, 0, bArr, i4, yi.a.length);
                    int length = i4 + yi.a.length;
                    System.arraycopy(ykVar.a, ykVar.d(), bArr, length, iH4);
                    i4 = length + iH4;
                    ykVar.d(iH4);
                }
            }
            return new zc(i == 0 ? null : Collections.singletonList(bArr), iG + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new lk("Error parsing HEVC config", e);
        }
    }

    private zc(List<byte[]> list, int i) {
        this.a = list;
        this.b = i;
    }
}
