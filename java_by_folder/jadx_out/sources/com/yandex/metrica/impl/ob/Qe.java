package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.YandexMetrica;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Qe implements InterfaceC1342af, Ye, InterfaceC1403cm, C1650ls.d {
    private final Context a;
    private final Le b;
    private final Jj c;
    private final Hj e;
    private final Lc f;
    private final Hi g;
    private final C1397cg h;
    private final Yf i;
    private final C1658m j;
    private final a k;
    private volatile C1848th l;
    private final C1610kf m;
    private final C1371bh n;
    private final Wx o;
    private final Jx p;
    private final C1637lf q;
    private final Oe.a r;
    private final C1376bm s;
    private final Zl t;
    private final C1430dm u;
    private final C v;
    private final C1741pd w;
    private final Wo x = Ba.g().j();
    private final Mj d = Ba.g().r();

    Qe(Context context, Le le, a aVar, C1741pd c1741pd, Se se) {
        this.a = context.getApplicationContext();
        this.b = le;
        this.k = aVar;
        this.w = c1741pd;
        this.m = se.a(this);
        this.o = se.b().b();
        this.p = se.b().a();
        this.c = se.c().a();
        this.e = se.c().b();
        this.j = aVar.a(this.b, this.o, this.c);
        this.n = se.a();
        this.g = se.b(this);
        this.f = se.e(this);
        this.r = se.d(this);
        this.u = se.a(this.g, this.m);
        this.t = se.a(this.g);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.u);
        arrayList.add(this.t);
        this.s = se.a(arrayList, this);
        H();
        this.l = se.a(this, this.c, new Pe(this));
        if (this.p.c()) {
            this.p.a("Read app environment for component %s. Value: %s", this.b.toString(), this.j.a().a);
        }
        this.q = se.a(this.c, this.l, this.g, this.j, this.f);
        Yf yfC = se.c(this);
        this.i = yfC;
        this.h = se.a(this, yfC);
        this.v = se.a(this.c);
        this.g.d();
    }

    private void H() {
        long libraryApiLevel = YandexMetrica.getLibraryApiLevel();
        if (this.c.i() < libraryApiLevel) {
            this.r.a(new C2011zo(q())).a();
            this.c.c(libraryApiLevel).a();
        }
    }

    public boolean A() {
        return this.d.c();
    }

    public void B() {
        this.q.b();
    }

    public boolean C() {
        C1650ls c1650lsP = p();
        return c1650lsP.Z() && c1650lsP.C() && this.w.b(this.q.a(), c1650lsP.Q(), "need to check permissions");
    }

    public boolean D() {
        return this.q.e() && p().C();
    }

    public boolean E() {
        return this.q.d() && p().W() && p().C();
    }

    public boolean F() {
        C1650ls c1650lsP = p();
        return c1650lsP.Z() && this.w.b(this.q.a(), c1650lsP.R(), "should force send permissions");
    }

    public void G() {
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public synchronized void a(Tt tt, C1411cu c1411cu) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1403cm
    public synchronized void b() {
        this.f.b();
    }

    @Override // com.yandex.metrica.impl.ob.Te
    public void destroy() {
        C1818sd.a((Closeable) this.f);
        C1818sd.a((Closeable) this.g);
    }

    @Override // com.yandex.metrica.impl.ob.C1650ls.d
    public boolean e() {
        return !(this.x.a().d && this.m.c().y);
    }

    public void f() {
        this.j.b();
        this.k.a(this.j.a(), this.c);
    }

    public int g() {
        return this.c.e();
    }

    public C h() {
        return this.v;
    }

    public Jj i() {
        return this.c;
    }

    public Context j() {
        return this.a;
    }

    public String k() {
        return this.c.o();
    }

    public Hi l() {
        return this.g;
    }

    public C1371bh m() {
        return this.n;
    }

    protected Yf n() {
        return this.i;
    }

    public C1376bm o() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1650ls p() {
        return (C1650ls) this.m.a();
    }

    @Deprecated
    public final Ao q() {
        return new Ao(this.a, this.b.a());
    }

    public Hj r() {
        return this.e;
    }

    public String s() {
        return this.c.m();
    }

    public Wx t() {
        return this.o;
    }

    public C1637lf u() {
        return this.q;
    }

    public CounterConfiguration.a v() {
        return CounterConfiguration.a.MANUAL;
    }

    public Mj w() {
        return this.d;
    }

    public C1848th x() {
        return this.l;
    }

    public C1411cu y() {
        return this.m.c();
    }

    public void z() {
        this.c.b(g() + 1).a();
        this.m.d();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1342af
    public void a(W w) {
        if (this.o.c()) {
            this.o.a(w, "Event received on service");
        }
        if (C1818sd.b(this.b.a())) {
            this.h.b(w);
        }
    }

    public void b(W w) {
        this.j.a(w.b());
        C1658m.a aVarA = this.j.a();
        if (this.k.b(aVarA, this.c) && this.o.c()) {
            this.o.a("Save new app environment for %s. Value: %s", a(), aVarA.a);
        }
    }

    static class a {
        private final HashMap<String, C1658m> a = new HashMap<>();

        a() {
        }

        public synchronized C1658m a(Le le, Wx wx, Jj jj) {
            C1658m c1658m;
            c1658m = this.a.get(le.toString());
            if (c1658m == null) {
                C1658m.a aVarC = jj.c();
                c1658m = new C1658m(aVarC.a, aVarC.b, wx);
                this.a.put(le.toString(), c1658m);
            }
            return c1658m;
        }

        public synchronized boolean b(C1658m.a aVar, Jj jj) {
            boolean z;
            if (aVar.b > jj.c().b) {
                jj.a(aVar).a();
                z = true;
            } else {
                z = false;
            }
            return z;
        }

        public synchronized void a(C1658m.a aVar, Jj jj) {
            jj.a(aVar).a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1342af
    public synchronized void a(Ge.a aVar) {
        this.m.a(aVar);
        b(aVar);
    }

    private void b(Ge.a aVar) {
        if (Cx.c(aVar.k)) {
            this.o.f();
        } else if (Cx.a(aVar.k)) {
            this.o.e();
        }
    }

    @Override // com.yandex.metrica.impl.ob.We
    public Le a() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public synchronized void a(C1411cu c1411cu) {
        this.m.a(c1411cu);
        this.g.a(c1411cu);
        this.s.c();
    }

    public void b(String str) {
        this.c.g(str).a();
    }

    public void a(String str) {
        this.c.h(str).a();
    }
}
