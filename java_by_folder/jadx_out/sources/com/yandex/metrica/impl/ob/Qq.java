package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Qq implements Runnable {
    final /* synthetic */ Sq a;

    Qq(Sq sq) {
        this.a = sq;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b().sendEventsBuffer();
    }
}
