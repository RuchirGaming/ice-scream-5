package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1853tm extends Mn<Em> {
    private final String c;

    public C1853tm(Qm qm, String str) {
        this(qm, str, new C1741pd());
    }

    C1853tm(Qm qm, String str, C1741pd c1741pd) {
        super(qm, c1741pd);
        this.c = str;
    }

    @Override // com.yandex.metrica.impl.ob.Mn
    protected String a() {
        return this.c;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1827sm
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Em em) {
        Dm dm = em.b;
        return dm != null && a(dm.b);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1827sm
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(Em em) {
        return em.a.a;
    }
}
