package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Eq implements Runnable {
    final /* synthetic */ C1746pi a;
    final /* synthetic */ Sq b;

    Eq(Sq sq, C1746pi c1746pi) {
        this.b = sq;
        this.a = c1746pi;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().a(this.a);
    }
}
