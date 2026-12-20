package com.bytedance.sdk.adnet.core;

import android.os.Process;
import com.bytedance.sdk.adnet.err.VAdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: CacheDispatcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class d extends Thread {
    private static final boolean a = o.a;
    private final BlockingQueue<Request<?>> b;
    private final BlockingQueue<Request<?>> c;
    private final com.bytedance.sdk.adnet.face.a d;
    private final com.bytedance.sdk.adnet.face.c e;
    private volatile boolean f = false;
    private final a g = new a(this);

    public d(BlockingQueue<Request<?>> blockingQueue, BlockingQueue<Request<?>> blockingQueue2, com.bytedance.sdk.adnet.face.a aVar, com.bytedance.sdk.adnet.face.c cVar) {
        this.b = blockingQueue;
        this.c = blockingQueue2;
        this.d = aVar;
        this.e = cVar;
    }

    public void a() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (a) {
            o.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.d.a();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                o.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.b.take());
    }

    void a(final Request<?> request) throws InterruptedException {
        request.addMarker("cache-queue-take");
        request.a(1);
        try {
            if (request.isCanceled()) {
                request.a("cache-discard-canceled");
                request.a(2);
                return;
            }
            com.bytedance.sdk.adnet.face.a.C0052a c0052aA = this.d.a(request.getCacheKey());
            if (c0052aA == null) {
                request.addMarker("cache-miss");
                if (!this.g.b(request)) {
                    this.c.put(request);
                }
                request.a(2);
                return;
            }
            if (c0052aA.a()) {
                request.addMarker("cache-hit-expired");
                request.setCacheEntry(c0052aA);
                if (!this.g.b(request)) {
                    this.c.put(request);
                }
                request.a(2);
                return;
            }
            request.addMarker("cache-hit");
            m<?> mVarA = request.a(new i(c0052aA.b, c0052aA.h));
            request.addMarker("cache-hit-parsed");
            if (c0052aA.b()) {
                request.addMarker("cache-hit-refresh-needed");
                request.setCacheEntry(c0052aA);
                mVarA.d = true;
                if (this.g.b(request)) {
                    this.e.a(request, mVarA);
                } else {
                    this.e.a(request, mVarA, new Runnable() { // from class: com.bytedance.sdk.adnet.core.d.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                d.this.c.put(request);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    });
                }
            } else {
                this.e.a(request, mVarA);
            }
        } catch (Throwable th) {
            try {
                o.a(th, "CacheDispatcher Unhandled Throwable %s", th.toString());
                this.e.a(request, new VAdError(th, 607));
            } finally {
                request.a(2);
            }
        }
    }

    /* JADX INFO: compiled from: CacheDispatcher.java */
    private static class a implements Request.a {
        private final Map<String, List<Request<?>>> a = new HashMap();
        private final d b;

        a(d dVar) {
            this.b = dVar;
        }

        @Override // com.bytedance.sdk.adnet.core.Request.a
        public void a(Request<?> request, m<?> mVar) {
            List<Request<?>> listRemove;
            if (mVar.b == null || mVar.b.a()) {
                a(request);
                return;
            }
            String cacheKey = request.getCacheKey();
            synchronized (this) {
                listRemove = this.a.remove(cacheKey);
            }
            if (listRemove != null) {
                if (o.a) {
                    o.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
                }
                Iterator<Request<?>> it = listRemove.iterator();
                while (it.hasNext()) {
                    this.b.e.a(it.next(), mVar);
                }
            }
        }

        @Override // com.bytedance.sdk.adnet.core.Request.a
        public synchronized void a(Request<?> request) {
            String cacheKey = request.getCacheKey();
            List<Request<?>> listRemove = this.a.remove(cacheKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (o.a) {
                    o.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
                }
                Request<?> requestRemove = listRemove.remove(0);
                this.a.put(cacheKey, listRemove);
                requestRemove.a(this);
                try {
                    this.b.c.put(requestRemove);
                } catch (InterruptedException e) {
                    o.c("Couldn't add request to queue. %s", e.toString());
                    Thread.currentThread().interrupt();
                    this.b.a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean b(Request<?> request) {
            String cacheKey = request.getCacheKey();
            if (this.a.containsKey(cacheKey)) {
                List<Request<?>> arrayList = this.a.get(cacheKey);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                request.addMarker("waiting-for-response");
                arrayList.add(request);
                this.a.put(cacheKey, arrayList);
                if (o.a) {
                    o.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
                }
                return true;
            }
            this.a.put(cacheKey, null);
            request.a(this);
            if (o.a) {
                o.b("new request, sending to network %s", cacheKey);
            }
            return false;
        }
    }
}
