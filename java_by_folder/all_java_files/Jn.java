package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Jn implements InterfaceC1906vn {
    private final Context a;
    private C1411cu b;
    private volatile _m c;
    private final Pi d;
    private final Oi e;
    private final InterfaceC1468ey f;
    private final Zn g;
    private final C1631l h;
    private final C1631l.b i;
    private final Gy j;
    private boolean k;

    public Jn(Context context, C1411cu c1411cu, _m _mVar, Pi pi, Oi oi, Gy gy) {
        this(context, c1411cu, _mVar, pi, oi, gy, new C1441dy(), new Zn(), Ba.g().a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        Wb wbI = Ba.g().i();
        _m _mVar = this.c;
        if (_mVar == null || wbI == null) {
            return;
        }
        wbI.c(this.g.a(this.a, this.b, _mVar, this));
    }

    private void c() {
        if (this.k) {
            b();
        } else {
            this.h.a(C1631l.a, this.j, this.i);
        }
    }

    private boolean d() {
        return c(this.d) || c(this.e);
    }

    private boolean a(Fi fi) {
        _m _mVar = this.c;
        return _mVar != null && a(fi, _mVar.e);
    }

    Jn(Context context, C1411cu c1411cu, _m _mVar, Pi pi, Oi oi, Gy gy, InterfaceC1468ey interfaceC1468ey, Zn zn, C1631l c1631l) {
        this.k = false;
        this.a = context;
        this.c = _mVar;
        this.b = c1411cu;
        this.d = pi;
        this.e = oi;
        this.j = gy;
        this.f = interfaceC1468ey;
        this.g = zn;
        this.h = c1631l;
        this.i = new In(this);
    }

    private boolean c(Fi fi) {
        return this.c != null && (b(fi) || a(fi));
    }

    private boolean a(Fi fi, long j) {
        return this.f.a() - fi.a() > j;
    }

    private boolean b(Fi fi) {
        _m _mVar = this.c;
        return _mVar != null && b(fi, (long) _mVar.c);
    }

    public void a(C1411cu c1411cu) {
        this.b = c1411cu;
    }

    private boolean b(Fi fi, long j) {
        return fi.c() >= j;
    }

    public void a(_m _mVar) {
        this.c = _mVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1906vn
    public void a() {
        if (d()) {
            c();
        }
    }
}
