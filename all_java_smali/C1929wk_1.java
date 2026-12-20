package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1929wk implements InterfaceC1774qk<Pn, C1702nq.t> {
    private final C1748pk a;

    public C1929wk() {
        this(new C1748pk());
    }

    C1929wk(C1748pk c1748pk) {
        this.a = c1748pk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.t a(Pn pn) {
        C1702nq.t tVar = new C1702nq.t();
        tVar.b = pn.a;
        tVar.c = pn.b;
        List<Pm> list = pn.c;
        tVar.d = list == null ? new C1702nq.t.a[0] : this.a.a(list);
        return tVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Pn b(C1702nq.t tVar) {
        return new Pn(tVar.b, tVar.c, C1818sd.a((Object[]) tVar.d) ? null : this.a.b(tVar.d));
    }
}
