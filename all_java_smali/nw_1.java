package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class nw implements on {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return true;
    }

    public nw(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length > 0) {
            this.f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f = 0L;
        }
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        int iA = yw.a(this.e, j, true);
        oo ooVar = new oo(this.e[iA], this.c[iA]);
        if (ooVar.b >= j || iA == this.a - 1) {
            return new on.a(ooVar);
        }
        int i = iA + 1;
        return new on.a(ooVar, new oo(this.e[i], this.c[i]));
    }
}
