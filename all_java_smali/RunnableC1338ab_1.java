package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1338ab implements Runnable {
    final /* synthetic */ C1559ii a;
    final /* synthetic */ C1365bb b;

    RunnableC1338ab(C1365bb c1365bb, C1559ii c1559ii) {
        this.b = c1365bb;
        this.a = c1559ii;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.e.a(this.a);
        if (this.b.b.a(this.a.a.f)) {
            this.b.c.a().a(this.a);
        }
        if (this.b.b.b(this.a.a.f)) {
            this.b.d.a().a(this.a);
        }
    }
}
