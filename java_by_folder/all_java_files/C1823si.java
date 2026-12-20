package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.si, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1823si implements InterfaceC1481fk<C1640li, Tp> {
    private final C1953xi a;

    public C1823si() {
        this(new C1953xi());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1640li b(Tp tp) {
        a(tp);
        throw null;
    }

    C1823si(C1953xi c1953xi) {
        this.a = c1953xi;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Tp a(C1640li c1640li) {
        Tp tpA = this.a.a(c1640li.a);
        tpA.h = 1;
        tpA.i = new Tp.a();
        tpA.i.b = c1640li.b;
        return tpA;
    }

    public C1640li a(Tp tp) {
        throw new UnsupportedOperationException();
    }
}
