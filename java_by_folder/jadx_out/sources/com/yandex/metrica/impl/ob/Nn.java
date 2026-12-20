package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Nn {
    private final C1618kn a;
    private final Hv b;
    private final Cd c;
    private final C1431dn d;
    private final Mj e;

    public Nn(C1618kn c1618kn, Hv hv, Cd cd, Mj mj) {
        this(c1618kn, hv, cd, mj, Ba.g().h());
    }

    private void a() {
        boolean zG = this.e.g();
        this.a.a(zG);
        this.c.a(zG);
        this.b.a(zG);
        this.d.b();
    }

    public void b(Object obj) {
        this.a.b(obj);
        this.b.b();
    }

    public Nn(C1618kn c1618kn, Hv hv, Cd cd, Mj mj, C1431dn c1431dn) {
        this.a = c1618kn;
        this.b = hv;
        this.c = cd;
        this.e = mj;
        this.d = c1431dn;
        c1431dn.a(hv);
        a();
    }

    public void a(Object obj) {
        this.a.a(obj);
        this.b.a();
    }

    public void a(boolean z) {
        this.a.a(z);
        this.b.a(z);
        this.c.a(z);
        this.e.e(z);
    }

    public void a(C1411cu c1411cu) {
        this.d.a(c1411cu);
        this.c.a(c1411cu);
        this.b.a(c1411cu);
    }
}
