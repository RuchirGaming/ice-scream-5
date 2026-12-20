package com.inmobi.media;

import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ImpressionTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class dj {
    private static final String d = dj.class.getSimpleName();
    final Cdo a;
    final Map<View, b> b;
    final Handler c;
    private final Map<View, b> e;
    private final c f;
    private final long g;
    private Cdo.c h;
    private a i;

    /* JADX INFO: compiled from: ImpressionTracker.java */
    interface a {
        void a(View view, Object obj);
    }

    /* JADX INFO: compiled from: ImpressionTracker.java */
    static class b {
        Object a;
        int b;
        int c;
        long d = Long.MAX_VALUE;

        b(Object obj, int i, int i2) {
            this.a = obj;
            this.b = i;
            this.c = i2;
        }
    }

    dj(ez.k kVar, Cdo cdo, a aVar) {
        this(new WeakHashMap(), new WeakHashMap(), cdo, new Handler(), kVar, aVar);
    }

    private dj(Map<View, b> map, Map<View, b> map2, Cdo cdo, Handler handler, ez.k kVar, a aVar) {
        this.e = map;
        this.b = map2;
        this.a = cdo;
        this.g = kVar.impressionPollIntervalMillis;
        Cdo.c cVar = new Cdo.c() { // from class: com.inmobi.media.dj.1
            @Override // com.inmobi.media.Cdo.c
            public final void a(List<View> list, List<View> list2) {
                for (View view : list) {
                    b bVar = (b) dj.this.e.get(view);
                    if (bVar == null) {
                        dj.this.a(view);
                    } else {
                        b bVar2 = (b) dj.this.b.get(view);
                        if (bVar2 == null || !bVar.a.equals(bVar2.a)) {
                            bVar.d = SystemClock.uptimeMillis();
                            dj.this.b.put(view, bVar);
                        }
                    }
                }
                Iterator<View> it = list2.iterator();
                while (it.hasNext()) {
                    dj.this.b.remove(it.next());
                }
                dj.this.d();
            }
        };
        this.h = cVar;
        this.a.c = cVar;
        this.c = handler;
        this.f = new c(this);
        this.i = aVar;
    }

    final void a(View view, Object obj, int i, int i2) {
        b bVar = this.e.get(view);
        if (bVar == null || !bVar.a.equals(obj)) {
            a(view);
            b bVar2 = new b(obj, i, i2);
            this.e.put(view, bVar2);
            this.a.a(view, obj, bVar2.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        this.e.remove(view);
        this.b.remove(view);
        this.a.a(view);
    }

    final void a(Object obj) {
        View key;
        Iterator<Map.Entry<View, b>> it = this.e.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                key = null;
                break;
            }
            Map.Entry<View, b> next = it.next();
            if (next.getValue().a.equals(obj)) {
                key = next.getKey();
                break;
            }
        }
        if (key != null) {
            a(key);
        }
    }

    final void a() {
        for (Map.Entry<View, b> entry : this.e.entrySet()) {
            this.a.a(entry.getKey(), entry.getValue().a, entry.getValue().b);
        }
        d();
        this.a.d();
    }

    final boolean b() {
        return !this.e.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.c.hasMessages(0)) {
            return;
        }
        this.c.postDelayed(this.f, this.g);
    }

    /* JADX INFO: compiled from: ImpressionTracker.java */
    static class c implements Runnable {
        private final ArrayList<View> a = new ArrayList<>();
        private WeakReference<dj> b;

        c(dj djVar) {
            this.b = new WeakReference<>(djVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            dj djVar = this.b.get();
            if (djVar != null) {
                for (Map.Entry entry : djVar.b.entrySet()) {
                    View view = (View) entry.getKey();
                    b bVar = (b) entry.getValue();
                    if (dj.a(bVar.d, bVar.c) && this.b.get() != null) {
                        djVar.i.a(view, bVar.a);
                        this.a.add(view);
                    }
                }
                Iterator<View> it = this.a.iterator();
                while (it.hasNext()) {
                    djVar.a(it.next());
                }
                this.a.clear();
                if (djVar.b.isEmpty()) {
                    return;
                }
                djVar.d();
            }
        }
    }

    final void c() {
        this.e.clear();
        this.b.clear();
        this.a.f();
        this.c.removeMessages(0);
        this.a.e();
        this.h = null;
    }

    static /* synthetic */ boolean a(long j, int i) {
        return SystemClock.uptimeMillis() - j >= ((long) i);
    }
}
