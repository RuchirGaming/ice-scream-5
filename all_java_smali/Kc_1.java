package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Kc implements Runnable {
    final /* synthetic */ Lc a;

    Kc(Lc lc) {
        this.a = lc;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b();
    }
}
