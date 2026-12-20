package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jk implements InterfaceC1774qk<Pt, C1702nq.l> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.l a(Pt pt) {
        C1702nq.l lVar = new C1702nq.l();
        lVar.b = pt.a;
        lVar.c = pt.b;
        lVar.d = Dx.a(pt.c);
        lVar.e = pt.d;
        lVar.f = pt.e;
        return lVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Pt b(C1702nq.l lVar) {
        return new Pt(lVar.b, lVar.c, Dx.a(lVar.d), lVar.e, lVar.f);
    }
}
