package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ea implements Runnable {
    final /* synthetic */ Fa a;

    Ea(Fa fa) {
        this.a = fa;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.c.a()) {
            this.a.d.run();
        }
    }
}
