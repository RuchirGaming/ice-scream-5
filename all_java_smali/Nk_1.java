package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Nk implements InterfaceC1774qk<At, C1702nq.a> {
    private final Rk a;
    private final Qk b;

    public Nk() {
        this(new Rk(), new Qk());
    }

    Nk(Rk rk, Qk qk) {
        this.a = rk;
        this.b = qk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a a(At at) {
        C1702nq.a aVar = new C1702nq.a();
        aVar.b = this.a.a(at.a);
        aVar.c = this.b.a(at.b);
        aVar.d = at.c;
        aVar.e = at.d;
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public At b(C1702nq.a aVar) {
        return new At(this.a.b(aVar.b), this.b.b(aVar.c), aVar.d, aVar.e);
    }
}
