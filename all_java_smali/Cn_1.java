package com.yandex.metrica.impl.ob;

import android.location.Location;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Cn {
    private final C1777qn a;
    private final Um b;
    private final Jn c;
    private final C1983ym d;
    private final Dn e;

    public Cn(Dn dn) {
        En en = new En(dn.a.a);
        C2009zm c2009zm = dn.a;
        this(dn, en, new Jn(c2009zm.a, dn.b, dn.c, dn.d, dn.e, c2009zm.b), new C1983ym(dn.c, dn.d, dn.e));
    }

    public void a() {
        this.c.a();
    }

    public Location b() {
        return this.a.b();
    }

    public void c() {
        this.a.a();
        this.b.a();
    }

    public void d() {
        this.a.c();
        this.b.b();
    }

    public void e() {
        this.a.d();
        this.b.c();
    }

    private Cn(Dn dn, En en, Jn jn, C1983ym c1983ym) {
        this(dn, en, C1802rn.a(dn, jn, c1983ym, en.a()), jn, c1983ym);
    }

    public void a(C1411cu c1411cu) {
        this.c.a(c1411cu);
        this.a.a(c1411cu);
    }

    public void a(_m _mVar) {
        this.c.a(_mVar);
        this.d.a(_mVar);
        this.a.a(_mVar);
        this.b.a(_mVar);
    }

    private Cn(Dn dn, En en, C1802rn c1802rn, Jn jn, C1983ym c1983ym) {
        this(dn, en, c1802rn, new Fn(dn.a.a, dn.c, jn, c1983ym, dn.b.Q), jn, c1983ym);
    }

    private Cn(Dn dn, En en, C1802rn c1802rn, Fn fn, Jn jn, C1983ym c1983ym) {
        this(dn, new C1777qn(c1802rn, fn), new Um(Vm.a(dn, jn, c1983ym, en.c(), en.b())), jn, c1983ym);
    }

    Cn(Dn dn, C1777qn c1777qn, Um um, Jn jn, C1983ym c1983ym) {
        this.e = dn;
        this.a = c1777qn;
        this.b = um;
        this.c = jn;
        this.d = c1983ym;
    }
}
