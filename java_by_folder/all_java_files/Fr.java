package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Fr implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Throwable b;
    final /* synthetic */ Gr c;

    Fr(Gr gr, String str, Throwable th) {
        this.c = gr;
        this.a = str;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.h().reportError(this.a, this.b);
    }
}
