package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yy {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public static yy a(yk ykVar) throws lk {
        int i;
        int i2;
        float f;
        try {
            ykVar.d(4);
            int iG = (ykVar.g() & 3) + 1;
            if (iG == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iG2 = ykVar.g() & 31;
            for (int i3 = 0; i3 < iG2; i3++) {
                arrayList.add(b(ykVar));
            }
            int iG3 = ykVar.g();
            for (int i4 = 0; i4 < iG3; i4++) {
                arrayList.add(b(ykVar));
            }
            if (iG2 > 0) {
                yi.b bVarA = yi.a((byte[]) arrayList.get(0), iG, ((byte[]) arrayList.get(0)).length);
                int i5 = bVarA.e;
                int i6 = bVarA.f;
                f = bVarA.g;
                i = i5;
                i2 = i6;
            } else {
                i = -1;
                i2 = -1;
                f = 1.0f;
            }
            return new yy(arrayList, iG, i, i2, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new lk("Error parsing AVC config", e);
        }
    }

    private yy(List<byte[]> list, int i, int i2, int i3, float f) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    private static byte[] b(yk ykVar) {
        int iH = ykVar.h();
        int iD = ykVar.d();
        ykVar.d(iH);
        return xx.a(ykVar.a, iD, iH);
    }
}
