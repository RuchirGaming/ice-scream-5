package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1435ds {
    private String a;
    private S b;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private C1724om q;
    private String s;
    private C1411cu t;
    private final String c = "3.18.0";
    private final String d = "41346251";
    private final String e = D();
    private final String f = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
    private final String g = "2";
    private String h = _c.b();
    private final String i = "45443fdad90c16494b135e3330b0175ad405de73";
    private String r = com.yandex.metrica.g.PHONE.name().toLowerCase(Locale.US);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ds$a */
    public static abstract class a<I, O> implements InterfaceC1409cs<I, O> {
        public final String a;
        public final String b;
        public final String c;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ds$c */
    public static class c<A> {
        public final C1411cu a;
        public final A b;

        public c(C1411cu c1411cu, A a) {
            this.a = c1411cu;
            this.b = a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ds$d */
    public interface d<T extends C1435ds, D> {
        T a(D d);
    }

    private static String D() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty("public")) {
            sb.append("public");
        }
        if (!TextUtils.isEmpty("binary")) {
            sb.append("_binary");
        }
        if (!TextUtils.isEmpty("")) {
            sb.append("_");
        }
        return sb.toString();
    }

    protected C1411cu A() {
        return this.t;
    }

    public synchronized String B() {
        return (String) C1549hy.a(this.l, "");
    }

    public synchronized boolean C() {
        return !C1662md.a(B(), h(), this.o);
    }

    protected void a(S s) {
        this.b = s;
    }

    public String b() {
        return "3.18.0";
    }

    protected void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.j = str;
    }

    public String c() {
        return (String) C1549hy.a(this.k, "");
    }

    protected synchronized void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.m = str;
        }
    }

    public String e() {
        return TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
    }

    protected synchronized void e(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.n = str;
        }
    }

    public String f() {
        return (String) C1549hy.a(this.j, "");
    }

    public String g() {
        return "45443fdad90c16494b135e3330b0175ad405de73";
    }

    final void g(String str) {
        this.s = str;
    }

    protected void h(String str) {
        this.a = str;
    }

    public synchronized String i() {
        return (String) C1549hy.a(this.n, "");
    }

    protected synchronized void j(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.l = str;
        }
    }

    public String k() {
        return (String) C1549hy.a(this.r, com.yandex.metrica.g.PHONE.name().toLowerCase(Locale.US));
    }

    public String l() {
        return "41346251";
    }

    public String m() {
        return this.e;
    }

    public String n() {
        return (String) C1549hy.a(this.s, "");
    }

    public String o() {
        return (String) C1549hy.a(this.b.e, "");
    }

    public String p() {
        return this.b.f;
    }

    public int q() {
        return this.b.h;
    }

    public String r() {
        return this.b.g;
    }

    public String s() {
        return this.a;
    }

    public String t() {
        return this.p;
    }

    public String u() {
        return "2";
    }

    public Nt v() {
        return this.t.G;
    }

    public float w() {
        return this.b.i.d;
    }

    public int x() {
        return this.b.i.c;
    }

    public int y() {
        return this.b.i.b;
    }

    public int z() {
        return this.b.i.a;
    }

    protected void a(C1411cu c1411cu) {
        this.t = c1411cu;
    }

    protected synchronized void c(String str) {
        this.o = str;
    }

    void f(String str) {
        this.r = str;
    }

    public synchronized String h() {
        return (String) C1549hy.a(this.m, "");
    }

    public void i(String str) {
        this.p = str;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ds$b */
    protected static abstract class b<T extends C1435ds, A extends a> implements d<T, c<A>> {
        final Context a;
        final String b;

        protected b(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        private void b(T t, String str, String str2, Context context) {
            if (TextUtils.isEmpty(str2)) {
                str2 = C1818sd.a(context, str);
            }
            t.b(str2);
        }

        private synchronized void c(T t, c<A> cVar) {
            t.j(b(cVar));
            a(t, cVar);
            b(t, cVar);
        }

        protected abstract T a();

        public T a(c<A> cVar) {
            T t = (T) a();
            S sA = S.a(this.a);
            t.a(sA);
            t.a(cVar.a);
            t.f(a(this.a, cVar.b.a));
            t.i((String) C1549hy.a(sA.a(cVar.a), ""));
            c(t, cVar);
            b(t, this.b, cVar.b.b, this.a);
            a(t, this.b, cVar.b.c, this.a);
            t.h(this.b);
            t.a(Ba.g().q().a(this.a));
            t.g(Za.a(this.a).a());
            return t;
        }

        void b(T t, c<A> cVar) {
            t.e(cVar.a.c);
        }

        private String b(c<A> cVar) {
            return cVar.a.a;
        }

        private void a(T t, String str, String str2, Context context) {
            if (TextUtils.isEmpty(str2)) {
                str2 = C1818sd.b(context, str);
            }
            t.a(str2);
        }

        void a(T t, c<A> cVar) {
            t.d(cVar.a.b);
            t.c(cVar.a.d);
        }

        String a(Context context, String str) {
            return str == null ? S.a(context).j : str;
        }
    }

    protected void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.k = str;
    }

    public String d() {
        return this.h;
    }

    public String j() {
        return this.b.k;
    }

    public C1724om a() {
        return this.q;
    }

    protected void a(C1724om c1724om) {
        this.q = c1724om;
    }
}
