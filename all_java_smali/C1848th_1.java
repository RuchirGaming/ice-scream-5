package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1848th {
    private final Qe a;
    private final C1796rh b;
    private final a c;
    private final C1815sa d;
    private final InterfaceC1585jh<C1639lh> e;
    private final InterfaceC1585jh<C1639lh> f;
    private C1612kh g;
    private b h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.th$a */
    public interface a {
        void a(W w, C1874uh c1874uh);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.th$b */
    public enum b {
        EMPTY,
        BACKGROUND,
        FOREGROUND
    }

    public C1848th(Qe qe, C1796rh c1796rh, a aVar) {
        this(qe, c1796rh, aVar, new C1558ih(qe, c1796rh), new C1532hh(qe, c1796rh), new C1815sa(qe.j()));
    }

    private C1612kh f(W w) {
        this.h = b.BACKGROUND;
        long jD = w.d();
        C1612kh c1612khA = this.f.a(new C1639lh(jD, w.e()));
        if (this.a.r().c()) {
            this.c.a(W.a(w, this.d), a(c1612khA, w.d()));
        } else if (w.l() == C1789ra.a.EVENT_TYPE_FIRST_ACTIVATION.b()) {
            this.c.a(w, a(c1612khA, jD));
            this.c.a(W.a(w, this.d), a(c1612khA, jD));
        }
        return c1612khA;
    }

    private C1612kh g(W w) {
        long jD = w.d();
        C1612kh c1612khA = this.e.a(new C1639lh(jD, w.e()));
        this.h = b.FOREGROUND;
        this.a.o().c();
        this.c.a(W.a(w, this.d), a(c1612khA, jD));
        return c1612khA;
    }

    private C1612kh h(W w) {
        if (this.h != null) {
            return this.g;
        }
        C1612kh c1612khA = this.e.a();
        if (!a(c1612khA, w)) {
            return c1612khA;
        }
        C1612kh c1612khA2 = this.f.a();
        if (a(c1612khA2, w)) {
            return null;
        }
        return c1612khA2;
    }

    private void i(W w) {
        if (this.h == null) {
            C1612kh c1612khA = this.e.a();
            if (b(c1612khA, w)) {
                this.g = c1612khA;
                this.h = b.FOREGROUND;
                return;
            }
            C1612kh c1612khA2 = this.f.a();
            if (b(c1612khA2, w)) {
                this.g = c1612khA2;
                this.h = b.BACKGROUND;
            } else {
                this.g = null;
                this.h = b.EMPTY;
            }
        }
    }

    public C1874uh a(W w) {
        return a(b(w), w.d());
    }

    public synchronized C1612kh b(W w) {
        i(w);
        if (this.h != b.EMPTY && !b(this.g, w)) {
            this.h = b.EMPTY;
            this.g = null;
        }
        int i = C1822sh.a[this.h.ordinal()];
        if (i == 1) {
            return this.g;
        }
        if (i != 2) {
            C1612kh c1612khF = f(w);
            this.g = c1612khF;
            return c1612khF;
        }
        this.g.c(w.d());
        return this.g;
    }

    public synchronized void c(W w) {
        i(w);
        int i = C1822sh.a[this.h.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c(this.g, w);
                this.g = g(w);
            } else if (i == 3) {
                this.g = g(w);
            }
        } else if (b(this.g, w)) {
            this.g.c(w.d());
        } else {
            this.g = g(w);
        }
    }

    public C1874uh d(W w) {
        C1612kh c1612khH = h(w);
        return c1612khH != null ? new C1874uh().c(c1612khH.b()).a(c1612khH.d()).b(c1612khH.c()).a(c1612khH.f()) : a(w.e());
    }

    public synchronized void e(W w) {
        b(w).a(false);
        if (this.h != b.EMPTY) {
            c(this.g, w);
        }
        this.h = b.EMPTY;
    }

    public synchronized long a() {
        C1612kh c1612kh;
        c1612kh = this.g;
        return c1612kh == null ? 10000000000L : c1612kh.b() - 1;
    }

    public C1848th(Qe qe, C1796rh c1796rh, a aVar, InterfaceC1585jh<C1639lh> interfaceC1585jh, InterfaceC1585jh<C1639lh> interfaceC1585jh2, C1815sa c1815sa) {
        this.h = null;
        this.a = qe;
        this.c = aVar;
        this.e = interfaceC1585jh;
        this.f = interfaceC1585jh2;
        this.b = c1796rh;
        this.d = c1815sa;
    }

    public C1874uh a(long j) {
        long jA = this.b.a();
        this.a.l().a(jA, EnumC1952xh.BACKGROUND, j);
        return new C1874uh().c(jA).a(EnumC1952xh.BACKGROUND).a(0L).b(0L);
    }

    private void c(C1612kh c1612kh, W w) {
        if (c1612kh.g()) {
            this.c.a(W.a(w), a(c1612kh));
            c1612kh.a(false);
        }
        c1612kh.h();
    }

    private boolean a(C1612kh c1612kh, W w) {
        if (c1612kh == null) {
            return false;
        }
        return c1612kh.b(w.d());
    }

    private boolean b(C1612kh c1612kh, W w) {
        if (c1612kh == null) {
            return false;
        }
        if (c1612kh.b(w.d())) {
            return true;
        }
        c(c1612kh, w);
        return false;
    }

    private C1874uh a(C1612kh c1612kh) {
        return new C1874uh().c(c1612kh.b()).a(c1612kh.f()).a(c1612kh.d()).b(c1612kh.a());
    }

    private C1874uh a(C1612kh c1612kh, long j) {
        return new C1874uh().c(c1612kh.b()).a(c1612kh.d()).b(c1612kh.a(j)).a(c1612kh.f());
    }
}
