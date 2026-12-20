package com.bytedance.sdk.adnet.core;

import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.sdk.adnet.err.VAdError;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: NetworkDispatcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class h extends Thread {
    private final BlockingQueue<Request<?>> a;
    private final com.bytedance.sdk.adnet.face.b b;
    private final com.bytedance.sdk.adnet.face.a c;
    private final com.bytedance.sdk.adnet.face.c d;
    private volatile boolean e = false;

    public h(BlockingQueue<Request<?>> blockingQueue, com.bytedance.sdk.adnet.face.b bVar, com.bytedance.sdk.adnet.face.a aVar, com.bytedance.sdk.adnet.face.c cVar) {
        this.a = blockingQueue;
        this.b = bVar;
        this.c = aVar;
        this.d = cVar;
    }

    public void a() {
        this.e = true;
        interrupt();
    }

    private void b(Request<?> request) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(request.getTrafficStatsTag());
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                o.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.a.take());
    }

    void a(Request<?> request) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        request.a(3);
        try {
            try {
                request.addMarker("network-queue-take");
                if (request.isCanceled()) {
                    request.a("network-discard-cancelled");
                    request.e();
                    request.a(4);
                    return;
                }
                b(request);
                i iVarA = this.b.a(request);
                request.setNetDuration(iVarA.f);
                request.addMarker("network-http-complete");
                if (iVarA.e && request.hasHadResponseDelivered()) {
                    request.a("not-modified");
                    request.e();
                    request.a(4);
                    return;
                }
                m<?> mVarA = request.a(iVarA);
                request.setNetDuration(iVarA.f);
                request.addMarker("network-parse-complete");
                if (request.shouldCache() && mVarA.b != null) {
                    this.c.a(request.getCacheKey(), mVarA.b);
                    request.addMarker("network-cache-written");
                }
                request.markDelivered();
                this.d.a(request, mVarA);
                request.b(mVarA);
                request.a(4);
            } catch (Throwable th) {
                request.a(4);
                throw th;
            }
        } catch (VAdError e) {
            e.setNetworkTimeMs(SystemClock.elapsedRealtime() - jElapsedRealtime);
            a(request, e);
            request.e();
        } catch (Exception e2) {
            o.a(e2, "Unhandled exception %s", e2.toString());
            VAdError vAdError = new VAdError(e2, 608);
            vAdError.setNetworkTimeMs(SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.d.a(request, vAdError);
            request.e();
        } catch (Throwable th2) {
            o.a(th2, "NetworkDispatcher Unhandled throwable %s", th2.toString());
            VAdError vAdError2 = new VAdError(th2, 608);
            vAdError2.setNetworkTimeMs(SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.d.a(request, vAdError2);
            request.e();
        }
    }

    private void a(Request<?> request, VAdError vAdError) {
        this.d.a(request, request.a(vAdError));
    }
}
