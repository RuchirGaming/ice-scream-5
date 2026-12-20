package com.yandex.metrica.impl.ob;

import android.location.Location;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1650ls extends C1569is {
    private int A;
    private int B;
    private boolean C;
    private int D;
    private Boolean E;
    private e F;
    private final d G;
    private String H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private String M;
    private List<String> N;
    private int O;
    private long P;
    private long Q;
    private boolean R;
    private long S;
    private List<String> T;
    private boolean w;
    private Location x;
    private boolean y;
    private boolean z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ls$a */
    public static final class a extends C1435ds.a<Ge.a, a> {
        public final String d;
        public final Location e;
        public final boolean f;
        public final boolean g;
        public final int h;
        public final int i;
        public final int j;
        public final boolean k;
        public final boolean l;
        public final boolean m;
        public final Map<String, String> n;
        public final int o;

        public a(Ge.a aVar) {
            this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.m, aVar.h, aVar.i, aVar.j, aVar.k, aVar.l, aVar.n, aVar.o);
        }

        a(String str, String str2, String str3, String str4, Boolean bool, Location location, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, Boolean bool4, Boolean bool5, Map<String, String> map, Integer num4) {
            super(str, str2, str3);
            this.d = str4;
            this.f = ((Boolean) C1549hy.a((boolean) bool, true)).booleanValue();
            this.e = location;
            this.g = ((Boolean) C1549hy.a((boolean) bool2, false)).booleanValue();
            this.m = ((Boolean) C1549hy.a((boolean) bool3, false)).booleanValue();
            this.h = Math.max(10, ((Integer) C1549hy.a((int) num, 10)).intValue());
            this.i = ((Integer) C1549hy.a((int) num2, 7)).intValue();
            this.j = ((Integer) C1549hy.a((int) num3, 90)).intValue();
            this.k = ((Boolean) C1549hy.a((boolean) bool4, false)).booleanValue();
            this.l = ((Boolean) C1549hy.a((boolean) bool5, true)).booleanValue();
            this.n = map;
            this.o = ((Integer) C1549hy.a((int) num4, 1000)).intValue();
        }

        boolean a(Location location, Location location2) {
            if (location == location2) {
                return true;
            }
            if (location == null || location2 == null || location.getTime() != location2.getTime()) {
                return false;
            }
            if ((C1818sd.a(17) && location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos()) || Double.compare(location2.getLatitude(), location.getLatitude()) != 0 || Double.compare(location2.getLongitude(), location.getLongitude()) != 0 || Double.compare(location2.getAltitude(), location.getAltitude()) != 0 || Float.compare(location2.getSpeed(), location.getSpeed()) != 0 || Float.compare(location2.getBearing(), location.getBearing()) != 0 || Float.compare(location2.getAccuracy(), location.getAccuracy()) != 0) {
                return false;
            }
            if (C1818sd.a(26) && (Float.compare(location2.getVerticalAccuracyMeters(), location.getVerticalAccuracyMeters()) != 0 || Float.compare(location2.getSpeedAccuracyMetersPerSecond(), location.getSpeedAccuracyMetersPerSecond()) != 0 || Float.compare(location2.getBearingAccuracyDegrees(), location.getBearingAccuracyDegrees()) != 0)) {
                return false;
            }
            if (location.getProvider() == null ? location2.getProvider() != null : !location.getProvider().equals(location2.getProvider())) {
                return false;
            }
            if (location.getExtras() != null) {
                return location.getExtras().equals(location2.getExtras());
            }
            return location2.getExtras() == null;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(Ge.a aVar) {
            return new a((String) C1549hy.b(aVar.a, this.a), (String) C1549hy.b(aVar.b, this.b), (String) C1549hy.b(aVar.c, this.c), (String) C1549hy.b(aVar.d, this.d), (Boolean) C1549hy.b(aVar.e, Boolean.valueOf(this.f)), (Location) C1549hy.b(aVar.f, this.e), (Boolean) C1549hy.b(aVar.g, Boolean.valueOf(this.g)), aVar.m, (Integer) C1549hy.b(aVar.h, Integer.valueOf(this.h)), (Integer) C1549hy.b(aVar.i, Integer.valueOf(this.i)), (Integer) C1549hy.b(aVar.j, Integer.valueOf(this.j)), (Boolean) C1549hy.b(aVar.k, Boolean.valueOf(this.k)), (Boolean) C1549hy.b(aVar.l, Boolean.valueOf(this.l)), (Map) C1549hy.b(aVar.n, this.n), (Integer) C1549hy.b(aVar.o, Integer.valueOf(this.o)));
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Ge.a aVar) {
            Map<String, String> map;
            String str;
            String str2 = aVar.a;
            if (str2 != null && !str2.equals(this.a)) {
                return false;
            }
            String str3 = aVar.b;
            if (str3 != null && !str3.equals(this.b)) {
                return false;
            }
            String str4 = aVar.c;
            if (str4 != null && !str4.equals(this.c)) {
                return false;
            }
            Boolean bool = aVar.e;
            if (bool != null && this.f != bool.booleanValue()) {
                return false;
            }
            Boolean bool2 = aVar.g;
            if (bool2 != null && this.g != bool2.booleanValue()) {
                return false;
            }
            Integer num = aVar.h;
            if (num != null && this.h != num.intValue()) {
                return false;
            }
            Integer num2 = aVar.i;
            if (num2 != null && this.i != num2.intValue()) {
                return false;
            }
            Integer num3 = aVar.j;
            if (num3 != null && this.j != num3.intValue()) {
                return false;
            }
            Boolean bool3 = aVar.k;
            if (bool3 != null && this.k != bool3.booleanValue()) {
                return false;
            }
            Boolean bool4 = aVar.l;
            if (bool4 != null && this.l != bool4.booleanValue()) {
                return false;
            }
            Boolean bool5 = aVar.m;
            if (bool5 != null && this.m != bool5.booleanValue()) {
                return false;
            }
            String str5 = aVar.d;
            if (str5 != null && ((str = this.d) == null || !str.equals(str5))) {
                return false;
            }
            Map<String, String> map2 = aVar.n;
            if (map2 != null && ((map = this.n) == null || !map.equals(map2))) {
                return false;
            }
            Integer num4 = aVar.o;
            if (num4 != null && this.o != num4.intValue()) {
                return false;
            }
            Location location = aVar.f;
            return location == null || a(this.e, location);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ls$b */
    public static abstract class b implements e {
        protected final C1608kd a;

        public b(C1608kd c1608kd) {
            this.a = c1608kd;
        }

        @Override // com.yandex.metrica.impl.ob.C1650ls.e
        public boolean a(Boolean bool) {
            return ((Boolean) C1549hy.a((boolean) bool, true)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ls$c */
    public static class c extends C1569is.a<C1650ls, a> {
        private final Qe d;
        private final e e;
        private final Ft f;

        public c(Qe qe, e eVar) {
            this(qe, eVar, new Ft());
        }

        void b(C1650ls c1650ls, C1411cu c1411cu, a aVar) {
            a(c1650ls, c1411cu, aVar);
            a(c1650ls, c1411cu);
            c1650ls.m(c1411cu.n);
            c1650ls.a(this.f.a(aVar.n, c1411cu, Ba.g().d()));
        }

        c(Qe qe, e eVar, Ft ft) {
            super(qe.j(), qe.a().b());
            this.d = qe;
            this.e = eVar;
            this.f = ft;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.yandex.metrica.impl.ob.C1435ds.b
        public C1650ls a() {
            return new C1650ls(this.d);
        }

        @Override // com.yandex.metrica.impl.ob.C1435ds.d
        public C1650ls a(C1435ds.c<a> cVar) {
            C1650ls c1650ls = (C1650ls) super.a((C1435ds.c) cVar);
            c1650ls.n(cVar.b.d);
            c1650ls.a(this.d.g());
            c1650ls.a(this.d.h().a());
            c1650ls.g(cVar.b.f);
            c1650ls.a(cVar.b.e);
            c1650ls.f(cVar.b.g);
            c1650ls.d(cVar.b.h);
            c1650ls.c(cVar.b.i);
            c1650ls.b(cVar.b.j);
            c1650ls.h(cVar.b.k);
            c1650ls.b(cVar.b.m);
            c1650ls.a(Boolean.valueOf(cVar.b.l), this.e);
            c1650ls.a(cVar.b.o);
            b(c1650ls, cVar.a, cVar.b);
            return c1650ls;
        }

        void a(C1650ls c1650ls, C1411cu c1411cu, a aVar) {
            c1650ls.b(c1411cu.S.contains(aVar.d) ? c1411cu.m : c1411cu.e);
        }

        void a(C1650ls c1650ls, C1411cu c1411cu) {
            c1650ls.d(c1411cu.q.a);
            c1650ls.c(c1411cu.q.b);
            c1650ls.i(c1411cu.q.c);
            Lt lt = c1411cu.C;
            if (lt != null) {
                c1650ls.b(lt.a);
                c1650ls.c(c1411cu.C.b);
            }
            c1650ls.e(c1411cu.q.d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ls$d */
    public interface d {
        boolean e();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ls$e */
    public interface e {
        boolean a(Boolean bool);
    }

    C1650ls(d dVar) {
        this.G = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        this.H = str;
    }

    public String F() {
        return this.H;
    }

    public int G() {
        return this.O;
    }

    public List<String> H() {
        return this.T;
    }

    public boolean I() {
        return this.R;
    }

    public String J() {
        return (String) C1549hy.a(this.M, "");
    }

    public boolean K() {
        return this.z;
    }

    public boolean L() {
        return this.F.a(this.E);
    }

    public int M() {
        return this.B;
    }

    public Location N() {
        return this.x;
    }

    public int O() {
        return this.D;
    }

    public long P() {
        return this.S;
    }

    public long Q() {
        return this.P;
    }

    public long R() {
        return this.Q;
    }

    public List<String> S() {
        return this.N;
    }

    public int T() {
        return this.A;
    }

    public boolean U() {
        return this.J;
    }

    public boolean V() {
        return this.I;
    }

    public boolean W() {
        return this.L;
    }

    public boolean X() {
        return this.y;
    }

    public boolean Y() {
        return this.w;
    }

    public boolean Z() {
        return this.K;
    }

    public boolean aa() {
        return C() && !C1818sd.b(S()) && I();
    }

    public void b(List<String> list) {
        this.N = list;
    }

    public boolean ba() {
        return this.G.e();
    }

    public void c(long j) {
        this.Q = j;
    }

    public void d(boolean z) {
        this.I = z;
    }

    public void e(boolean z) {
        this.L = z;
    }

    public void f(boolean z) {
        this.y = z;
    }

    public void g(boolean z) {
        this.w = z;
    }

    public void h(boolean z) {
        this.C = z;
    }

    public void i(boolean z) {
        this.K = z;
    }

    void m(String str) {
        this.M = str;
    }

    public void a(Location location) {
        this.x = location;
    }

    public void b(long j) {
        this.P = j;
    }

    public void c(boolean z) {
        this.J = z;
    }

    public void d(int i) {
        this.A = i;
    }

    public void a(int i) {
        this.O = i;
    }

    public void b(boolean z) {
        this.z = z;
    }

    public void c(int i) {
        this.D = i;
    }

    public void a(long j) {
        this.S = j;
    }

    public void b(int i) {
        this.B = i;
    }

    public void a(List<String> list) {
        this.T = list;
    }

    public void a(Boolean bool, e eVar) {
        this.E = bool;
        this.F = eVar;
    }

    public void a(boolean z) {
        this.R = z;
    }
}
