package com.yandex.metrica.impl.ob;

import android.app.ActivityManager;
import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Aa {
    private static final Long a = Long.valueOf(TimeUnit.SECONDS.toMillis(5));
    private final Context b;
    private final ActivityManager c;
    private final Gy d;
    private volatile boolean e;
    private final Set<a> f;
    private final Runnable g;

    interface a {
        void a(boolean z);
    }

    public Aa(Context context, Gy gy) {
        this(context, (ActivityManager) context.getSystemService("activity"), gy);
    }

    private boolean c() {
        List list = (List) C1818sd.a(new C1997za(this), this.c, "getRunningServices", "ActivityManager");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (a((ActivityManager.RunningServiceInfo) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void d() {
        Iterator<a> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(this.e);
        }
    }

    private void e() {
        this.d.a(this.g, a.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        g();
        e();
    }

    private void g() {
        boolean zC = c();
        if (this.e != zC) {
            this.e = zC;
            d();
        }
    }

    public void b() {
        f();
    }

    public void a() {
        this.d.a(this.g);
    }

    public void b(a aVar) {
        this.f.remove(aVar);
    }

    Aa(Context context, ActivityManager activityManager, Gy gy) {
        this.f = new CopyOnWriteArraySet();
        this.g = new RunnableC1971ya(this);
        this.b = context;
        this.c = activityManager;
        this.d = gy;
    }

    public boolean a(a aVar) {
        if (aVar != null) {
            this.f.add(aVar);
        }
        return this.e;
    }

    private boolean a(ActivityManager.RunningServiceInfo runningServiceInfo) {
        return this.b.getPackageName().equals(runningServiceInfo.service.getPackageName()) && runningServiceInfo.foreground;
    }
}
