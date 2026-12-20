package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class oi implements on {
    private final yc a;
    private final long b;

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return true;
    }

    public oi(yc ycVar, long j) {
        this.a = ycVar;
        this.b = j;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        xu.b(this.a.k);
        long[] jArr = this.a.k.a;
        long[] jArr2 = this.a.k.b;
        int iA = yw.a(jArr, this.a.a(j), false);
        oo ooVarA = a(iA == -1 ? 0L : jArr[iA], iA != -1 ? jArr2[iA] : 0L);
        if (ooVarA.b == j || iA == jArr.length - 1) {
            return new on.a(ooVarA);
        }
        int i = iA + 1;
        return new on.a(ooVarA, a(jArr[i], jArr2[i]));
    }

    private oo a(long j, long j2) {
        return new oo((j * 1000000) / ((long) this.a.e), this.b + j2);
    }
}
