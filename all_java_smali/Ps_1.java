package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ps implements Hs {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ C1463et c;

    Ps(C1463et c1463et, String str, String str2) {
        this.c = c1463et;
        this.a = str;
        this.b = str2;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportEvent(this.a, this.b);
    }
}
