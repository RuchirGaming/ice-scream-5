package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1999zc implements Zr {
    final /* synthetic */ Ac a;

    C1999zc(Ac ac) {
        this.a = ac;
    }

    @Override // com.yandex.metrica.impl.ob.Zr
    public void a(Xr xr) {
        this.a.b.b.a(xr);
        this.a.b.b(xr.a);
        a();
    }

    @Override // com.yandex.metrica.impl.ob.Zr
    public void a(Throwable th) {
        this.a.b.b.a((Xr) null);
        a();
    }

    private void a() {
        this.a.b.c.s();
    }
}
