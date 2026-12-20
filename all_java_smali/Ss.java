package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ss implements Hs {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ Throwable c;
    final /* synthetic */ C1463et d;

    Ss(C1463et c1463et, String str, String str2, Throwable th) {
        this.d = c1463et;
        this.a = str;
        this.b = str2;
        this.c = th;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportError(this.a, this.b, this.c);
    }
}
