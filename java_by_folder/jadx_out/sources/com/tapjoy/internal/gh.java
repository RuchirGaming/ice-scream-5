package com.tapjoy.internal;

import android.os.SystemClock;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class gh {
    private static gh c;
    private static final ThreadLocal<Map<String, a>> b = new ThreadLocal<Map<String, a>>() { // from class: com.tapjoy.internal.gh.1
        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ Map<String, a> initialValue() {
            return new HashMap();
        }
    };
    private static volatile boolean d = false;

    @Nullable
    static Set<String> a = null;

    protected abstract void a();

    protected abstract void a(long j);

    protected abstract void a(long j, String str, @Nullable String str2, @Nullable Map<String, Long> map);

    public static void a(gj gjVar) {
        if (c == null) {
            c = gjVar;
            if (d) {
                gjVar.a(u.b());
            }
        }
    }

    public static void a(boolean z) {
        if (d != z) {
            d = z;
            gh ghVar = c;
            if (ghVar != null) {
                if (z) {
                    ghVar.a(u.b());
                } else {
                    ghVar.a();
                }
            }
        }
    }

    public static void a(Collection<String> collection) {
        if (collection == null || collection.isEmpty()) {
            a = null;
        } else {
            a = new HashSet(collection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, @Nullable String str2, @Nullable Map<String, Long> map) {
        gh ghVar;
        Set<String> set = a;
        if ((set == null || !set.contains(str)) && d && (ghVar = c) != null) {
            ghVar.a(u.b(), str, str2, map);
        }
    }

    public static void a(String str, @Nullable TreeMap<String, Object> treeMap, @Nullable Map<String, Long> map) {
        b(str, treeMap != null ? bc.a((Object) treeMap) : null, map);
    }

    public static a a(String str) {
        a aVarA = new a(str).a();
        b.get().put(str, aVarA);
        return aVarA;
    }

    public static a b(String str) {
        a aVarRemove = b.get().remove(str);
        return aVarRemove != null ? aVarRemove.b() : new a(str);
    }

    public static a c(String str) {
        return b.get().get(str);
    }

    public static a d(String str) {
        return b.get().remove(str);
    }

    public static void a(String str, a aVar) {
        if (aVar != null) {
            if (str.equals(aVar.a)) {
                b.get().put(str, aVar);
            } else {
                String str2 = aVar.a;
            }
        }
    }

    public static a e(String str) {
        return new a(str);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class a {
        final String a;
        private final TreeMap<String, Object> b = new TreeMap<>();
        private final Map<String, Long> c = new HashMap();
        private volatile long d;

        a(String str) {
            this.a = str;
        }

        public final a a() {
            try {
                this.d = SystemClock.elapsedRealtime();
            } catch (NullPointerException unused) {
                this.d = -1L;
            }
            return this;
        }

        public final a b() {
            long j = this.d;
            if (j != -1) {
                try {
                    a("spent_time", SystemClock.elapsedRealtime() - j);
                } catch (NullPointerException unused) {
                }
            }
            return this;
        }

        public final a a(String str, Object obj) {
            this.b.put(str, obj);
            return this;
        }

        public final a a(Map<String, Object> map) {
            if (map != null) {
                this.b.putAll(map);
            }
            return this;
        }

        public final a a(String str) {
            this.b.put("failure", str);
            return this;
        }

        public final a b(String str) {
            this.b.put("misuse", str);
            return this;
        }

        public final a a(String str, long j) {
            this.c.put(str, Long.valueOf(j));
            return this;
        }

        public final a b(Map<String, Long> map) {
            if (map != null) {
                this.c.putAll(map);
            }
            return this;
        }

        public final void c() {
            gh.b(this.a, this.b.size() > 0 ? bc.a((Object) this.b) : null, this.c.size() > 0 ? this.c : null);
        }
    }
}
