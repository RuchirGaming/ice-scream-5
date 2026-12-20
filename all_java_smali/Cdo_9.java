package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.inmobi.media.do, reason: invalid class name */
/* JADX INFO: compiled from: VisibilityTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Cdo {
    private static final String a = Cdo.class.getSimpleName();
    boolean b;
    public c c;
    private final ArrayList<View> d;
    private long e;
    private final Map<View, d> f;
    private final a g;
    private final b h;
    private final Handler i;
    private boolean j;

    /* JADX INFO: renamed from: com.inmobi.media.do$a */
    /* JADX INFO: compiled from: VisibilityTracker.java */
    public interface a {
        boolean a(View view, View view2, int i, Object obj);
    }

    /* JADX INFO: renamed from: com.inmobi.media.do$c */
    /* JADX INFO: compiled from: VisibilityTracker.java */
    public interface c {
        void a(List<View> list, List<View> list2);
    }

    protected abstract int a();

    protected abstract void b();

    static /* synthetic */ boolean a(Cdo cdo) {
        cdo.j = false;
        return false;
    }

    /* JADX INFO: renamed from: com.inmobi.media.do$d */
    /* JADX INFO: compiled from: VisibilityTracker.java */
    static class d {
        int a;
        long b;
        View c;
        Object d;

        d() {
        }
    }

    Cdo(a aVar) {
        this(new WeakHashMap(10), aVar, new Handler(Looper.getMainLooper()));
    }

    private Cdo(Map<View, d> map, a aVar, Handler handler) {
        this.e = 0L;
        this.b = true;
        this.f = map;
        this.g = aVar;
        this.i = handler;
        this.h = new b(this);
        this.d = new ArrayList<>(50);
    }

    public void c() {
        this.h.run();
        this.i.removeCallbacksAndMessages(null);
        this.j = false;
        this.b = true;
    }

    public void d() {
        this.b = false;
        h();
    }

    protected final void a(View view, Object obj, int i) {
        a(view, view, obj, i);
    }

    public final void a(View view, View view2, Object obj, int i) {
        d dVar = this.f.get(view2);
        if (dVar == null) {
            dVar = new d();
            this.f.put(view2, dVar);
            this.e++;
        }
        dVar.a = i;
        dVar.b = this.e;
        dVar.c = view;
        dVar.d = obj;
        long j = this.e;
        if (j % 50 == 0) {
            a(j - 50);
        }
        if (1 == this.f.size()) {
            d();
        }
    }

    private void a(long j) {
        for (Map.Entry<View, d> entry : this.f.entrySet()) {
            if (entry.getValue().b < j) {
                this.d.add(entry.getKey());
            }
        }
        Iterator<View> it = this.d.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        this.d.clear();
    }

    public final void a(View view) {
        if (this.f.remove(view) != null) {
            this.e--;
            if (this.f.size() == 0) {
                c();
            }
        }
    }

    public final void f() {
        this.f.clear();
        this.i.removeMessages(0);
        this.j = false;
    }

    final void a(Object obj) {
        if (obj == null) {
            return;
        }
        View key = null;
        for (Map.Entry<View, d> entry : this.f.entrySet()) {
            if (entry.getValue().d.equals(obj)) {
                key = entry.getKey();
                break;
            }
        }
        if (key != null) {
            a(key);
        }
    }

    final boolean g() {
        return !this.f.isEmpty();
    }

    protected void e() {
        f();
        this.c = null;
        this.b = true;
    }

    final void h() {
        if (this.j || this.b) {
            return;
        }
        this.j = true;
        this.i.postDelayed(this.h, a());
    }

    /* JADX INFO: renamed from: com.inmobi.media.do$b */
    /* JADX INFO: compiled from: VisibilityTracker.java */
    static class b implements Runnable {
        private WeakReference<Cdo> c;
        private final ArrayList<View> b = new ArrayList<>();
        private final ArrayList<View> a = new ArrayList<>();

        b(Cdo cdo) {
            this.c = new WeakReference<>(cdo);
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar;
            Cdo cdo = this.c.get();
            if (cdo != null) {
                Cdo.a(cdo);
                for (Map.Entry entry : cdo.f.entrySet()) {
                    View view = (View) entry.getKey();
                    if (cdo.g.a(((d) entry.getValue()).c, view, ((d) entry.getValue()).a, ((d) entry.getValue()).d)) {
                        this.a.add(view);
                    } else {
                        this.b.add(view);
                    }
                }
            }
            if (cdo != null && (cVar = cdo.c) != null) {
                cVar.a(this.a, this.b);
            }
            this.a.clear();
            this.b.clear();
            if (cdo != null) {
                cdo.b();
            }
        }
    }
}
