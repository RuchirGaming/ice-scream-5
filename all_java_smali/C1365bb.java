package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1365bb implements C1551i.a {
    final /* synthetic */ Gy a;
    final /* synthetic */ Xa b;
    final /* synthetic */ C1792rd c;
    final /* synthetic */ C1792rd d;
    final /* synthetic */ C1419db e;

    C1365bb(C1419db c1419db, Gy gy, Xa xa, C1792rd c1792rd, C1792rd c1792rd2) {
        this.e = c1419db;
        this.a = gy;
        this.b = xa;
        this.c = c1792rd;
        this.d = c1792rd2;
    }

    @Override // com.yandex.metrica.impl.ob.C1551i.a
    public void a() {
        this.a.execute(new RunnableC1338ab(this, this.e.v.a()));
    }
}
