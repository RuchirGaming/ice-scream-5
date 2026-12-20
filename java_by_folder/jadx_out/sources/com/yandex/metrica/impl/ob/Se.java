package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Se {
    private final a a;
    private final b b;
    protected final Context c;
    private final Le d;
    private final Ge.a e;
    private final AbstractC1518gu f;
    private final C1411cu g;
    private final C1650ls.e h;
    private final C1969xy i;
    private final Gy j;
    private final int k;

    static class a {
        private final String a;

        a(String str) {
            this.a = str;
        }

        Jx a() {
            return Mx.a(this.a);
        }

        Wx b() {
            return Mx.b(this.a);
        }
    }

    static class b {
        private final Le a;
        private final C1616kl b;

        b(Context context, Le le) {
            this(le, C1616kl.a(context));
        }

        Jj a() {
            return new Jj(this.b.b(this.a));
        }

        Hj b() {
            return new Hj(this.b.b(this.a));
        }

        b(Le le, C1616kl c1616kl) {
            this.a = le;
            this.b = c1616kl;
        }
    }

    Se(Context context, Le le, Ge.a aVar, AbstractC1518gu abstractC1518gu, C1411cu c1411cu, C1650ls.e eVar, Gy gy, int i) {
        this(context, le, aVar, abstractC1518gu, c1411cu, eVar, gy, new C1969xy(), i, new a(aVar.d), new b(context, le));
    }

    C1371bh a() {
        return new C1371bh(this.c, this.d, this.k);
    }

    a b() {
        return this.a;
    }

    b c() {
        return this.b;
    }

    Oe.a d(Qe qe) {
        return new Oe.a(qe);
    }

    Lc<Qe> e(Qe qe) {
        return new Lc<>(qe, this.f.a(), this.j);
    }

    Se(Context context, Le le, Ge.a aVar, AbstractC1518gu abstractC1518gu, C1411cu c1411cu, C1650ls.e eVar, Gy gy, C1969xy c1969xy, int i, a aVar2, b bVar) {
        this.c = context;
        this.d = le;
        this.e = aVar;
        this.f = abstractC1518gu;
        this.g = c1411cu;
        this.h = eVar;
        this.j = gy;
        this.i = c1969xy;
        this.k = i;
        this.a = aVar2;
        this.b = bVar;
    }

    C1610kf a(Qe qe) {
        return new C1610kf(new C1650ls.c(qe, this.h), this.g, new C1650ls.a(this.e));
    }

    Hi b(Qe qe) {
        return new Hi(qe, C1616kl.a(this.c).c(this.d));
    }

    Yf c(Qe qe) {
        return new Yf(qe);
    }

    C1848th a(Qe qe, Jj jj, C1848th.a aVar) {
        return new C1848th(qe, new C1796rh(jj), aVar);
    }

    C1637lf a(Jj jj, C1848th c1848th, Hi hi, C1658m c1658m, Lc lc) {
        return new C1637lf(jj, c1848th, hi, c1658m, this.i, this.k, new Re(this, lc));
    }

    C1397cg<AbstractC1744pg, Qe> a(Qe qe, Yf yf) {
        return new C1397cg<>(yf, qe);
    }

    Zl a(Hi hi) {
        return new Zl(hi);
    }

    C1430dm a(Hi hi, C1610kf c1610kf) {
        return new C1430dm(hi, c1610kf);
    }

    C1376bm a(List<_l> list, InterfaceC1403cm interfaceC1403cm) {
        return new C1376bm(list, interfaceC1403cm);
    }

    C a(Jj jj) {
        return new C(this.c, jj);
    }
}
