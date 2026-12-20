package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gm extends Mn<Jm> {
    public Gm(Qm qm) {
        this(qm, new C1741pd());
    }

    @Override // com.yandex.metrica.impl.ob.Mn
    protected String a() {
        return "fused";
    }

    Gm(Qm qm, C1741pd c1741pd) {
        super(qm, c1741pd);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1827sm
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(Jm jm) {
        return jm.a.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1827sm
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Jm jm) {
        Hm hm = jm.b;
        return hm != null && a(hm.c);
    }
}
