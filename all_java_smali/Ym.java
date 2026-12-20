package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ym extends AbstractC1931wm {
    public Ym(C1802rn c1802rn, Mj mj) {
        this(c1802rn, mj, new C1661mc());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1931wm
    public Qm a() {
        return new Xm(this);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1931wm
    protected String b() {
        return "network";
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1931wm
    protected String c() {
        return "lbs";
    }

    Ym(C1802rn c1802rn, Mj mj, C1661mc c1661mc) {
        super(c1802rn, mj, c1661mc);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1931wm
    protected InterfaceC1752po a(C1726oo c1726oo) {
        return this.c.a(c1726oo);
    }
}
