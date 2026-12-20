package com.yandex.metrica.impl.ob;

import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1742pe {
    private final Ky a;
    private volatile boolean b = true;
    private final BlockingQueue<a> c = new LinkedBlockingQueue();
    private ConcurrentHashMap<Class, CopyOnWriteArrayList<C1871ue<? extends C1793re>>> d = new ConcurrentHashMap<>();
    private WeakHashMap<Object, CopyOnWriteArrayList<c>> e = new WeakHashMap<>();
    private ConcurrentHashMap<Class, C1793re> f = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe$a */
    static class a {
        private final C1793re a;
        private final C1871ue<? extends C1793re> b;

        /* synthetic */ a(C1793re c1793re, C1871ue c1871ue, RunnableC1716oe runnableC1716oe) {
            this(c1793re, c1871ue);
        }

        void a() {
            try {
                if (this.b.a(this.a)) {
                    return;
                }
                this.b.b(this.a);
            } catch (Throwable unused) {
            }
        }

        private a(C1793re c1793re, C1871ue<? extends C1793re> c1871ue) {
            this.a = c1793re;
            this.b = c1871ue;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe$b */
    private static final class b {
        private static final C1742pe a = new C1742pe();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe$c */
    private static class c {
        final CopyOnWriteArrayList<C1871ue<? extends C1793re>> a;
        final C1871ue<? extends C1793re> b;

        /* synthetic */ c(CopyOnWriteArrayList copyOnWriteArrayList, C1871ue c1871ue, RunnableC1716oe runnableC1716oe) {
            this(copyOnWriteArrayList, c1871ue);
        }

        protected void a() {
            this.a.remove(this.b);
        }

        protected void finalize() throws Throwable {
            super.finalize();
            a();
        }

        private c(CopyOnWriteArrayList<C1871ue<? extends C1793re>> copyOnWriteArrayList, C1871ue<? extends C1793re> c1871ue) {
            this.a = copyOnWriteArrayList;
            this.b = c1871ue;
        }
    }

    C1742pe() {
        Ky kyA = Ly.a("YMM-BD", new RunnableC1716oe(this));
        this.a = kyA;
        kyA.start();
    }

    public static final C1742pe a() {
        return b.a;
    }

    public synchronized void b(C1793re c1793re) {
        a(c1793re);
        this.f.put(c1793re.getClass(), c1793re);
    }

    public synchronized void a(C1793re c1793re) {
        CopyOnWriteArrayList<C1871ue<? extends C1793re>> copyOnWriteArrayList = this.d.get(c1793re.getClass());
        if (copyOnWriteArrayList != null) {
            Iterator<C1871ue<? extends C1793re>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                a(c1793re, it.next());
            }
        }
    }

    void a(C1793re c1793re, C1871ue<? extends C1793re> c1871ue) {
        this.c.add(new a(c1793re, c1871ue, null));
    }

    public synchronized void a(Class<? extends C1793re> cls) {
        this.f.remove(cls);
    }

    public synchronized void a(Object obj, Class cls, C1871ue<? extends C1793re> c1871ue) {
        CopyOnWriteArrayList<C1871ue<? extends C1793re>> copyOnWriteArrayList = this.d.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.d.put(cls, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(c1871ue);
        CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.e.get(obj);
        if (copyOnWriteArrayList2 == null) {
            copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            this.e.put(obj, copyOnWriteArrayList2);
        }
        copyOnWriteArrayList2.add(new c(copyOnWriteArrayList, c1871ue, null));
        C1793re c1793re = this.f.get(cls);
        if (c1793re != null) {
            a(c1793re, c1871ue);
        }
    }

    public synchronized void a(Object obj) {
        CopyOnWriteArrayList<c> copyOnWriteArrayListRemove = this.e.remove(obj);
        if (copyOnWriteArrayListRemove != null) {
            Iterator<c> it = copyOnWriteArrayListRemove.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }
}
