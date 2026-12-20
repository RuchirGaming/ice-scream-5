package com.yandex.metrica.impl.ob;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fy implements Hy {
    private final Looper a;
    private final Handler b;
    private final Jy c;

    public Fy(String str) {
        this(a(str));
    }

    @Override // com.yandex.metrica.impl.ob.Gy
    public void a(Runnable runnable, long j) {
        a(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.yandex.metrica.impl.ob.Gy, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.b.post(runnable);
    }

    @Override // com.yandex.metrica.impl.ob.Hy
    public Handler getHandler() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.Hy
    public Looper getLooper() {
        return this.a;
    }

    @Override // com.yandex.metrica.impl.ob.Iy
    public boolean isRunning() {
        return this.c.isRunning();
    }

    @Override // com.yandex.metrica.impl.ob.Gy
    public <T> Future<T> submit(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        execute(futureTask);
        return futureTask;
    }

    Fy(Jy jy) {
        this(jy, jy.getLooper(), new Handler(jy.getLooper()));
    }

    @Override // com.yandex.metrica.impl.ob.Gy
    public void a(Runnable runnable, long j, TimeUnit timeUnit) {
        this.b.postDelayed(runnable, timeUnit.toMillis(j));
    }

    public Fy(Jy jy, Looper looper, Handler handler) {
        this.c = jy;
        this.a = looper;
        this.b = handler;
    }

    @Override // com.yandex.metrica.impl.ob.Gy
    public void a(Runnable runnable) {
        this.b.removeCallbacks(runnable);
    }

    private static Jy a(String str) {
        Jy jyA = new Ly(str).a();
        jyA.start();
        return jyA;
    }
}
