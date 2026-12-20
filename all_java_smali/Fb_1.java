package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Fb implements Runnable {
    final /* synthetic */ Ah a;
    final /* synthetic */ Gb b;

    Fb(Gb gb, Ah ah) {
        this.b = gb;
        this.a = ah;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.a();
        } catch (Throwable unused) {
        }
    }
}
