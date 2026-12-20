package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class K extends Ob {
    private final Ij a;

    /* JADX INFO: Access modifiers changed from: private */
    class c implements Ob.a {
        private final Ij a;

        public c(Ij ij) {
            this.a = ij;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            this.a.d(new Io("COOKIE_BROWSERS").a());
            this.a.d(new Io("BIND_ID_URL").a());
            Ia.a(context, "b_meta.dat");
            Ia.a(context, "browsers.dat");
        }
    }

    public K(Context context) {
        this(new Ij(C1616kl.a(context).b()));
    }

    @Override // com.yandex.metrica.impl.ob.Ob
    SparseArray<Ob.a> b() {
        return new J(this);
    }

    @Override // com.yandex.metrica.impl.ob.Ob
    protected int a(Eo eo) {
        return (int) this.a.a(-1L);
    }

    @Override // com.yandex.metrica.impl.ob.Ob
    protected void a(Eo eo, int i) {
        this.a.e(i);
        eo.f().a();
    }

    K(Ij ij) {
        this.a = ij;
    }

    static class a implements Ob.a {
        private final Ij a;

        a(Ij ij) {
            this.a = ij;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            String strI = this.a.i(null);
            String strK = this.a.k(null);
            String strJ = this.a.j(null);
            String strE = this.a.e((String) null);
            String strF = this.a.f((String) null);
            String strG = this.a.g((String) null);
            this.a.d(a(strI));
            this.a.h(a(strK));
            this.a.c(a(strJ));
            this.a.a(a(strE));
            this.a.b(a(strF));
            this.a.g(a(strG));
        }

        private Ra a(String str) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            return new Ra(str, zIsEmpty ? Na.UNKNOWN : Na.OK, zIsEmpty ? "no identifier saved in previous version" : null);
        }
    }

    static class b implements Ob.a {
        private Ij a;

        public b(Ij ij) {
            this.a = ij;
        }

        private boolean a(long j, long j2, long j3) {
            return j != j3 && j2 == j3;
        }

        private void b(Co co) {
            String strC = co.c(null);
            if (a(strC, this.a.f((String) null))) {
                this.a.m(strC);
            }
        }

        private void c(Co co) {
            String strD = co.d(null);
            if (a(strD, this.a.g((String) null))) {
                this.a.n(strD);
            }
        }

        private void d(Co co) {
            String strE = co.e(null);
            if (a(strE, this.a.i(null))) {
                this.a.p(strE);
            }
        }

        private void e(Co co) {
            String strG = co.g();
            if (a(strG, this.a.k())) {
                this.a.q(strG);
            }
        }

        private void f(Co co) {
            long jA = co.a(-1L);
            if (a(jA, this.a.c(-1L), -1L)) {
                this.a.g(jA);
            }
        }

        private void g(Co co) {
            long jB = co.b(-1L);
            if (a(jB, this.a.d(-1L), -1L)) {
                this.a.h(jB);
            }
        }

        private void h(Co co) {
            String strF = co.f(null);
            if (a(strF, this.a.k(null))) {
                this.a.s(strF);
            }
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            Co co = new Co(context);
            if (C1818sd.c(co.f())) {
                return;
            }
            if (this.a.k(null) == null || this.a.i(null) == null) {
                d(co);
                e(co);
                h(co);
                a(co);
                b(co);
                c(co);
                f(co);
                g(co);
                this.a.a();
                co.e().a();
            }
        }

        private boolean a(String str, String str2) {
            return !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2);
        }

        private void a(Co co) {
            String strB = co.b((String) null);
            if (a(strB, this.a.e((String) null))) {
                this.a.l(strB);
            }
        }
    }
}
