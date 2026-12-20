package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Bq implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Throwable b;
    final /* synthetic */ Sq c;

    Bq(Sq sq, String str, Throwable th) {
        this.c = sq;
        this.a = str;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.b().reportError(this.a, this.b);
    }
}
