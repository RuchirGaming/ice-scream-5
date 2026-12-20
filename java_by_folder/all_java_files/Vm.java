package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Vm {
    public final C2009zm a;
    public final Cd b;
    public final Hv c;
    public final Jn d;
    public final C1983ym e;
    public final _m f;

    Vm(C2009zm c2009zm, _m _mVar, Cd cd, Hv hv, Jn jn, C1983ym c1983ym) {
        this.a = c2009zm;
        this.b = cd;
        this.c = hv;
        this.d = jn;
        this.e = c1983ym;
        this.f = _mVar;
    }

    static Vm a(Dn dn, Jn jn, C1983ym c1983ym, Cd cd, Hv hv) {
        return new Vm(dn.a, dn.c, cd, hv, jn, c1983ym);
    }
}
