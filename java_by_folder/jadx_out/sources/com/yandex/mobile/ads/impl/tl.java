package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface tl {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tl$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$b(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$c(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$d(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$e(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$f(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$g(tl tlVar, int i, tk.a aVar) {
        }

        public static void $default$h(tl tlVar, int i, tk.a aVar) {
        }
    }

    void a(int i, tk.a aVar);

    void b(int i, tk.a aVar);

    void c(int i, tk.a aVar);

    void d(int i, tk.a aVar);

    void e(int i, tk.a aVar);

    void f(int i, tk.a aVar);

    void g(int i, tk.a aVar);

    void h(int i, tk.a aVar);

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class b {
        public final wk a;
        public final Uri b;
        public final Map<String, List<String>> c;
        public final long d;
        public final long e;
        public final long f;

        public b(wk wkVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3) {
            this.a = wkVar;
            this.b = uri;
            this.c = map;
            this.d = j;
            this.e = j2;
            this.f = j3;
        }
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class c {
        public final int b;
        public final le c;
        public final long f;
        public final long g;
        public final int a = 1;
        public final int d = 0;
        public final Object e = null;

        public c(int i, le leVar, long j, long j2) {
            this.b = i;
            this.c = leVar;
            this.f = j;
            this.g = j2;
        }
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class a {
        public final int a;
        public final tk.a b;
        private final CopyOnWriteArrayList<C0204a> c;
        private final long d;

        public a() {
            this(new CopyOnWriteArrayList(), null);
        }

        private a(CopyOnWriteArrayList<C0204a> copyOnWriteArrayList, tk.a aVar) {
            this.c = copyOnWriteArrayList;
            this.a = 0;
            this.b = aVar;
            this.d = 0L;
        }

        public final a a(tk.a aVar) {
            return new a(this.c, aVar);
        }

        public final void a(Handler handler, tl tlVar) {
            xu.a((handler == null || tlVar == null) ? false : true);
            this.c.add(new C0204a(handler, tlVar));
        }

        public final void a(tl tlVar) {
            for (C0204a c0204a : this.c) {
                if (c0204a.b == tlVar) {
                    this.c.remove(c0204a);
                }
            }
        }

        public final void a() {
            final tk.a aVar = (tk.a) xu.b(this.b);
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$JCDVUqBrKpJAJ0gWf8-nE3iy9Tw
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c(tlVar, aVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(tl tlVar, tk.a aVar) {
            tlVar.a(this.a, aVar);
        }

        public final void b() {
            final tk.a aVar = (tk.a) xu.b(this.b);
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$RYCMv02oluKkuSh5kkLFGtR2MmM
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(tlVar, aVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(tl tlVar, tk.a aVar) {
            tlVar.b(this.a, aVar);
        }

        public final void a(wk wkVar, long j, long j2, long j3) {
            final b bVar = new b(wkVar, wkVar.a, Collections.emptyMap(), j3, 0L, 0L);
            final c cVar = new c(-1, null, a(j), a(j2));
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$VYw8ZwjqViD1KrXO0mBG3JV5UJU
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c(tlVar, bVar, cVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(tl tlVar, b bVar, c cVar) {
            tlVar.c(this.a, this.b);
        }

        public final void a(wk wkVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3, long j4, long j5) {
            final b bVar = new b(wkVar, uri, map, j3, j4, j5);
            final c cVar = new c(-1, null, a(j), a(j2));
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$VZw3LySyb9aPK2bm4ZxvSzBCgGY
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(tlVar, bVar, cVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(tl tlVar, b bVar, c cVar) {
            tlVar.d(this.a, this.b);
        }

        public final void b(wk wkVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3, long j4, long j5) {
            final b bVar = new b(wkVar, uri, map, j3, j4, j5);
            final c cVar = new c(-1, null, a(j), a(j2));
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$6IfIvYnmXKv6NJ3oUtWaMK5JIT0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(tlVar, bVar, cVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(tl tlVar, b bVar, c cVar) {
            tlVar.e(this.a, this.b);
        }

        public final void a(wk wkVar, Uri uri, Map<String, List<String>> map, long j, long j2, long j3, long j4, long j5, final IOException iOException, final boolean z) {
            final b bVar = new b(wkVar, uri, map, j3, j4, j5);
            final c cVar = new c(-1, null, a(j), a(j2));
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$2iglJ2iGXururAdaEkpgOZYWzk4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(tlVar, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(tl tlVar, b bVar, c cVar, IOException iOException, boolean z) {
            tlVar.f(this.a, this.b);
        }

        public final void c() {
            final tk.a aVar = (tk.a) xu.b(this.b);
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$8Wv9T28hjzt-rvlbSVQpOeD7l6c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(tlVar, aVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(tl tlVar, tk.a aVar) {
            tlVar.g(this.a, aVar);
        }

        public final void a(int i, le leVar, long j) {
            final c cVar = new c(i, leVar, a(j), C.TIME_UNSET);
            for (C0204a c0204a : this.c) {
                final tl tlVar = c0204a.b;
                a(c0204a.a, new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$tl$a$i5J7voZBL7VnYKR55tQdbrTA6eI
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(tlVar, cVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(tl tlVar, c cVar) {
            tlVar.h(this.a, this.b);
        }

        private long a(long j) {
            long jA = kv.a(j);
            return jA == C.TIME_UNSET ? C.TIME_UNSET : this.d + jA;
        }

        private static void a(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tl$a$a, reason: collision with other inner class name */
        private static final class C0204a {
            public final Handler a;
            public final tl b;

            public C0204a(Handler handler, tl tlVar) {
                this.a = handler;
                this.b = tlVar;
            }
        }
    }
}
