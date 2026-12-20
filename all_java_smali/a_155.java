package com.bytedance.sdk.openadsdk.k.f;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.k.a.c;
import com.bytedance.sdk.openadsdk.k.d;
import com.bytedance.sdk.openadsdk.k.e;
import com.bytedance.sdk.openadsdk.k.f;
import com.bytedance.sdk.openadsdk.utils.q;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: VideoCachePreloader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    public static final boolean a = q.c();
    private HashMap<String, Boolean> b;
    private C0072a c;

    private a() {
        this.b = new HashMap<>();
        b();
    }

    public static a a() {
        return b.a;
    }

    /* JADX INFO: compiled from: VideoCachePreloader.java */
    private static class b {
        private static final a a = new a();
    }

    public boolean b() {
        if (this.c != null) {
            return true;
        }
        c cVarC = c();
        if (cVarC == null) {
            return false;
        }
        e.a(true);
        e.b(true);
        e.a(1);
        f.a().d();
        try {
            C0072a c0072a = new C0072a();
            this.c = c0072a;
            c0072a.start();
            e.a(cVarC, n.a());
            d.c().a(30000L, 30000L, 30000L);
            d.c().a(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(com.bytedance.sdk.openadsdk.k.f.b bVar) {
        if (!b()) {
            return false;
        }
        this.c.a(bVar);
        return true;
    }

    public String b(com.bytedance.sdk.openadsdk.k.f.b bVar) {
        if (bVar == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(bVar.c);
        return f.a().a(false, z, z ? bVar.c : bVar.a, bVar.a);
    }

    private static c c() {
        c cVar = null;
        if (!com.bytedance.sdk.openadsdk.k.g.a.d()) {
            return null;
        }
        File file = new File(com.bytedance.sdk.openadsdk.k.g.a.a(com.bytedance.sdk.openadsdk.k.g.a.b(), "cache").getPath());
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            c cVar2 = new c(file);
            try {
                cVar2.a(104857600L);
                return cVar2;
            } catch (IOException e) {
                e = e;
                cVar = cVar2;
                e.printStackTrace();
                return cVar;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.k.f.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoCachePreloader.java */
    class C0072a extends Thread {
        private final Queue<C0073a> d = new ArrayBlockingQueue(10);
        private Queue<C0073a> b = new LinkedBlockingQueue();
        private boolean c = true;
        private Queue<C0073a> e = new LinkedBlockingQueue();

        private void a() {
        }

        private void b() {
        }

        public C0072a() {
        }

        private C0073a a(int i, com.bytedance.sdk.openadsdk.k.f.b bVar) {
            b();
            q.b("VideoCachePreloader", "pool: " + this.d.size());
            C0073a c0073aPoll = this.d.poll();
            if (c0073aPoll == null) {
                c0073aPoll = new C0073a();
            }
            c0073aPoll.a = i;
            c0073aPoll.f = bVar;
            return c0073aPoll;
        }

        private void a(C0073a c0073a) {
            a();
            c0073a.c = null;
            c0073a.b = null;
            c0073a.a = -1;
            c0073a.f = null;
            this.d.offer(c0073a);
        }

        private synchronized void b(C0073a c0073a) {
            b();
            this.e.add(c0073a);
            notify();
        }

        private void c(C0073a c0073a) {
            a();
            if (c0073a == null) {
                return;
            }
            this.b.offer(c0073a);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.c) {
                synchronized (this) {
                    if (!this.e.isEmpty()) {
                        c();
                    }
                    while (!this.b.isEmpty()) {
                        C0073a c0073aPoll = this.b.poll();
                        if (c0073aPoll != null) {
                            int i = c0073aPoll.a;
                            if (i != 0) {
                                if (i == 1) {
                                    d.c().a(c0073aPoll.b);
                                } else if (i == 2) {
                                    d.c().d();
                                } else if (i == 3) {
                                    d.c().d();
                                    if (e.c() != null) {
                                        e.c().a();
                                    }
                                    if (e.b() != null) {
                                        e.b().a();
                                    }
                                } else if (i == 4) {
                                    d.c().d();
                                    this.c = false;
                                }
                            } else if (c0073aPoll.c != null && c0073aPoll.c.length > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (String str : c0073aPoll.c) {
                                    if (com.bytedance.sdk.openadsdk.k.g.d.a(str)) {
                                        arrayList.add(str);
                                    }
                                }
                                d.c().a(false, !TextUtils.isEmpty(c0073aPoll.e), c0073aPoll.d, c0073aPoll.b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                            }
                            a(c0073aPoll);
                        }
                    }
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private void c() {
            a();
            while (true) {
                C0073a c0073aPoll = this.e.poll();
                if (c0073aPoll == null) {
                    return;
                }
                c0073aPoll.b = c0073aPoll.f.a;
                c0073aPoll.c = new String[]{c0073aPoll.f.a};
                c0073aPoll.d = c0073aPoll.f.b;
                c0073aPoll.e = c0073aPoll.f.c;
                if (!TextUtils.isEmpty(c0073aPoll.f.c)) {
                    c0073aPoll.b = c0073aPoll.f.c;
                }
                c0073aPoll.f = null;
                c(c0073aPoll);
            }
        }

        public void a(com.bytedance.sdk.openadsdk.k.f.b bVar) {
            b(a(0, bVar));
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.k.f.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VideoCachePreloader.java */
        private class C0073a {
            public int a;
            public String b;
            public String[] c;
            public int d;
            public String e;
            public com.bytedance.sdk.openadsdk.k.f.b f;

            public C0073a() {
            }
        }
    }
}
