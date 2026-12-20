package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Rs implements Hs {
    final /* synthetic */ String a;
    final /* synthetic */ Throwable b;
    final /* synthetic */ C1463et c;

    Rs(C1463et c1463et, String str, Throwable th) {
        this.c = c1463et;
        this.a = str;
        this.b = th;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportError(this.a, this.b);
    }
}
