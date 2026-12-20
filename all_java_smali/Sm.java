package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Sm implements Runnable {
    final /* synthetic */ Um a;

    Sm(Um um) {
        this.a = um;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a();
        this.a.f();
    }
}
