package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Um {
    private final Vm a;
    private final Wm b;
    private final C1441dy c;
    private _m d;
    private final C1996z e;
    private final Cd f;
    private final Rn g;
    private final C1737p h;
    private boolean i;
    private final Runnable j;

    /* JADX WARN: Illegal instructions before constructor call */
    public Um(Vm vm) {
        Context context = vm.a.a;
        _m _mVar = vm.f;
        this(vm, new Rn(context, _mVar == null ? null : _mVar.m));
    }

    private void d() {
        _m _mVar = this.d;
        boolean z = _mVar != null && _mVar.i;
        if (this.i != z) {
            this.i = z;
            if (z) {
                f();
            } else {
                e();
            }
        }
    }

    private void e() {
        this.a.a.b.a(this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        _m _mVar = this.d;
        if (_mVar != null) {
            long j = _mVar.h;
            if (j > 0) {
                this.a.a.b.a(this.j, j);
            }
        }
    }

    public void b() {
        d();
    }

    public void c() {
        e();
    }

    private Um(Vm vm, Rn rn) {
        this(vm, new Wm(vm.a.a), new C1441dy(), Ba.g().c(), Ba.g().b(), Cd.a(vm.a.a), rn, new Fa.a());
    }

    public void a(_m _mVar) {
        this.d = _mVar;
        this.g.a(_mVar == null ? null : _mVar.m);
        d();
    }

    public void a() {
        Zm zm = new Zm();
        zm.b(this.c.a());
        zm.a(this.c.c());
        this.g.b();
        zm.b(C1870ud.a(this.f.c().b()));
        this.a.c.a((Wu) new Tm(this, zm));
        zm.a(this.e.b());
        zm.a(C1377bn.a.a(this.h.b()));
        this.b.a(zm);
        this.a.d.a();
        this.a.e.a();
    }

    Um(Vm vm, Wm wm, C1441dy c1441dy, C1996z c1996z, C1737p c1737p, Cd cd, Rn rn, Fa.a aVar) {
        this.j = new Sm(this);
        this.a = vm;
        this.b = wm;
        this.c = c1441dy;
        this.d = vm.f;
        this.e = c1996z;
        this.h = c1737p;
        this.f = cd;
        this.g = rn;
        cd.c().a(aVar.a(this.a.a.b, this.g, this.f.c()));
    }
}
