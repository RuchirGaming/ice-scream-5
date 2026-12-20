package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bs implements InterfaceC1555id {
    private final C1989ys a;
    private final Tj<Cs> b;
    private final C1741pd c;
    private final Gy d;
    private final C1631l.b e;
    private final C1631l f;
    private final C1937ws g;
    private boolean h;
    private Ot i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private boolean n;
    private boolean o;
    private boolean p;
    private final Object q;

    public Bs(Context context, Gy gy) {
        this(new C1989ys(context, null, gy), InterfaceC1509gl.a.a(Cs.class).a(context), new C1741pd(), gy, Ba.g().a());
    }

    private void d() {
        if (this.c.a(this.m, this.i.a, "should collect sdk as usual")) {
            b();
        }
    }

    private void e() {
        if (this.k - this.l >= this.i.b) {
            b();
        }
    }

    private void f() {
        if (this.o) {
            g();
        } else {
            d();
        }
    }

    private void g() {
        if (this.c.a(this.m, this.i.d, "should retry sdk collecting")) {
            b();
        }
    }

    void c() {
        Cs cs = this.b.read();
        this.m = cs.c;
        this.n = cs.d;
        this.o = cs.e;
    }

    public void a(C1411cu c1411cu) {
        c();
        b(c1411cu);
    }

    public void b(C1411cu c1411cu) {
        boolean zC = c(c1411cu);
        synchronized (this.q) {
            if (c1411cu != null) {
                this.j = c1411cu.q.e;
                this.i = c1411cu.E;
                this.k = c1411cu.I;
                this.l = c1411cu.J;
                this.a.a(c1411cu);
            } else {
                this.a.a(c1411cu);
            }
            throw th;
        }
        if (zC) {
            a();
        }
    }

    Bs(C1989ys c1989ys, Tj<Cs> tj, C1741pd c1741pd, Gy gy, C1631l c1631l) {
        this.p = false;
        this.q = new Object();
        this.a = c1989ys;
        this.b = tj;
        this.g = new C1937ws(tj, new C2015zs(this));
        this.c = c1741pd;
        this.d = gy;
        this.e = new As(this);
        this.f = c1631l;
    }

    private boolean c(C1411cu c1411cu) {
        Ot ot;
        if (c1411cu == null) {
            return false;
        }
        return (!this.j && c1411cu.q.e) || (ot = this.i) == null || !ot.equals(c1411cu.E) || this.k != c1411cu.I || this.l != c1411cu.J || this.a.b(c1411cu);
    }

    public void a() {
        synchronized (this.q) {
            if (this.j && this.i != null) {
                if (this.n) {
                    f();
                } else {
                    e();
                }
            }
        }
    }

    void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (!this.p) {
            this.f.a(this.i.c, this.d, this.e);
        } else {
            this.a.a(this.g);
        }
    }
}
