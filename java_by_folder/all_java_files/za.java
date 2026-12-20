package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class za {
    public final int a;
    public final int b;
    public final String c;

    public static za a(yk ykVar) {
        String str;
        ykVar.d(2);
        int iG = ykVar.g();
        int i = iG >> 1;
        int iG2 = ((ykVar.g() >> 3) & 31) | ((iG & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        return new za(i, iG2, str + ".0" + i + ".0" + iG2);
    }

    private za(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }
}
