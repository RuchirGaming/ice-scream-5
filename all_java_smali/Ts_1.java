package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ts implements Hs {
    final /* synthetic */ Throwable a;
    final /* synthetic */ C1463et b;

    Ts(C1463et c1463et, Throwable th) {
        this.b = c1463et;
        this.a = th;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportUnhandledException(this.a);
    }
}
