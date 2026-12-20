package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Hq implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Sq b;

    Hq(Sq sq, String str) {
        this.b = sq;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().setUserProfileID(this.a);
    }
}
