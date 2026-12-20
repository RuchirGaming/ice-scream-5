package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class rr implements on {
    private final rp a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return true;
    }

    public rr(rp rpVar, int i, long j, long j2) {
        this.a = rpVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) rpVar.e);
        this.d = j3;
        this.e = b(j3);
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.e;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        long jA = yw.a((((long) this.a.c) * j) / (((long) this.b) * 1000000), 0L, this.d - 1);
        long j2 = this.c + (((long) this.a.e) * jA);
        long jB = b(jA);
        oo ooVar = new oo(jB, j2);
        if (jB >= j || jA == this.d - 1) {
            return new on.a(ooVar);
        }
        long j3 = jA + 1;
        return new on.a(ooVar, new oo(b(j3), this.c + (((long) this.a.e) * j3)));
    }

    private long b(long j) {
        return yw.b(j * ((long) this.b), 1000000L, this.a.c);
    }
}
