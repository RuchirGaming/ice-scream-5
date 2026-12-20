package com.fyber.inneractive.sdk.h;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.fyber.inneractive.sdk.util.IAlog;
import java.net.UnknownHostException;
import java.util.Comparator;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class t implements s {
    private static final ThreadFactory g = new ThreadFactory() { // from class: com.fyber.inneractive.sdk.h.t.1
        private final AtomicInteger a = new AtomicInteger(100);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format(Locale.ENGLISH, "FyberMarketplace-Network-%02d", Integer.valueOf(this.a.getAndIncrement())));
        }
    };
    private final a e = new a(0);
    BlockingQueue<y<?>> a = new PriorityBlockingQueue(100, this.e);
    public volatile boolean b = false;
    private final Handler f = new Handler(Looper.getMainLooper());
    public final ThreadPoolExecutor c = new ThreadPoolExecutor(4, 4, 1000, TimeUnit.SECONDS, new LinkedBlockingQueue(100), g);
    public final Runnable d = new Runnable() { // from class: com.fyber.inneractive.sdk.h.t.2
        @Override // java.lang.Runnable
        public final void run() {
            t.a(t.this);
        }
    };

    @Override // com.fyber.inneractive.sdk.h.s
    public final void a(y<?> yVar) {
        this.a.offer(yVar);
        yVar.a(ai.b);
    }

    private static <T> com.fyber.inneractive.sdk.h.a<T> b(y<T> yVar) {
        try {
            if (yVar.l() || yVar.i() == null) {
                return null;
            }
            return yVar.j();
        } catch (Exception e) {
            IAlog.a("failed fetching cache data", e, new Object[0]);
            yVar.a((Object) null, e, true);
            return null;
        }
    }

    private static void c(y<?> yVar) {
        try {
            yVar.n();
        } catch (Exception unused) {
        }
        yVar.a(ai.d);
    }

    private static <T> w<T> a(y<T> yVar, g gVar) throws Exception {
        w<T> wVarA = null;
        if (gVar != null) {
            try {
                if (!yVar.l()) {
                    if (gVar.a == 200) {
                        wVarA = yVar.a(gVar.b, gVar.c, gVar.a);
                    } else if (gVar.a == 304) {
                        yVar.a((Object) null, (Exception) new d(), false);
                    } else {
                        yVar.a((Object) null, (Exception) new aj(gVar.a), false);
                    }
                }
            } catch (Exception e) {
                IAlog.a("failed parsing network request", e, new Object[0]);
                throw e;
            }
        }
        return wVarA;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    private g a(final y<?> yVar, com.fyber.inneractive.sdk.h.a<?> aVar) throws Exception {
        com.fyber.inneractive.sdk.config.a.a.e eVar;
        try {
            if (yVar.l()) {
                return null;
            }
            String str = aVar != null ? aVar.a : "";
            com.fyber.inneractive.sdk.config.a.s sVarO = yVar.o();
            if (sVarO != null && (eVar = (com.fyber.inneractive.sdk.config.a.a.e) sVarO.a(com.fyber.inneractive.sdk.config.a.a.e.class)) != null && eVar.a("should_use_is_network_connected", false) && !com.fyber.inneractive.sdk.util.k.b()) {
                throw new b("No network connection");
            }
            return yVar.a(str);
        } catch (b e) {
            e = e;
            IAlog.a("failed sending network request", e, new Object[0]);
            if (yVar.g()) {
                this.f.postDelayed(new Runnable() { // from class: com.fyber.inneractive.sdk.h.t.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        IAlog.b("retrying network request", new Object[0]);
                        t.this.a(yVar);
                    }
                }, yVar.h());
            }
            throw e;
        } catch (UnknownHostException e2) {
            e = e2;
            IAlog.a("failed sending network request", e, new Object[0]);
            if (yVar.g()) {
                this.f.postDelayed(new Runnable() { // from class: com.fyber.inneractive.sdk.h.t.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        IAlog.b("retrying network request", new Object[0]);
                        t.this.a(yVar);
                    }
                }, yVar.h());
            }
            throw e;
        } catch (Exception e3) {
            IAlog.a("failed sending network request", e3, new Object[0]);
            throw e3;
        }
    }

    private static class a implements Comparator<y> {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(y yVar, y yVar2) {
            return (yVar.m() - 1) - (yVar2.m() - 1);
        }
    }

    static /* synthetic */ void a(t tVar) {
        y<?> yVarTake;
        w<?> wVarA;
        Process.setThreadPriority(10);
        while (tVar.b) {
            try {
                yVarTake = tVar.a.take();
            } catch (InterruptedException unused) {
                if (!tVar.b) {
                    Thread.currentThread().interrupt();
                }
                yVarTake = null;
            }
            if (yVarTake != null && !yVarTake.l()) {
                yVarTake.a(ai.c);
                com.fyber.inneractive.sdk.h.a<?> aVarB = b(yVarTake);
                if (aVarB != null && aVarB.b != 0 && !yVarTake.l()) {
                    yVarTake.a(aVarB.b, (Exception) null, true);
                }
                try {
                    try {
                        g gVarA = tVar.a(yVarTake, aVarB);
                        wVarA = a(yVarTake, gVarA);
                        try {
                            if (!yVarTake.l() && yVarTake.i() != null && wVarA != null && gVarA != null && gVarA.a == 200) {
                                yVarTake.a(wVarA, yVarTake.i(), gVarA.d);
                            }
                        } catch (Exception e) {
                            try {
                                IAlog.a("Failed cache network response data", e, new Object[0]);
                            } catch (Exception e2) {
                                e = e2;
                                yVarTake.a((Object) null, e, false);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        wVarA = null;
                    }
                    c(yVarTake);
                    try {
                        if (!yVarTake.l() && wVarA != null) {
                            yVarTake.a(wVarA.a(), (Exception) null, false);
                        }
                    } catch (Exception e4) {
                        IAlog.a("failed notifying the listener request complete", e4, new Object[0]);
                        yVarTake.a((Object) null, e4, false);
                    }
                } catch (Throwable th) {
                    c(yVarTake);
                    throw th;
                }
            }
        }
    }
}
