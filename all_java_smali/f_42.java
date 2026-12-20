package com.bytedance.sdk.openadsdk.preload.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: Gson.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class f {
    private static final com.bytedance.sdk.openadsdk.preload.a.c.a<?> r = com.bytedance.sdk.openadsdk.preload.a.c.a.b(Object.class);
    final List<w> a;
    final com.bytedance.sdk.openadsdk.preload.a.b.d b;
    final e c;
    final Map<Type, h<?>> d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;
    final boolean i;
    final boolean j;
    final boolean k;
    final String l;
    final int m;
    final int n;
    final u o;
    final List<w> p;
    final List<w> q;
    private final ThreadLocal<Map<com.bytedance.sdk.openadsdk.preload.a.c.a<?>, a<?>>> s;
    private final Map<com.bytedance.sdk.openadsdk.preload.a.c.a<?>, v<?>> t;
    private final com.bytedance.sdk.openadsdk.preload.a.b.c u;
    private final com.bytedance.sdk.openadsdk.preload.a.b.a.d v;

    public f() {
        this(com.bytedance.sdk.openadsdk.preload.a.b.d.a, d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, u.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    f(com.bytedance.sdk.openadsdk.preload.a.b.d dVar, e eVar, Map<Type, h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, u uVar, String str, int i, int i2, List<w> list, List<w> list2, List<w> list3) {
        this.s = new ThreadLocal<>();
        this.t = new ConcurrentHashMap();
        this.b = dVar;
        this.c = eVar;
        this.d = map;
        this.u = new com.bytedance.sdk.openadsdk.preload.a.b.c(map);
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = z7;
        this.o = uVar;
        this.l = str;
        this.m = i;
        this.n = i2;
        this.p = list;
        this.q = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.Y);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.h.a);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.D);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.m);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.g);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.i);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.k);
        v<Number> vVarA = a(uVar);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(Long.TYPE, Long.class, vVarA));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(Double.TYPE, Double.class, a(z7)));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(Float.TYPE, Float.class, b(z7)));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.x);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.o);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.q);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(AtomicLong.class, a(vVarA)));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(AtomicLongArray.class, b(vVarA)));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.s);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.z);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.F);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.H);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(BigDecimal.class, com.bytedance.sdk.openadsdk.preload.a.b.a.n.B));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.a(BigInteger.class, com.bytedance.sdk.openadsdk.preload.a.b.a.n.C));
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.J);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.L);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.P);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.R);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.W);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.N);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.d);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.c.a);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.U);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.k.a);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.j.a);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.S);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.a.a);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.b);
        arrayList.add(new com.bytedance.sdk.openadsdk.preload.a.b.a.b(this.u));
        arrayList.add(new com.bytedance.sdk.openadsdk.preload.a.b.a.g(this.u, z2));
        com.bytedance.sdk.openadsdk.preload.a.b.a.d dVar2 = new com.bytedance.sdk.openadsdk.preload.a.b.a.d(this.u);
        this.v = dVar2;
        arrayList.add(dVar2);
        arrayList.add(com.bytedance.sdk.openadsdk.preload.a.b.a.n.Z);
        arrayList.add(new com.bytedance.sdk.openadsdk.preload.a.b.a.i(this.u, eVar, dVar, this.v));
        this.a = Collections.unmodifiableList(arrayList);
    }

    private v<Number> a(boolean z) {
        if (z) {
            return com.bytedance.sdk.openadsdk.preload.a.b.a.n.v;
        }
        return new v<Number>() { // from class: com.bytedance.sdk.openadsdk.preload.a.f.1
            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bytedance.sdk.openadsdk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }

            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                } else {
                    f.a(number.doubleValue());
                    cVar.a(number);
                }
            }
        };
    }

    private v<Number> b(boolean z) {
        if (z) {
            return com.bytedance.sdk.openadsdk.preload.a.b.a.n.u;
        }
        return new v<Number>() { // from class: com.bytedance.sdk.openadsdk.preload.a.f.2
            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bytedance.sdk.openadsdk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }

            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                } else {
                    f.a(number.floatValue());
                    cVar.a(number);
                }
            }
        };
    }

    static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private static v<Number> a(u uVar) {
        if (uVar == u.DEFAULT) {
            return com.bytedance.sdk.openadsdk.preload.a.b.a.n.t;
        }
        return new v<Number>() { // from class: com.bytedance.sdk.openadsdk.preload.a.f.3
            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Number b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == com.bytedance.sdk.openadsdk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Long.valueOf(aVar.l());
            }

            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.f();
                } else {
                    cVar.b(number.toString());
                }
            }
        };
    }

    private static v<AtomicLong> a(final v<Number> vVar) {
        return new v<AtomicLong>() { // from class: com.bytedance.sdk.openadsdk.preload.a.f.4
            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, AtomicLong atomicLong) throws IOException {
                vVar.a(cVar, Long.valueOf(atomicLong.get()));
            }

            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AtomicLong b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
                return new AtomicLong(((Number) vVar.b(aVar)).longValue());
            }
        }.a();
    }

    private static v<AtomicLongArray> b(final v<Number> vVar) {
        return new v<AtomicLongArray>() { // from class: com.bytedance.sdk.openadsdk.preload.a.f.5
            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, AtomicLongArray atomicLongArray) throws IOException {
                cVar.b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    vVar.a(cVar, Long.valueOf(atomicLongArray.get(i)));
                }
                cVar.c();
            }

            @Override // com.bytedance.sdk.openadsdk.preload.a.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AtomicLongArray b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    arrayList.add(Long.valueOf(((Number) vVar.b(aVar)).longValue()));
                }
                aVar.b();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.a();
    }

    public <T> v<T> a(com.bytedance.sdk.openadsdk.preload.a.c.a<T> aVar) {
        v<T> vVar = (v) this.t.get(aVar == null ? r : aVar);
        if (vVar != null) {
            return vVar;
        }
        Map<com.bytedance.sdk.openadsdk.preload.a.c.a<?>, a<?>> map = this.s.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.s.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            Iterator<w> it = this.a.iterator();
            while (it.hasNext()) {
                v<T> vVarA = it.next().a(this, aVar);
                if (vVarA != null) {
                    aVar3.a((v<?>) vVarA);
                    this.t.put(aVar, vVarA);
                    map.remove(aVar);
                    if (z) {
                        this.s.remove();
                    }
                    return vVarA;
                }
            }
            throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle " + aVar);
        } catch (Throwable th) {
            map.remove(aVar);
            if (z) {
                this.s.remove();
            }
            throw th;
        }
    }

    public <T> v<T> a(w wVar, com.bytedance.sdk.openadsdk.preload.a.c.a<T> aVar) {
        if (!this.a.contains(wVar)) {
            wVar = this.v;
        }
        boolean z = false;
        for (w wVar2 : this.a) {
            if (z) {
                v<T> vVarA = wVar2.a(this, aVar);
                if (vVarA != null) {
                    return vVarA;
                }
            } else if (wVar2 == wVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public <T> v<T> a(Class<T> cls) {
        return a((com.bytedance.sdk.openadsdk.preload.a.c.a) com.bytedance.sdk.openadsdk.preload.a.c.a.b(cls));
    }

    public String a(Object obj) {
        if (obj == null) {
            return a((l) n.a);
        }
        return a(obj, obj.getClass());
    }

    public String a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void a(Object obj, Type type, Appendable appendable) throws m {
        try {
            a(obj, type, a(com.bytedance.sdk.openadsdk.preload.a.b.l.a(appendable)));
        } catch (IOException e) {
            throw new m(e);
        }
    }

    public void a(Object obj, Type type, com.bytedance.sdk.openadsdk.preload.a.d.c cVar) throws m {
        v vVarA = a((com.bytedance.sdk.openadsdk.preload.a.c.a) com.bytedance.sdk.openadsdk.preload.a.c.a.a(type));
        boolean zG = cVar.g();
        cVar.b(true);
        boolean zH = cVar.h();
        cVar.c(this.h);
        boolean zI = cVar.i();
        cVar.d(this.e);
        try {
            try {
                vVarA.a(cVar, obj);
                cVar.b(zG);
                cVar.c(zH);
                cVar.d(zI);
            } catch (IOException e) {
                throw new m(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.b(zG);
            cVar.c(zH);
            cVar.d(zI);
            throw th;
        }
    }

    public String a(l lVar) {
        StringWriter stringWriter = new StringWriter();
        a(lVar, stringWriter);
        return stringWriter.toString();
    }

    public void a(l lVar, Appendable appendable) throws m {
        try {
            a(lVar, a(com.bytedance.sdk.openadsdk.preload.a.b.l.a(appendable)));
        } catch (IOException e) {
            throw new m(e);
        }
    }

    public com.bytedance.sdk.openadsdk.preload.a.d.c a(Writer writer) throws IOException {
        if (this.g) {
            writer.write(")]}'\n");
        }
        com.bytedance.sdk.openadsdk.preload.a.d.c cVar = new com.bytedance.sdk.openadsdk.preload.a.d.c(writer);
        if (this.i) {
            cVar.c("  ");
        }
        cVar.d(this.e);
        return cVar;
    }

    public com.bytedance.sdk.openadsdk.preload.a.d.a a(Reader reader) {
        com.bytedance.sdk.openadsdk.preload.a.d.a aVar = new com.bytedance.sdk.openadsdk.preload.a.d.a(reader);
        aVar.a(this.j);
        return aVar;
    }

    public void a(l lVar, com.bytedance.sdk.openadsdk.preload.a.d.c cVar) throws m {
        boolean zG = cVar.g();
        cVar.b(true);
        boolean zH = cVar.h();
        cVar.c(this.h);
        boolean zI = cVar.i();
        cVar.d(this.e);
        try {
            try {
                com.bytedance.sdk.openadsdk.preload.a.b.l.a(lVar, cVar);
                cVar.b(zG);
                cVar.c(zH);
                cVar.d(zI);
            } catch (IOException e) {
                throw new m(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            cVar.b(zG);
            cVar.c(zH);
            cVar.d(zI);
            throw th;
        }
    }

    public <T> T a(String str, Type type) throws t {
        if (str == null) {
            return null;
        }
        return (T) a((Reader) new StringReader(str), type);
    }

    public <T> T a(Reader reader, Type type) throws t, m {
        com.bytedance.sdk.openadsdk.preload.a.d.a aVarA = a(reader);
        T t = (T) a(aVarA, type);
        a(t, aVarA);
        return t;
    }

    private static void a(Object obj, com.bytedance.sdk.openadsdk.preload.a.d.a aVar) {
        if (obj != null) {
            try {
                if (aVar.f() == com.bytedance.sdk.openadsdk.preload.a.d.b.END_DOCUMENT) {
                } else {
                    throw new m("JSON document was not fully consumed.");
                }
            } catch (com.bytedance.sdk.openadsdk.preload.a.d.d e) {
                throw new t(e);
            } catch (IOException e2) {
                throw new m(e2);
            }
        }
    }

    public <T> T a(com.bytedance.sdk.openadsdk.preload.a.d.a aVar, Type type) throws t, m {
        boolean zQ = aVar.q();
        boolean z = true;
        aVar.a(true);
        try {
            try {
                try {
                    aVar.f();
                    z = false;
                    T tB = a((com.bytedance.sdk.openadsdk.preload.a.c.a) com.bytedance.sdk.openadsdk.preload.a.c.a.a(type)).b(aVar);
                    aVar.a(zQ);
                    return tB;
                } catch (AssertionError e) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e.getMessage());
                    assertionError.initCause(e);
                    throw assertionError;
                } catch (IllegalStateException e2) {
                    throw new t(e2);
                }
            } catch (EOFException e3) {
                if (!z) {
                    throw new t(e3);
                }
                aVar.a(zQ);
                return null;
            } catch (IOException e4) {
                throw new t(e4);
            }
        } catch (Throwable th) {
            aVar.a(zQ);
            throw th;
        }
    }

    /* JADX INFO: compiled from: Gson.java */
    static class a<T> extends v<T> {
        private v<T> a;

        a() {
        }

        public void a(v<T> vVar) {
            if (this.a != null) {
                throw new AssertionError();
            }
            this.a = vVar;
        }

        @Override // com.bytedance.sdk.openadsdk.preload.a.v
        public T b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
            v<T> vVar = this.a;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            return vVar.b(aVar);
        }

        @Override // com.bytedance.sdk.openadsdk.preload.a.v
        public void a(com.bytedance.sdk.openadsdk.preload.a.d.c cVar, T t) throws IOException {
            v<T> vVar = this.a;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            vVar.a(cVar, t);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.e + ",factories:" + this.a + ",instanceCreators:" + this.u + "}";
    }
}
