package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class uv {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    private uv(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    public static uv a(String str) {
        byte b;
        xu.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            switch (yw.d(strArrSplit[i5].trim())) {
                case "end":
                    b = 1;
                    break;
                case "text":
                    b = 3;
                    break;
                case "start":
                    b = 0;
                    break;
                case "style":
                    b = 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                i = i5;
            } else if (b == 1) {
                i2 = i5;
            } else if (b == 2) {
                i3 = i5;
            } else if (b == 3) {
                i4 = i5;
            }
        }
        if (i == -1 || i2 == -1) {
            return null;
        }
        return new uv(i, i2, i3, i4, strArrSplit.length);
    }
}
