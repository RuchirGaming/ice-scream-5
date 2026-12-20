package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1963xs implements Runnable {
    final /* synthetic */ C1937ws a;
    final /* synthetic */ C1989ys b;

    RunnableC1963xs(C1989ys c1989ys, C1937ws c1937ws) {
        this.b = c1989ys;
        this.a = c1937ws;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1989ys c1989ys = this.b;
        c1989ys.a(this.a, c1989ys.h);
    }
}
