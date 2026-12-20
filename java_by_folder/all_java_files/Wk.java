package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wk implements InterfaceC1481fk<C1812rx, C1702nq.q> {
    private final Uk a;

    public Wk() {
        this(new Uk());
    }

    Wk(Uk uk) {
        this.a = uk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.q a(C1812rx c1812rx) {
        C1702nq.q qVar = new C1702nq.q();
        qVar.b = c1812rx.a;
        qVar.c = c1812rx.b;
        qVar.d = c1812rx.c;
        qVar.e = c1812rx.d;
        qVar.f = c1812rx.e;
        qVar.g = c1812rx.f;
        qVar.h = c1812rx.g;
        qVar.i = this.a.a(c1812rx.h);
        return qVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1812rx b(C1702nq.q qVar) {
        return new C1812rx(qVar.b, qVar.c, qVar.d, qVar.e, qVar.f, qVar.g, qVar.h, this.a.b(qVar.i));
    }
}
