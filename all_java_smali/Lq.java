package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Lq implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ Sq b;

    Lq(Sq sq, boolean z) {
        this.b = sq;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().setStatisticsSending(this.a);
    }
}
