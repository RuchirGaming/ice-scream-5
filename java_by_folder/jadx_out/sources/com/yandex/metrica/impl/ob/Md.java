package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Md implements Runnable {
    final /* synthetic */ Nd a;

    Md(Nd nd) {
        this.a = nd;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.f.a().execute(new Ld(this));
    }
}
