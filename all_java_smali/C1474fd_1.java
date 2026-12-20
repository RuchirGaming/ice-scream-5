package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1474fd extends Ob {
    private final Mj a;
    private final Context b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$a */
    static class a implements Ob.a {
        private final Tj<C1411cu> a;

        a(Tj<C1411cu> tj) {
            this.a = tj;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            C1411cu c1411cu = this.a.read();
            this.a.a(c1411cu.a().h(c1411cu.o).a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$b */
    static class b implements Ob.a {
        private final Po a;
        private final Tj<To> b;
        private final Tj<Mo> c;

        b(Context context, Tj<To> tj, Tj<Mo> tj2) {
            this(tj, tj2, new Po(context));
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            To toA;
            To to = this.b.read();
            ArrayList arrayList = new ArrayList();
            Qo qo = to.e;
            if (qo != Qo.UNDEFINED) {
                arrayList.add(new Mo.a(to.a, to.b, qo));
            }
            if (to.e == Qo.RETAIL && (toA = this.a.a()) != null) {
                arrayList.add(new Mo.a(toA.a, toA.b, toA.e));
            }
            this.c.a(new Mo(to, arrayList));
            this.b.a();
        }

        b(Tj<To> tj, Tj<Mo> tj2, Po po) {
            this.b = tj;
            this.c = tj2;
            this.a = po;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$e */
    static class e implements Ob.a {
        private Tj a;
        private Nj b;

        public e(Tj tj, Nj nj) {
            this.a = tj;
            this.b = nj;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            this.a.a(this.b.c());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$f */
    static class f implements Ob.a {
        private final Mj a;
        private final Do b;

        public f(Mj mj, Do r2) {
            this.a = mj;
            this.b = r2;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            Boolean boolF = this.b.f();
            this.b.h().a();
            if (boolF != null) {
                this.a.b(boolF.booleanValue()).a();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$g */
    static class g implements Ob.a {
        private final Tj<Collection<C1803ro>> a;
        private final Tj<C1619ko> b;

        g(Tj<Collection<C1803ro>> tj, Tj<C1619ko> tj2) {
            this.a = tj;
            this.b = tj2;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            this.b.a(new C1619ko(new ArrayList(this.a.read()), null, new ArrayList()));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$h */
    static class h implements Ob.a {
        private final Tj<C1411cu> a;

        h(Tj<C1411cu> tj) {
            this.a = tj;
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            Tj<C1411cu> tj = this.a;
            tj.a(tj.read().a().b(true).a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$i */
    static class i implements Ob.a {
        private Go a;
        private Nj b;

        i(Context context) {
            this.a = new Go(context);
            this.b = new Nj(C1616kl.a(context).j(), context.getPackageName());
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            String strB = this.a.b(null);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            this.b.g(strB).a();
            Go.a(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$j */
    static class j implements Ob.a {
        j() {
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            Do r0 = new Do(context, context.getPackageName());
            SharedPreferences sharedPreferencesA = Jo.a(context, "_boundentrypreferences");
            String string = sharedPreferencesA.getString(Do.u.b(), null);
            long j = sharedPreferencesA.getLong(Do.v.b(), -1L);
            if (string == null || j == -1) {
                return;
            }
            r0.a(new C1658m.a(string, j)).a();
            sharedPreferencesA.edit().remove(Do.u.b()).remove(Do.v.b()).apply();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$l */
    static class l implements Ob.a {
        private final Mj a;

        l(Mj mj) {
            this.a = mj;
        }

        private void b(Context context) {
            boolean z = new Nj(C1616kl.a(context).k(), context.getPackageName()).c().w > 0;
            boolean z2 = this.a.c(-1) > 0;
            if (z || z2) {
                this.a.d(false).a();
            }
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            b(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$m */
    static class m implements Ob.a {
        m() {
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            Nj nj = new Nj(C1616kl.a(context).k(), context.getPackageName());
            String strF = nj.f(null);
            if (strF != null) {
                nj.b(Collections.singletonList(strF));
            }
            String strE = nj.e(null);
            if (strE != null) {
                nj.a(Collections.singletonList(strE));
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$o */
    static class o implements Ob.a {
        private final Tj<C1411cu> a;
        private final Lu b;

        public o(Context context, Tj<C1411cu> tj) {
            this(tj, new Lu(context, new Pu(tj), new Iu()));
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            String str = this.b.a().a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C1411cu c1411cu = this.a.read();
            if (str.equals(c1411cu.a)) {
                return;
            }
            this.a.a(c1411cu.a().m(str).a());
        }

        public o(Tj<C1411cu> tj, Lu lu) {
            this.a = tj;
            this.b = lu;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$p */
    static class p implements Ob.a {
        p() {
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            Tj tjB = InterfaceC1509gl.a.a(C1411cu.class).b(context);
            C1411cu c1411cu = (C1411cu) tjB.read();
            tjB.a(c1411cu.a().a(c1411cu.w > 0).b(true).a());
        }
    }

    public C1474fd(Context context) {
        this(context, new Mj(C1616kl.a(context).g()));
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$n */
    static class n implements Ob.a {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$n$a */
        static class a implements FilenameFilter {
            final Iterable<FilenameFilter> a;

            a(Iterable<FilenameFilter> iterable) {
                this.a = iterable;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                Iterator<FilenameFilter> it = this.a.iterator();
                while (it.hasNext()) {
                    if (it.next().accept(file, str)) {
                        return true;
                    }
                }
                return false;
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$n$b */
        static class b implements FilenameFilter {
            private final FilenameFilter a;

            b(FilenameFilter filenameFilter) {
                this.a = filenameFilter;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                if (!str.startsWith("db_metrica_")) {
                    return false;
                }
                try {
                    return this.a.accept(file, n.a(str));
                } catch (Throwable unused) {
                    return false;
                }
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$n$c */
        static class c implements FilenameFilter {
            c() {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.endsWith("null");
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$n$d */
        static class d implements FilenameFilter {
            private final String a;

            d(String str) {
                this.a = str;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return !str.contains(this.a);
            }
        }

        n() {
        }

        private void d(Context context) {
            new Nj(C1616kl.a(context).k(), context.getPackageName()).d(new Io("LAST_STARTUP_CLIDS_SAVE_TIME").a()).a();
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            c(context);
            d(context);
        }

        File b(Context context) {
            return C1818sd.a(21) ? context.getNoBackupFilesDir() : new File(context.getFilesDir().getParentFile(), "databases");
        }

        void c(Context context) {
            File fileB = b(context);
            b bVar = new b(new d(context.getPackageName()));
            for (File file : fileB.listFiles(new a(Arrays.asList(bVar, new b(new c()))))) {
                try {
                    if (!file.delete()) {
                        C1490ft.a().reportEvent("Can not delete file", new JSONObject().put("fileName", file.getName()).toString());
                    }
                } catch (Throwable th) {
                    C1490ft.a().reportError("Can not delete file", th);
                }
            }
        }

        static String a(String str) {
            return str.endsWith("-journal") ? str.replace("-journal", "") : str;
        }
    }

    @Override // com.yandex.metrica.impl.ob.Ob
    protected int a(Eo eo) {
        int iE = eo.e();
        return iE == -1 ? this.a.a(-1) : iE;
    }

    @Override // com.yandex.metrica.impl.ob.Ob
    SparseArray<Ob.a> b() {
        return new C1447ed(this);
    }

    @Override // com.yandex.metrica.impl.ob.Ob
    protected void a(Eo eo, int i2) {
        this.a.d(i2).a();
        eo.g().a();
    }

    C1474fd(Context context, Mj mj) {
        this.b = context;
        this.a = mj;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$d */
    static class d implements Ob.a {
        private final Tj<Collection<C1803ro>> a;
        private final Tj<C1411cu> b;
        private final C1749pl c;

        public d(Tj<Collection<C1803ro>> tj, Tj<C1411cu> tj2, C1749pl c1749pl) {
            this.a = tj;
            this.b = tj2;
            this.c = c1749pl;
        }

        private void b(Context context) {
            context.getSharedPreferences("com.yandex.metrica.configuration", 0).edit().clear().apply();
        }

        private void c(Context context) {
            Qi qiE = C1616kl.a(context).e();
            List<C1803ro> listB = qiE.b();
            if (listB != null) {
                this.a.a(listB);
                qiE.a();
            }
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            c(context);
            C1411cu.a aVarA = this.b.read().a();
            a(context, aVarA);
            a(aVarA);
            this.b.a(aVarA.a());
            b(context);
        }

        private void a(C1411cu.a aVar) {
            aVar.b(true);
        }

        private void a(Context context, C1411cu.a aVar) {
            C1697nl c1697nlA = this.c.a(context);
            if (c1697nlA != null) {
                aVar.b(c1697nlA.a).d(c1697nlA.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$k */
    static class k implements Ob.a {
        private final Mj a;

        k(Mj mj) {
            this.a = mj;
        }

        private void b(Context context) {
            new C1749pl().a(context, new C1697nl((String) C1549hy.a(new Nj(C1616kl.a(context).k(), context.getPackageName()).c().b, ""), null), new C1726oo(new C1592jo()));
        }

        private void c(Context context, Mj mj) {
            Fo fo = new Fo(context, context.getPackageName());
            long jA = fo.a(0);
            if (jA != 0) {
                mj.q(jA);
            }
            fo.e();
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            a(context, this.a);
            c(context, this.a);
            b(context, this.a);
            this.a.a();
            C1959xo c1959xo = new C1959xo(context);
            c1959xo.a();
            c1959xo.b();
            b(context);
        }

        private void b(Context context, Mj mj) {
            Do r1 = new Do(context, new C1530hf(context.getPackageName(), null).toString());
            Boolean boolF = r1.f();
            r1.h();
            if (boolF != null) {
                mj.b(boolF.booleanValue());
            }
            String strB = r1.b((String) null);
            if (!TextUtils.isEmpty(strB)) {
                mj.e(strB);
            }
            r1.h().j().a();
        }

        private void a(Context context, Mj mj) {
            Ho ho = new Ho(context);
            if (ho.e()) {
                mj.e(true);
                ho.f();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$c */
    static class c implements Ob.a {
        private final Tj<C1411cu> a;
        private final Mj b;

        c(Mj mj, Tj<C1411cu> tj) {
            this.b = mj;
            this.a = tj;
        }

        private void b(String str) {
            if (this.b.d() == null) {
                this.b.a(new Xr(str, 0L, 0L));
            }
        }

        @Override // com.yandex.metrica.impl.ob.Ob.a
        public void a(Context context) {
            C1411cu c1411cu = this.a.read();
            if (TextUtils.isEmpty(c1411cu.u)) {
                return;
            }
            Rr rrA = Rr.a(c1411cu.v);
            if (Rr.GPL == rrA) {
                b(c1411cu.u);
                return;
            }
            if (Rr.BROADCAST == rrA) {
                a(c1411cu.u);
                return;
            }
            if (rrA == null) {
                int iB = this.b.b(0);
                if (iB == Wr.b.HAS_FROM_PLAY_SERVICES.ordinal()) {
                    b(c1411cu.u);
                    return;
                }
                if (iB == Wr.b.HAS_FROM_RECEIVER_ONLY.ordinal()) {
                    a(c1411cu.u);
                } else if (iB == Wr.b.EMPTY.ordinal()) {
                    a(c1411cu.u);
                    this.b.e(Wr.b.RECEIVER.ordinal());
                }
            }
        }

        private void a(String str) {
            if (TextUtils.isEmpty(this.b.e())) {
                this.b.e(str);
            }
        }
    }
}
