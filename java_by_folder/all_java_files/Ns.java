package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ns implements Hs {
    final /* synthetic */ C1463et a;

    Ns(C1463et c1463et) {
        this.a = c1463et;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.sendEventsBuffer();
    }
}
