package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ac implements Runnable {
    final /* synthetic */ C1355as a;
    final /* synthetic */ Bc b;

    Ac(Bc bc, C1355as c1355as) {
        this.b = bc;
        this.a = c1355as;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a(new C1999zc(this));
    }
}
