package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Ba implements InterfaceC1555id {
    private static volatile Ba a;
    private final Context b;
    private volatile Wr c;
    private volatile Is d;
    private volatile C1831sq e;
    private volatile C1608kd f;
    private volatile Bs h;
    private volatile C1893va i;
    private volatile Hv k;
    private volatile C1996z l;
    private volatile C1737p m;
    private volatile C1394cd n;
    private volatile Wb o;
    private volatile C1431dn p;
    private volatile C1698nm q;
    private volatile Wo r;
    private volatile D s;
    private volatile Mj t;
    private volatile Ny j = new Ny();
    private volatile C1631l g = new C1631l();

    private Ba(Context context) {
        this.b = context;
        this.l = new C1996z(context, this.j.b());
        this.m = new C1737p(context, this.j.b());
    }

    public static void a(Context context) {
        if (a == null) {
            synchronized (Ba.class) {
                if (a == null) {
                    a = new Ba(context.getApplicationContext());
                }
            }
        }
    }

    public static Ba g() {
        return a;
    }

    private void w() {
        if (this.o == null) {
            Wb wb = new Wb(this.b, p().h(), r());
            wb.setName(Ly.a("YMM-NC"));
            wb.start();
            this.o = wb;
        }
    }

    private void x() {
        if (this.r == null) {
            synchronized (this) {
                if (this.r == null) {
                    this.r = new Wo(this.b, r());
                }
            }
        }
    }

    public C1737p b() {
        return this.m;
    }

    public C1996z c() {
        return this.l;
    }

    public D d() {
        if (this.s == null) {
            synchronized (this) {
                if (this.s == null) {
                    this.s = new D(this.b);
                }
            }
        }
        return this.s;
    }

    public Context e() {
        return this.b;
    }

    public C1893va f() {
        if (this.i == null) {
            synchronized (this) {
                if (this.i == null) {
                    this.i = new C1893va();
                }
            }
        }
        return this.i;
    }

    public C1431dn h() {
        C1431dn c1431dn = this.p;
        if (c1431dn == null) {
            synchronized (this) {
                c1431dn = this.p;
                if (c1431dn == null) {
                    c1431dn = new C1431dn(this.b);
                    this.p = c1431dn;
                }
            }
        }
        return c1431dn;
    }

    public Wb i() {
        return this.o;
    }

    public Wo j() {
        x();
        return this.r;
    }

    public C1831sq k() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = new C1831sq(this.b, InterfaceC1509gl.a.a(C1831sq.a.class).a(this.b), s(), n(), this.j.g());
                }
            }
        }
        return this.e;
    }

    public Wr l() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = new Wr();
                }
            }
        }
        return this.c;
    }

    public Bs m() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    this.h = new Bs(this.b, this.j.g());
                }
            }
        }
        return this.h;
    }

    public Is n() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = new Is();
                }
            }
        }
        return this.d;
    }

    public synchronized C1394cd o() {
        return this.n;
    }

    public Ny p() {
        return this.j;
    }

    public C1698nm q() {
        if (this.q == null) {
            synchronized (this) {
                if (this.q == null) {
                    this.q = new C1698nm(new C1698nm.e(), new C1698nm.b(), p().b(), "ServiceInternal");
                }
            }
        }
        return this.q;
    }

    public Mj r() {
        if (this.t == null) {
            synchronized (this) {
                if (this.t == null) {
                    this.t = new Mj(C1616kl.a(this.b).f());
                }
            }
        }
        return this.t;
    }

    public C1608kd s() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    this.f = new C1608kd(new C1608kd.b(r()));
                }
            }
        }
        return this.f;
    }

    public Hv t() {
        if (this.k == null) {
            synchronized (this) {
                if (this.k == null) {
                    this.k = new Hv(this.b, p().i());
                }
            }
        }
        return this.k;
    }

    public synchronized void u() {
        this.l.c();
        this.m.c();
        k().a();
        this.g.a();
        x();
        w();
        h().a();
    }

    public void v() {
        this.l.destroy();
        this.m.a();
        if (this.p != null) {
            this.p.destroy();
        }
        Wb wb = this.o;
        if (wb != null) {
            wb.b();
        }
    }

    public C1631l a() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = new C1631l();
                }
            }
        }
        return this.g;
    }

    public void a(C1411cu c1411cu) {
        if (this.q != null) {
            this.q.a(c1411cu);
        }
        if (this.h != null) {
            this.h.b(c1411cu);
        }
        if (this.i != null) {
            this.i.a(c1411cu);
        }
    }

    public synchronized void a(C1421dd c1421dd) {
        this.n = new C1394cd(this.b, c1421dd);
    }
}
