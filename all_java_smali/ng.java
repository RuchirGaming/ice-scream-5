package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.impl.ne;
import com.yandex.mobile.ads.impl.nf;
import java.lang.Exception;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ng<I extends ne, O extends nf, E extends Exception> implements nc<I, O, E> {
    private final Thread a;
    private final I[] e;
    private final O[] f;
    private int h;
    private I i;
    private E j;
    private boolean k;
    private boolean l;
    private int m;
    private final Object b = new Object();
    private final ArrayDeque<I> c = new ArrayDeque<>();
    private final ArrayDeque<O> d = new ArrayDeque<>();
    private int g = 2;

    protected abstract E a(I i, O o, boolean z);

    protected abstract E a(Throwable th);

    protected abstract I f();

    protected abstract O g();

    @Override // com.yandex.mobile.ads.impl.nc
    public final /* synthetic */ void a(Object obj) throws Exception {
        ne neVar = (ne) obj;
        synchronized (this.b) {
            xu.a(neVar == this.i);
            this.c.addLast((I) neVar);
            j();
            this.i = null;
        }
    }

    protected ng(I[] iArr, O[] oArr) {
        this.e = iArr;
        for (int i = 0; i < this.g; i++) {
            ((I[]) this.e)[i] = f();
        }
        this.f = oArr;
        this.h = 2;
        for (int i2 = 0; i2 < this.h; i2++) {
            ((O[]) this.f)[i2] = g();
        }
        Thread thread = new Thread() { // from class: com.yandex.mobile.ads.impl.ng.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                ng.a(ng.this);
            }
        };
        this.a = thread;
        thread.start();
    }

    protected final void e() {
        xu.b(this.g == this.e.length);
        for (I i : this.e) {
            i.d(1024);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.yandex.mobile.ads.impl.nc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public I a() throws Exception {
        I i;
        synchronized (this.b) {
            xu.b(this.i == null);
            if (this.g == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i2 = this.g - 1;
                this.g = i2;
                i = iArr[i2];
            }
            this.i = i;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.yandex.mobile.ads.impl.nc
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public O b() throws Exception {
        synchronized (this.b) {
            if (this.d.isEmpty()) {
                return null;
            }
            return this.d.removeFirst();
        }
    }

    protected void a(O o) {
        synchronized (this.b) {
            o.a();
            O[] oArr = this.f;
            int i = this.h;
            this.h = i + 1;
            oArr[i] = o;
            j();
        }
    }

    @Override // com.yandex.mobile.ads.impl.nc
    public final void c() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            if (this.i != null) {
                a((ne) this.i);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                a((ne) this.c.removeFirst());
            }
            while (!this.d.isEmpty()) {
                this.d.removeFirst().g();
            }
            this.j = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.nc
    public final void d() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private void j() {
        if (l()) {
            this.b.notify();
        }
    }

    private boolean k() throws InterruptedException {
        E e;
        synchronized (this.b) {
            while (!this.l && !l()) {
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            I iRemoveFirst = this.c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (iRemoveFirst.c()) {
                o.b(4);
            } else {
                if (iRemoveFirst.f_()) {
                    o.b(Integer.MIN_VALUE);
                }
                try {
                    e = (E) a(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) a((Throwable) e2);
                } catch (RuntimeException e3) {
                    e = (E) a((Throwable) e3);
                }
                if (e != null) {
                    synchronized (this.b) {
                        this.j = e;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    o.g();
                } else if (o.f_()) {
                    this.m++;
                    o.g();
                } else {
                    o.b = this.m;
                    this.m = 0;
                    this.d.addLast(o);
                }
                a((ne) iRemoveFirst);
            }
            return true;
        }
    }

    private boolean l() {
        return !this.c.isEmpty() && this.h > 0;
    }

    private void a(I i) {
        i.a();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    static /* synthetic */ void a(ng ngVar) {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (ngVar.k());
    }
}
