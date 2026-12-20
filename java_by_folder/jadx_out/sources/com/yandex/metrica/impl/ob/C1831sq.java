package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1831sq {
    private static final Map<Mt.a, C1843tc.a> a = Collections.unmodifiableMap(new C1728oq());
    private final Context b;
    private final Tj<a> c;
    private final Gy d;
    private final Is e;
    private final C1608kd f;
    private final Hx g;
    private a h;
    private boolean i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sq$a */
    public static class a {
        private final List<C0198a> a;
        private final LinkedHashMap<String, Object> b = new LinkedHashMap<>();

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sq$a$a, reason: collision with other inner class name */
        public static class C0198a {
            public final String a;
            public final String b;
            public final String c;
            public final C1736oy<String, String> d;
            public final long e;
            public final List<C1843tc.a> f;

            public C0198a(String str, String str2, String str3, C1736oy<String, String> c1736oy, long j, List<C1843tc.a> list) {
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.e = j;
                this.f = list;
                this.d = c1736oy;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0198a.class != obj.getClass()) {
                    return false;
                }
                return this.a.equals(((C0198a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sq$a$b */
        public static class b {
            private final C0198a a;
            private EnumC0199a b;
            private C1843tc.a c;
            private Integer d;
            byte[] e;
            byte[] f;
            private Map<String, List<String>> g;
            private Throwable h;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sq$a$b$a, reason: collision with other inner class name */
            public enum EnumC0199a {
                OFFLINE,
                INCOMPATIBLE_NETWORK_TYPE,
                COMPLETE,
                ERROR
            }

            public b(C0198a c0198a) {
                this.a = c0198a;
            }

            public void b(byte[] bArr) {
                this.e = bArr;
            }

            public Throwable c() {
                return this.h;
            }

            public C0198a d() {
                return this.a;
            }

            public byte[] e() {
                return this.e;
            }

            public Integer f() {
                return this.d;
            }

            public Map<String, List<String>> g() {
                return this.g;
            }

            public EnumC0199a h() {
                return this.b;
            }

            public void a(EnumC0199a enumC0199a) {
                this.b = enumC0199a;
            }

            public byte[] b() {
                return this.f;
            }

            public C1843tc.a a() {
                return this.c;
            }

            public void a(C1843tc.a aVar) {
                this.c = aVar;
            }

            public void a(Integer num) {
                this.d = num;
            }

            public void a(Map<String, List<String>> map) {
                this.g = map;
            }

            public void a(Throwable th) {
                this.h = th;
            }

            public void a(byte[] bArr) {
                this.f = bArr;
            }
        }

        public a(List<C0198a> list, List<String> list2) {
            this.a = list;
            if (C1818sd.b(list2)) {
                return;
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                this.b.put(it.next(), new Object());
            }
        }

        public boolean a(C0198a c0198a) {
            if (this.b.get(c0198a.a) != null || this.a.contains(c0198a)) {
                return false;
            }
            this.a.add(c0198a);
            return true;
        }

        public List<C0198a> b() {
            return this.a;
        }

        public void b(C0198a c0198a) {
            this.b.put(c0198a.a, new Object());
            this.a.remove(c0198a);
        }

        public Set<String> a() {
            HashSet hashSet = new HashSet();
            Iterator<String> it = this.b.keySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                hashSet.add(it.next());
                i++;
                if (i > 1000) {
                    break;
                }
            }
            return hashSet;
        }
    }

    public C1831sq(Context context, Tj<a> tj, C1608kd c1608kd, Is is, Gy gy) {
        this(context, tj, c1608kd, is, gy, new Ex());
    }

    public C1831sq(Context context, Tj<a> tj, C1608kd c1608kd, Is is, Gy gy, Hx hx) {
        this.i = false;
        this.b = context;
        this.c = tj;
        this.f = c1608kd;
        this.e = is;
        this.h = tj.read();
        this.d = gy;
        this.g = hx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.i) {
            return;
        }
        this.h = this.c.read();
        c();
        this.i = true;
    }

    private void c() {
        Iterator<a.C0198a> it = this.h.b().iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    private void d() {
        this.c.a(this.h);
    }

    public synchronized void a() {
        this.d.execute(new RunnableC1754pq(this));
    }

    public synchronized void a(C1411cu c1411cu) {
        this.d.execute(new RunnableC1780qq(this, c1411cu.z, c1411cu));
    }

    private void b(a.C0198a c0198a) {
        this.d.a(new RunnableC1805rq(this, c0198a), Math.max(C1631l.a, Math.max(c0198a.e - System.currentTimeMillis(), 0L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Mt> list, long j) {
        Long l;
        if (C1818sd.b(list)) {
            return;
        }
        for (Mt mt : list) {
            if (mt.a != null && mt.b != null && mt.c != null && (l = mt.e) != null && l.longValue() >= 0 && !C1818sd.b(mt.f)) {
                a(new a.C0198a(mt.a, mt.b, mt.c, a(mt.d), TimeUnit.SECONDS.toMillis(mt.e.longValue() + j), b(mt.f)));
            }
        }
    }

    private List<C1843tc.a> b(List<Mt.a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Mt.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.get(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C1736oy<String, String> a(List<Pair<String, String>> list) {
        C1736oy<String, String> c1736oy = new C1736oy<>();
        for (Pair<String, String> pair : list) {
            c1736oy.a(pair.first, pair.second);
        }
        return c1736oy;
    }

    private boolean a(a.C0198a c0198a) {
        boolean zA = this.h.a(c0198a);
        if (zA) {
            b(c0198a);
            this.e.a(c0198a);
        }
        d();
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(a.b bVar) {
        this.h.b(bVar.a);
        d();
        this.e.a(bVar);
    }
}
