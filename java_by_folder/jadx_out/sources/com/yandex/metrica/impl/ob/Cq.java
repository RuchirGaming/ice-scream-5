package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Cq implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ Throwable c;
    final /* synthetic */ Sq d;

    Cq(Sq sq, String str, String str2, Throwable th) {
        this.d = sq;
        this.a = str;
        this.b = str2;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.d.b().reportError(this.a, this.b, this.c);
    }
}
