package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ug extends nf implements ub {
    private ub c;
    private long d;

    @Override // com.yandex.mobile.ads.impl.nf
    public abstract void g();

    public final void a(long j, ub ubVar, long j2) {
        this.a = j;
        this.c = ubVar;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.a;
        }
        this.d = j2;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int b() {
        return ((ub) xu.b(this.c)).b();
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final long a(int i) {
        return ((ub) xu.b(this.c)).a(i) + this.d;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int a(long j) {
        return ((ub) xu.b(this.c)).a(j - this.d);
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final List<ty> b(long j) {
        return ((ub) xu.b(this.c)).b(j - this.d);
    }

    @Override // com.yandex.mobile.ads.impl.na
    public final void a() {
        super.a();
        this.c = null;
    }
}
