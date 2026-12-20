package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Dq implements Runnable {
    final /* synthetic */ Throwable a;
    final /* synthetic */ Sq b;

    Dq(Sq sq, Throwable th) {
        this.b = sq;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().reportUnhandledException(this.a);
    }
}
