package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Gq implements Runnable {
    final /* synthetic */ Sq a;

    Gq(Sq sq) {
        this.a = sq;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b().pauseSession();
    }
}
