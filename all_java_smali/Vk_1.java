package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Vk implements InterfaceC1481fk<Zw, C1702nq.p> {
    private final Uk a;

    public Vk() {
        this(new Uk());
    }

    Vk(Uk uk) {
        this.a = uk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.p a(Zw zw) {
        C1702nq.p pVar = new C1702nq.p();
        pVar.b = zw.a;
        pVar.c = zw.b;
        pVar.d = zw.c;
        pVar.e = zw.d;
        pVar.j = zw.e;
        pVar.k = zw.f;
        pVar.l = zw.g;
        pVar.m = zw.h;
        pVar.o = zw.i;
        pVar.f = zw.j;
        pVar.g = zw.k;
        pVar.h = zw.l;
        pVar.i = zw.m;
        pVar.n = this.a.a(zw.n);
        return pVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Zw b(C1702nq.p pVar) {
        return new Zw(pVar.b, pVar.c, pVar.d, pVar.e, pVar.j, pVar.k, pVar.l, pVar.m, pVar.o, pVar.f, pVar.g, pVar.h, pVar.i, this.a.b(pVar.n));
    }
}
