package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Cr implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Gr b;

    Cr(Gr gr, String str) {
        this.b = gr;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().reportEvent(this.a);
    }
}
