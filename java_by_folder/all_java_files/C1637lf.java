package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1637lf {
    private final Jj a;
    private C1848th b;
    private Hi c;
    private final C1969xy d;
    private final C1658m e;
    private final Ve f;
    private a g;
    private final InterfaceC1468ey h;
    private final int i;
    private long j;
    private long k;
    private int l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lf$a */
    public interface a {
        void a();
    }

    public C1637lf(Jj jj, C1848th c1848th, Hi hi, C1658m c1658m, C1969xy c1969xy, int i, a aVar) {
        this(jj, c1848th, hi, c1658m, c1969xy, i, aVar, new Ve(jj), new C1441dy());
    }

    public void a(W w) {
        this.b.b(w);
    }

    public void b(W w) {
        a(w, this.b.a(w));
    }

    public void c(W w) {
        b(w);
        b();
    }

    public void d(W w) {
        b(w);
        f();
    }

    public void e(W w) {
        b(w);
        c();
    }

    public void f(W w) {
        a(w, this.b.d(w));
    }

    public C1637lf(Jj jj, C1848th c1848th, Hi hi, C1658m c1658m, C1969xy c1969xy, int i, a aVar, Ve ve, InterfaceC1468ey interfaceC1468ey) {
        this.a = jj;
        this.b = c1848th;
        this.c = hi;
        this.e = c1658m;
        this.d = c1969xy;
        this.i = i;
        this.f = ve;
        this.h = interfaceC1468ey;
        this.g = aVar;
        this.j = jj.a(0L);
        this.k = this.a.l();
        this.l = this.a.h();
    }

    private void f() {
        long jB = this.h.b();
        this.j = jB;
        this.a.b(jB).a();
    }

    public void a(W w, C1874uh c1874uh) {
        if (TextUtils.isEmpty(w.m())) {
            w.d(this.a.o());
        }
        w.c(this.a.m());
        this.c.a(this.d.a(w).a(w), w.l(), c1874uh, this.e.a(), this.f);
        this.g.a();
    }

    public void b() {
        int i = this.i;
        this.l = i;
        this.a.d(i).a();
    }

    public void c() {
        long jB = this.h.b();
        this.k = jB;
        this.a.e(jB).a();
    }

    public boolean d() {
        return this.l < this.i;
    }

    public boolean e() {
        return this.h.b() - this.j > C1719oh.a;
    }

    public long a() {
        return this.k;
    }
}
