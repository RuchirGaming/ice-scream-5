package com.yandex.metrica.impl.ob;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface Gy extends Iy, Executor {
    void a(Runnable runnable);

    void a(Runnable runnable, long j);

    void a(Runnable runnable, long j, TimeUnit timeUnit);

    void execute(Runnable runnable);

    <T> Future<T> submit(Callable<T> callable);
}
