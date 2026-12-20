package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.ServiceConnection;
import com.yandex.metrica.IMetricaService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1579jb {
    public static final long a = TimeUnit.SECONDS.toMillis(10);
    private final Context b;
    private final Gy c;
    private final List<a> e = new CopyOnWriteArrayList();
    private volatile IMetricaService f = null;
    private final Object g = new Object();
    private final Runnable h = new RunnableC1526hb(this);
    private final ServiceConnection i = new ServiceConnectionC1553ib(this);
    private boolean d = false;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jb$a */
    interface a {
        void a();

        void b();
    }

    public C1579jb(Context context, Gy gy) {
        this.b = context.getApplicationContext();
        this.c = gy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        if (this.b != null && e()) {
            try {
                this.b.unbindService(this.i);
                this.f = null;
            } catch (Throwable unused) {
            }
        }
        this.f = null;
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Iterator<a> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Iterator<a> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public IMetricaService d() {
        return this.f;
    }

    public boolean e() {
        return this.f != null;
    }

    synchronized void f() {
        this.c.a(this.h);
    }

    public void g() {
        a(this.c);
    }

    public synchronized void b() {
        if (this.f == null) {
            try {
                this.b.bindService(C1501gd.b(this.b), this.i, 1);
            } catch (Throwable unused) {
            }
        }
    }

    public void c() {
        synchronized (this.g) {
            this.d = true;
        }
        f();
    }

    void a(Gy gy) {
        synchronized (this.g) {
            gy.a(this.h);
            if (!this.d) {
                gy.a(this.h, a);
            }
        }
    }

    public void a(a aVar) {
        this.e.add(aVar);
    }

    public void a() {
        this.d = false;
        g();
    }
}
