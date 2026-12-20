package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1704ns extends C1569is {
    private Map<String, String> A;
    private C1462es B;
    private List<String> C;
    private boolean D;
    private boolean E;
    private String F;
    private long G;
    private final Wr H;
    private List<String> w;
    private List<String> x;
    private String y;
    private String z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ns$a */
    public static class a extends C1435ds.a<a, a> implements InterfaceC1409cs<a, a> {
        public final String d;
        public final String e;
        public final Map<String, String> f;
        public final boolean g;
        public final List<String> h;

        public a(Ce ce) {
            this(ce.b().e(), ce.b().c(), ce.b().b(), ce.a().d(), ce.a().e(), ce.a().a(), ce.a().j(), ce.a().b());
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(a aVar) {
            return false;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(a aVar) {
            return new a((String) C1549hy.b(this.a, aVar.a), (String) C1549hy.b(this.b, aVar.b), (String) C1549hy.b(this.c, aVar.c), (String) C1549hy.b(this.d, aVar.d), (String) C1549hy.b(this.e, aVar.e), (Map) C1549hy.b(this.f, aVar.f), a2(aVar), b2(aVar));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        boolean a2(a aVar) {
            boolean z = aVar.g;
            return z ? z : this.g;
        }

        /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
        List<String> b2(a aVar) {
            return aVar.g ? aVar.h : this.h;
        }

        public a(String str, String str2, String str3, String str4, String str5, Map<String, String> map, boolean z, List<String> list) {
            super(str, str2, str3);
            this.d = str4;
            this.e = str5;
            this.f = map;
            this.g = z;
            this.h = list;
        }

        public a() {
            this(null, null, null, null, null, null, false, null);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ns$b */
    public static class b extends C1569is.a<C1704ns, a> {
        private final D d;

        public b(Context context, String str) {
            this(context, str, new C1657lz(), Ba.g().d());
        }

        protected b(Context context, String str, C1657lz c1657lz, D d) {
            super(context, str, c1657lz);
            this.d = d;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.yandex.metrica.impl.ob.C1435ds.b
        public C1704ns a() {
            return new C1704ns();
        }

        @Override // com.yandex.metrica.impl.ob.C1435ds.d
        public C1704ns a(C1435ds.c<a> cVar) {
            C1704ns c1704ns = (C1704ns) super.a((C1435ds.c) cVar);
            a(c1704ns, cVar.a);
            a aVar = cVar.b;
            if (aVar.d != null) {
                c1704ns.n(aVar.d);
                c1704ns.o(cVar.b.e);
            }
            Map<String, String> map = cVar.b.f;
            c1704ns.a(map);
            c1704ns.a(this.d.a(map));
            c1704ns.a(cVar.b.g);
            c1704ns.a(cVar.b.h);
            c1704ns.b(cVar.a.x);
            c1704ns.m(cVar.a.A);
            c1704ns.b(cVar.a.J);
            return c1704ns;
        }

        void a(C1704ns c1704ns, C1411cu c1411cu) {
            c1704ns.c(c1411cu.j);
            c1704ns.b(c1411cu.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        this.y = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        this.z = str;
    }

    public C1462es F() {
        return this.B;
    }

    public Map<String, String> G() {
        return this.A;
    }

    public String H() {
        return this.F;
    }

    public String I() {
        return this.y;
    }

    public long J() {
        return this.G;
    }

    public String K() {
        return this.z;
    }

    public List<String> L() {
        return this.C;
    }

    public Wr M() {
        return this.H;
    }

    public List<String> N() {
        ArrayList arrayList = new ArrayList();
        if (!C1818sd.b(this.w)) {
            arrayList.addAll(this.w);
        }
        if (!C1818sd.b(this.x)) {
            arrayList.addAll(this.x);
        }
        arrayList.add("https://startup.mobile.yandex.net/");
        return arrayList;
    }

    public List<String> O() {
        return this.x;
    }

    public boolean P() {
        return this.D;
    }

    public boolean Q() {
        return this.E;
    }

    void c(List<String> list) {
        this.w = list;
    }

    public void m(String str) {
        this.F = str;
    }

    @Override // com.yandex.metrica.impl.ob.C1569is
    public String toString() {
        return "StartupRequestConfig{mStartupHostsFromStartup=" + this.w + ", mStartupHostsFromClient=" + this.x + ", mDistributionReferrer='" + this.y + "', mInstallReferrerSource='" + this.z + "', mClidsFromClient=" + this.A + ", mNewCustomHosts=" + this.C + ", mHasNewCustomHosts=" + this.D + ", mSuccessfulStartup=" + this.E + ", mCountryInit='" + this.F + "', mFirstStartupTime=" + this.G + ", mReferrerHolder=" + this.H + "} " + super.toString();
    }

    private C1704ns() {
        this(Ba.g().l());
    }

    public long a(long j) {
        b(j);
        return J();
    }

    void b(boolean z) {
        this.E = z;
    }

    C1704ns(Wr wr) {
        this.B = new C1462es(null, C1462es.a.API);
        this.G = 0L;
        this.H = wr;
    }

    void b(long j) {
        if (this.G == 0) {
            this.G = j;
        }
    }

    void a(Map<String, String> map) {
        this.A = map;
    }

    void a(C1462es c1462es) {
        this.B = c1462es;
    }

    void b(List<String> list) {
        this.x = list;
    }

    public void a(List<String> list) {
        this.C = list;
    }

    public void a(boolean z) {
        this.D = z;
    }
}
