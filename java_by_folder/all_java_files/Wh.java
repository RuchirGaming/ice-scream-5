package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wh implements Runnable {
    final /* synthetic */ Vh a;
    final /* synthetic */ Xh b;

    Wh(Xh xh, Vh vh) {
        this.b = xh;
        this.a = vh;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a();
    }
}
