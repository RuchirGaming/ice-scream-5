package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Xs implements Hs {
    final /* synthetic */ String a;
    final /* synthetic */ C1463et b;

    Xs(C1463et c1463et, String str) {
        this.b = c1463et;
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.setUserProfileID(this.a);
    }
}
