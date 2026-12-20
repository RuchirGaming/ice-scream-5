package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class pw {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final le f;
    public final int g;
    public final long[] h;
    public final long[] i;
    public final int j;
    private final px[] k;

    public pw(int i, int i2, long j, long j2, long j3, le leVar, int i3, px[] pxVarArr, int i4, long[] jArr, long[] jArr2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = leVar;
        this.g = i3;
        this.k = pxVarArr;
        this.j = i4;
        this.h = jArr;
        this.i = jArr2;
    }

    public final px a(int i) {
        px[] pxVarArr = this.k;
        if (pxVarArr == null) {
            return null;
        }
        return pxVarArr[i];
    }
}
