package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wb extends Ky {
    private final Executor b;
    private volatile a g;
    private C1378bo h;
    private final Mj i;
    private final BlockingQueue<a> d = new LinkedBlockingQueue();
    private final Object e = new Object();
    private final Object f = new Object();
    private Executor c = new Cy();

    private static class a {
        final Zb a;
        private final String b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            return this.b.equals(((a) obj).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        private a(Zb zb) {
            this.a = zb;
            this.b = zb.b();
        }
    }

    public Wb(Context context, Executor executor, Mj mj) {
        this.b = executor;
        this.i = mj;
        this.h = new C1378bo(context);
    }

    Executor a(Zb zb) {
        return zb.D() ? this.b : this.c;
    }

    public void b() {
        synchronized (this.f) {
            a aVar = this.g;
            if (aVar != null) {
                aVar.a.B();
            }
            while (!this.d.isEmpty()) {
                try {
                    this.d.take().a.B();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public void c(Zb zb) {
        synchronized (this.e) {
            a aVar = new a(zb);
            if (isRunning() && !a(aVar) && aVar.a.z()) {
                this.d.offer(aVar);
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Zb zb = null;
        while (isRunning()) {
            try {
                synchronized (this.f) {
                    try {
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.g = this.d.take();
                zb = this.g.a;
                a(zb).execute(b(zb));
                synchronized (this.f) {
                    this.g = null;
                    if (zb != null) {
                        zb.B();
                    }
                }
            } catch (InterruptedException unused) {
                synchronized (this.f) {
                    this.g = null;
                    if (zb != null) {
                        zb.B();
                    }
                }
            } catch (Throwable th2) {
                synchronized (this.f) {
                    this.g = null;
                    if (zb != null) {
                        zb.B();
                    }
                    throw th2;
                }
            }
        }
    }

    private boolean a(a aVar) {
        return this.d.contains(aVar) || aVar.equals(this.g);
    }

    RunnableC1366bc b(Zb zb) {
        return new RunnableC1366bc(this.h, new C1405co(new Cdo(this.i, zb.d()), zb.m()), zb, this, "NetworkTaskQueue");
    }
}
