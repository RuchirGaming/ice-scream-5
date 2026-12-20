package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1408cr extends Yx {
    final /* synthetic */ com.yandex.metrica.p.Ucc a;
    final /* synthetic */ boolean b;
    final /* synthetic */ C1434dr c;

    C1408cr(C1434dr c1434dr, com.yandex.metrica.p.Ucc ucc, boolean z) {
        this.c = c1434dr;
        this.a = ucc;
        this.b = z;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() throws Exception {
        this.c.a.d().d().a(new C1381br(this), this.b);
    }
}
