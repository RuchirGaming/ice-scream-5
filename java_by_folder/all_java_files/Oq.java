package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Oq implements Runnable {
    final /* synthetic */ C1559ii a;
    final /* synthetic */ Sq b;

    Oq(Sq sq, C1559ii c1559ii) {
        this.b = sq;
        this.a = c1559ii;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().a(this.a);
    }
}
