package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ai implements InterfaceC1481fk<C1720oi, Vp> {
    private C1979yi a = new C1979yi();

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1720oi b(Vp vp) {
        a(vp);
        throw null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Vp a(C1720oi c1720oi) {
        Vp vp = new Vp();
        Integer num = c1720oi.e;
        vp.g = num == null ? -1 : num.intValue();
        vp.f = c1720oi.d;
        vp.d = c1720oi.b;
        vp.c = c1720oi.a;
        vp.e = c1720oi.c;
        vp.h = this.a.a(c1720oi.f);
        return vp;
    }

    public C1720oi a(Vp vp) {
        throw new UnsupportedOperationException();
    }
}
