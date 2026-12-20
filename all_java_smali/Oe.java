package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Oe {
    private final Qe a;
    private final C2011zo b;
    private List<h> c;

    public static class a {
        private final Qe a;

        public a(Qe qe) {
            this.a = qe;
        }

        Oe a(C2011zo c2011zo) {
            return new Oe(this.a, c2011zo);
        }
    }

    static class b extends h {
        private final Do b;
        private final Jj c;
        private final Mj d;

        b(Qe qe) {
            super(qe);
            this.b = new Do(qe.j(), qe.a().toString());
            this.c = qe.i();
            this.d = qe.w();
        }

        private void g() {
            C1658m.a aVarE = this.b.e();
            if (aVarE != null) {
                this.c.a(aVarE);
            }
            String strC = this.b.c((String) null);
            if (!TextUtils.isEmpty(strC) && TextUtils.isEmpty(this.c.o())) {
                this.c.h(strC);
            }
            long jI = this.b.i(Long.MIN_VALUE);
            if (jI != Long.MIN_VALUE && this.c.a(Long.MIN_VALUE) == Long.MIN_VALUE) {
                this.c.b(jI);
            }
            this.c.a();
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected void c() {
            e();
            f();
            g();
            this.b.i();
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected boolean d() {
            return this.b.g();
        }

        void e() {
            C1926wh c1926wh = new C1926wh(this.c, "background");
            if (c1926wh.g()) {
                return;
            }
            long jC = this.b.c(-1L);
            if (jC != -1) {
                c1926wh.e(jC);
            }
            long jA = this.b.a(Long.MIN_VALUE);
            if (jA != Long.MIN_VALUE) {
                c1926wh.d(jA);
            }
            long jB = this.b.b(0L);
            if (jB != 0) {
                c1926wh.b(jB);
            }
            long jD = this.b.d(0L);
            if (jD != 0) {
                c1926wh.c(jD);
            }
            c1926wh.a();
        }

        void f() {
            C1926wh c1926wh = new C1926wh(this.c, DownloadService.KEY_FOREGROUND);
            if (c1926wh.g()) {
                return;
            }
            long jG = this.b.g(-1L);
            if (-1 != jG) {
                c1926wh.e(jG);
            }
            boolean zBooleanValue = this.b.a(true).booleanValue();
            if (zBooleanValue) {
                c1926wh.a(zBooleanValue);
            }
            long jE = this.b.e(Long.MIN_VALUE);
            if (jE != Long.MIN_VALUE) {
                c1926wh.d(jE);
            }
            long jF = this.b.f(0L);
            if (jF != 0) {
                c1926wh.b(jF);
            }
            long jH = this.b.h(0L);
            if (jH != 0) {
                c1926wh.c(jH);
            }
            c1926wh.a();
        }
    }

    static class c extends i {
        c(Qe qe, C2011zo c2011zo) {
            super(qe, c2011zo);
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected void c() {
            e().d();
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected boolean d() {
            return b() instanceof C1476ff;
        }
    }

    static class d extends h {
        private final Ao b;
        private final Hj c;

        d(Qe qe, Ao ao) {
            super(qe);
            this.b = ao;
            this.c = qe.r();
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected void c() {
            if ("DONE".equals(this.b.e(null))) {
                this.c.e();
            }
            String strD = this.b.d(null);
            if (!TextUtils.isEmpty(strD)) {
                this.c.g(strD);
            }
            if ("DONE".equals(this.b.f(null))) {
                this.c.f();
            }
            this.b.h();
            this.b.g();
            this.b.i();
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected boolean d() {
            return "DONE".equals(this.b.e(null)) || "DONE".equals(this.b.f(null));
        }
    }

    static class e extends i {
        e(Qe qe, C2011zo c2011zo) {
            super(qe, c2011zo);
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected void c() {
            C2011zo c2011zoE = e();
            if (b() instanceof C1476ff) {
                c2011zoE.e();
            } else {
                c2011zoE.f();
            }
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected boolean d() {
            return b().r().f(null) == null;
        }
    }

    static class f extends h {
        private final Mj b;

        f(Qe qe) {
            this(qe, qe.w());
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected void c() {
            if (this.b.a(new Io("REFERRER_HANDLED").a(), false)) {
                b().i().r();
            }
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected boolean d() {
            return true;
        }

        f(Qe qe, Mj mj) {
            super(qe);
            this.b = mj;
        }
    }

    static class g extends h {

        @Deprecated
        static final Io b = new Io("SESSION_SLEEP_START");

        @Deprecated
        static final Io c = new Io("SESSION_ID");

        @Deprecated
        static final Io d = new Io("SESSION_COUNTER_ID");

        @Deprecated
        static final Io e = new Io("SESSION_INIT_TIME");

        @Deprecated
        static final Io f = new Io("SESSION_IS_ALIVE_REPORT_NEEDED");

        @Deprecated
        static final Io g = new Io("BG_SESSION_ID");

        @Deprecated
        static final Io h = new Io("BG_SESSION_SLEEP_START");

        @Deprecated
        static final Io i = new Io("BG_SESSION_COUNTER_ID");

        @Deprecated
        static final Io j = new Io("BG_SESSION_INIT_TIME");

        @Deprecated
        static final Io k = new Io("BG_SESSION_IS_ALIVE_REPORT_NEEDED");
        private final Jj l;

        g(Qe qe) {
            super(qe);
            this.l = qe.i();
        }

        private void g() {
            this.l.d(b.a());
            this.l.d(c.a());
            this.l.d(d.a());
            this.l.d(e.a());
            this.l.d(f.a());
            this.l.d(g.a());
            this.l.d(h.a());
            this.l.d(i.a());
            this.l.d(j.a());
            this.l.d(k.a());
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected void c() {
            e();
            f();
            g();
        }

        @Override // com.yandex.metrica.impl.ob.Oe.h
        protected boolean d() {
            return true;
        }

        void e() {
            long jA = this.l.a(h.a(), -2147483648L);
            if (jA != -2147483648L) {
                C1926wh c1926wh = new C1926wh(this.l, "background");
                if (c1926wh.g()) {
                    return;
                }
                if (jA != 0) {
                    c1926wh.c(jA);
                }
                long jA2 = this.l.a(g.a(), -1L);
                if (jA2 != -1) {
                    c1926wh.e(jA2);
                }
                boolean zA = this.l.a(k.a(), true);
                if (zA) {
                    c1926wh.a(zA);
                }
                long jA3 = this.l.a(j.a(), Long.MIN_VALUE);
                if (jA3 != Long.MIN_VALUE) {
                    c1926wh.d(jA3);
                }
                long jA4 = this.l.a(i.a(), 0L);
                if (jA4 != 0) {
                    c1926wh.b(jA4);
                }
                c1926wh.a();
            }
        }

        void f() {
            long jA = this.l.a(b.a(), -2147483648L);
            if (jA != -2147483648L) {
                C1926wh c1926wh = new C1926wh(this.l, DownloadService.KEY_FOREGROUND);
                if (c1926wh.g()) {
                    return;
                }
                if (jA != 0) {
                    c1926wh.c(jA);
                }
                long jA2 = this.l.a(c.a(), -1L);
                if (-1 != jA2) {
                    c1926wh.e(jA2);
                }
                boolean zA = this.l.a(f.a(), true);
                if (zA) {
                    c1926wh.a(zA);
                }
                long jA3 = this.l.a(e.a(), Long.MIN_VALUE);
                if (jA3 != Long.MIN_VALUE) {
                    c1926wh.d(jA3);
                }
                long jA4 = this.l.a(d.a(), 0L);
                if (jA4 != 0) {
                    c1926wh.b(jA4);
                }
                c1926wh.a();
            }
        }
    }

    static abstract class h {
        private final Qe a;

        h(Qe qe) {
            this.a = qe;
        }

        void a() {
            if (d()) {
                c();
            }
        }

        Qe b() {
            return this.a;
        }

        protected abstract void c();

        protected abstract boolean d();
    }

    private static abstract class i extends h {
        private C2011zo b;

        i(Qe qe, C2011zo c2011zo) {
            super(qe);
            this.b = c2011zo;
        }

        public C2011zo e() {
            return this.b;
        }
    }

    private void b() {
        LinkedList linkedList = new LinkedList();
        this.c = linkedList;
        linkedList.add(new c(this.a, this.b));
        this.c.add(new e(this.a, this.b));
        List<h> list = this.c;
        Qe qe = this.a;
        list.add(new d(qe, qe.q()));
        this.c.add(new b(this.a));
        this.c.add(new g(this.a));
        this.c.add(new f(this.a));
    }

    void a() {
        if (a(this.a.a().a())) {
            return;
        }
        Iterator<h> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    private Oe(Qe qe, C2011zo c2011zo) {
        this.a = qe;
        this.b = c2011zo;
        b();
    }

    private boolean a(String str) {
        return C2011zo.a.values().contains(str);
    }
}
