package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Nq implements Runnable {
    final /* synthetic */ com.yandex.metrica.o a;
    final /* synthetic */ Sq b;

    Nq(Sq sq, com.yandex.metrica.o oVar) {
        this.b = sq;
        this.a = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b(this.a);
    }
}
