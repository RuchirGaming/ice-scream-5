package com.bytedance.sdk.openadsdk.l;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.q;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ADThreadPoolExecutor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class a extends ThreadPoolExecutor {
    private String a;

    public a(String str, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof g) {
            super.execute(new b((g) runnable, this));
        } else {
            super.execute(new b(new g("unknown") { // from class: com.bytedance.sdk.openadsdk.l.a.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (!e.e() || TextUtils.isEmpty(this.a) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.a;
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != 107332) {
            if (iHashCode == 2993840 && str.equals("aidl")) {
                b = 0;
            }
        } else if (str.equals("log")) {
            b = 1;
        }
        if (b == 0) {
            if (queue.size() < 4 || getCorePoolSize() == 4) {
                return;
            }
            try {
                setMaximumPoolSize(e.a + 4);
                setCorePoolSize(4);
                q.a("ADThreadPoolExecutor", "execute: increase poolType =  ", this.a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
                return;
            } catch (Exception e) {
                q.c("ADThreadPoolExecutor", e.getMessage());
                return;
            }
        }
        if (b == 1 && queue.size() >= 4 && getCorePoolSize() != 4) {
            setMaximumPoolSize(e.a + 4);
            setCorePoolSize(4);
            q.a("ADThreadPoolExecutor", "execute: increase poolType =  ", this.a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (!e.e() || TextUtils.isEmpty(this.a) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.a;
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != 107332) {
            if (iHashCode == 2993840 && str.equals("aidl")) {
                b = 0;
            }
        } else if (str.equals("log")) {
            b = 1;
        }
        if (b == 0) {
            if (queue.size() >= 4 || getCorePoolSize() == 0) {
                return;
            }
            try {
                setCorePoolSize(0);
                setMaximumPoolSize(4);
                q.a("ADThreadPoolExecutor", "afterExecute: reduce ", this.a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
                return;
            } catch (Exception e) {
                q.c("ADThreadPoolExecutor", e.getMessage());
                return;
            }
        }
        if (b == 1 && queue.size() >= 4 && getCorePoolSize() != 2) {
            setCorePoolSize(2);
            setMaximumPoolSize(4);
            q.a("ADThreadPoolExecutor", "afterExecute: reduce ", this.a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("io".equals(this.a) || "aidl".equals(this.a)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.a) || "aidl".equals(this.a)) {
            return;
        }
        super.shutdown();
    }

    public String a() {
        return this.a;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.l.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ADThreadPoolExecutor.java */
    public static class C0074a {
        private RejectedExecutionHandler h;
        private String a = "io";
        private int b = 1;
        private long c = 30;
        private TimeUnit d = TimeUnit.SECONDS;
        private int e = 1;
        private BlockingQueue<Runnable> f = null;
        private ThreadFactory g = null;
        private int i = 5;

        public C0074a a(String str) {
            this.a = str;
            return this;
        }

        public C0074a a(int i) {
            this.b = i;
            return this;
        }

        public C0074a a(long j) {
            this.c = j;
            return this;
        }

        public C0074a a(TimeUnit timeUnit) {
            this.d = timeUnit;
            return this;
        }

        public C0074a b(int i) {
            this.e = i;
            return this;
        }

        public C0074a a(BlockingQueue<Runnable> blockingQueue) {
            this.f = blockingQueue;
            return this;
        }

        public C0074a a(RejectedExecutionHandler rejectedExecutionHandler) {
            this.h = rejectedExecutionHandler;
            return this;
        }

        public a a() {
            if (this.g == null) {
                this.g = new h(this.i, this.a);
            }
            if (this.h == null) {
                this.h = e.f();
            }
            if (this.f == null) {
                this.f = new LinkedBlockingQueue();
            }
            return new a(this.a, this.b, this.e, this.c, this.d, this.f, this.g, this.h);
        }
    }
}
