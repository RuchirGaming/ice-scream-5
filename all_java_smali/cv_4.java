package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: VastNetworkClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class cv {
    public static final Executor d;
    private static final String e = cv.class.getSimpleName();
    private static final int g;
    private static final int h;
    private static final int i;
    private static final ThreadFactory j;
    private static final BlockingQueue<Runnable> k;
    gh a;
    WeakReference<cu> b;
    long c = 0;
    private final CountDownLatch f;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        g = iAvailableProcessors;
        h = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        i = (g * 2) + 1;
        j = new ThreadFactory() { // from class: com.inmobi.media.cv.1
            private final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "VastNetworkTask #" + this.a.getAndIncrement());
            }
        };
        k = new LinkedBlockingQueue(128);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(h, i, 30L, TimeUnit.SECONDS, k, j);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        d = threadPoolExecutor;
    }

    public cv(cu cuVar, int i2, CountDownLatch countDownLatch) {
        gh ghVar = new gh("GET", cuVar.a);
        this.a = ghVar;
        ghVar.q = false;
        this.a.w = false;
        this.a.m = i2;
        this.b = new WeakReference<>(cuVar);
        this.f = countDownLatch;
    }

    final void a() {
        CountDownLatch countDownLatch = this.f;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void a(gi giVar) {
        try {
            ic.a().a(this.a.h());
            ic.a().b(giVar.d());
        } catch (Exception unused) {
        } finally {
            a();
        }
    }
}
