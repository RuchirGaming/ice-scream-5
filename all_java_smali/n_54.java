package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: InternalContainer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class n {
    private static volatile com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.d.a> a;
    private static volatile com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> b;
    private static volatile com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> c;
    private static volatile o<com.bytedance.sdk.openadsdk.d.a> d;
    private static volatile com.bytedance.sdk.openadsdk.m.a e;
    private static volatile com.bytedance.sdk.openadsdk.i.b.a f;
    private static volatile Context g;
    private static volatile com.bytedance.sdk.openadsdk.core.h.e h;

    public static synchronized Context a() {
        if (g == null) {
            a(null);
        }
        return g;
    }

    public static synchronized void a(Context context) {
        if (g == null) {
            if (a.a() != null) {
                try {
                    g = a.a();
                    if (g != null) {
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            if (context != null) {
                g = context.getApplicationContext();
            }
        }
    }

    public static void b() {
        a = null;
        e = null;
        f = null;
    }

    public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.d.a> c() {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return com.bytedance.sdk.openadsdk.d.c.c();
        }
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        a = new com.bytedance.sdk.openadsdk.d.d();
                    } else {
                        a = new com.bytedance.sdk.openadsdk.d.c<>(new com.bytedance.sdk.openadsdk.d.g(g), f(), j(), b(g));
                    }
                }
            }
        }
        return a;
    }

    public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> d() {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return com.bytedance.sdk.openadsdk.d.c.d();
        }
        if (c == null) {
            synchronized (n.class) {
                if (c == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        c = new com.bytedance.sdk.openadsdk.d.n(false);
                    } else {
                        c = a("ttad_bk_batch_stats", "AdStatsEventBatchThread", false);
                    }
                }
            }
        }
        return c;
    }

    public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> e() {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return com.bytedance.sdk.openadsdk.d.c.d();
        }
        if (b == null) {
            synchronized (n.class) {
                if (b == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        b = new com.bytedance.sdk.openadsdk.d.n(true);
                    } else {
                        b = a("ttad_bk_stats", "AdStatsEventThread", true);
                    }
                }
            }
        }
        return b;
    }

    public static o<com.bytedance.sdk.openadsdk.d.a> f() {
        if (d == null) {
            synchronized (n.class) {
                if (d == null) {
                    d = new p(g);
                }
            }
        }
        return d;
    }

    public static com.bytedance.sdk.openadsdk.m.a g() {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return com.bytedance.sdk.openadsdk.m.b.d();
        }
        if (e == null) {
            synchronized (com.bytedance.sdk.openadsdk.m.a.class) {
                if (e == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        e = new com.bytedance.sdk.openadsdk.m.c();
                    } else {
                        e = new com.bytedance.sdk.openadsdk.m.b(g, new com.bytedance.sdk.openadsdk.m.h(g));
                    }
                }
            }
        }
        return e;
    }

    private static com.bytedance.sdk.openadsdk.d.h.b j() {
        return com.bytedance.sdk.openadsdk.d.h.b.a();
    }

    public static com.bytedance.sdk.openadsdk.d.c<com.bytedance.sdk.openadsdk.i.b.c.a> a(String str, String str2, boolean z) {
        com.bytedance.sdk.openadsdk.d.h.b bVarB;
        com.bytedance.sdk.openadsdk.d.f mVar;
        if (z) {
            mVar = new com.bytedance.sdk.openadsdk.d.o(g);
            bVarB = com.bytedance.sdk.openadsdk.d.h.b.a();
        } else {
            bVarB = com.bytedance.sdk.openadsdk.d.h.b.b();
            mVar = new com.bytedance.sdk.openadsdk.d.m(g);
        }
        com.bytedance.sdk.openadsdk.d.h.a aVarB = b(g);
        return new com.bytedance.sdk.openadsdk.d.c<>(mVar, null, bVarB, aVarB, new com.bytedance.sdk.openadsdk.d.p(str, str2, mVar, null, bVarB, aVarB));
    }

    private static com.bytedance.sdk.openadsdk.d.h.a b(final Context context) {
        return new com.bytedance.sdk.openadsdk.d.h.a() { // from class: com.bytedance.sdk.openadsdk.core.n.1
            @Override // com.bytedance.sdk.openadsdk.d.h.a
            public boolean a() {
                Context contextA = context;
                if (contextA == null) {
                    contextA = n.a();
                }
                return com.bytedance.sdk.openadsdk.utils.t.a(contextA);
            }
        };
    }

    public static com.bytedance.sdk.openadsdk.core.h.e h() {
        if (h == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.h.e.class) {
                if (h == null) {
                    h = new com.bytedance.sdk.openadsdk.core.h.e();
                }
            }
        }
        return h;
    }

    public static com.bytedance.sdk.openadsdk.i.b.a i() {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return com.bytedance.sdk.openadsdk.i.b.c.c();
        }
        if (f == null) {
            synchronized (com.bytedance.sdk.openadsdk.i.b.c.class) {
                if (f == null) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        f = new com.bytedance.sdk.openadsdk.i.b.d();
                    } else {
                        f = new com.bytedance.sdk.openadsdk.i.b.c();
                    }
                }
            }
        }
        return f;
    }

    /* JADX INFO: compiled from: InternalContainer.java */
    private static class a {
        private static volatile Application a;

        public static Application a() {
            return a;
        }

        static {
            try {
                Object objB = b();
                a = (Application) objB.getClass().getMethod("getApplication", new Class[0]).invoke(objB, new Object[0]);
                com.bytedance.sdk.openadsdk.utils.q.e("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.utils.q.c("MyApplication", "application get failed", th);
            }
        }

        private static Object b() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.utils.q.c("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
