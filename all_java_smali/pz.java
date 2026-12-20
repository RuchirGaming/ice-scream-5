package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pz {
    public final pw a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public pz(pw pwVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        xu.a(iArr.length == jArr2.length);
        xu.a(jArr.length == jArr2.length);
        xu.a(iArr2.length == jArr2.length);
        this.a = pwVar;
        this.c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j) {
        for (int iA = yw.a(this.f, j, false); iA >= 0; iA--) {
            if ((this.g[iA] & 1) != 0) {
                return iA;
            }
        }
        return -1;
    }

    public final int b(long j) {
        for (int iB = yw.b(this.f, j, true); iB < this.f.length; iB++) {
            if ((this.g[iB] & 1) != 0) {
                return iB;
            }
        }
        return -1;
    }
}
