package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.able.Cancelable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public enum AsyncRequestExecutor {
    INSTANCE;

    private static final Executor EXECUTOR;
    private static final ThreadFactory THREAD_FACTORY;

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.yodo1.nohttp.rest.AsyncRequestExecutor.1
            private final AtomicInteger mCount = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "Request #" + this.mCount.getAndIncrement());
            }
        };
        THREAD_FACTORY = threadFactory;
        EXECUTOR = Executors.newCachedThreadPool(threadFactory);
    }

    public <T> Cancelable execute(int i, Request<T> request, OnResponseListener<T> onResponseListener) {
        Work work = new Work(new Worker(request), i, onResponseListener);
        request.setCancelable(work);
        EXECUTOR.execute(work);
        return work;
    }
}
