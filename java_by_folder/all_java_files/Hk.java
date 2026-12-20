package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hk implements InterfaceC1481fk<Ot, C1702nq.k> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.k a(Ot ot) {
        C1702nq.k kVar = new C1702nq.k();
        kVar.b = ot.a;
        kVar.c = ot.b;
        kVar.d = ot.c;
        kVar.e = ot.d;
        return kVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Ot b(C1702nq.k kVar) {
        return new Ot(kVar.b, kVar.c, kVar.d, kVar.e);
    }
}
