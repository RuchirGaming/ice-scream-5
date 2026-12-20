package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class q {
    private final k a;
    private long c;
    private long f;
    private Object g;
    private final AtomicBoolean b = new AtomicBoolean();
    private final Object d = new Object();
    private final AtomicBoolean e = new AtomicBoolean();

    q(k kVar) {
        this.a = kVar;
    }

    public void a(final Object obj) {
        this.a.aj().a(obj);
        if (!com.applovin.impl.mediation.c.c.a(obj) && this.b.compareAndSet(false, true)) {
            this.g = obj;
            this.c = System.currentTimeMillis();
            this.a.z().b("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.c);
            this.a.ai().sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            final long jLongValue = ((Long) this.a.a(com.applovin.impl.sdk.c.b.bV)).longValue();
            if (jLongValue >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.q.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (q.this.b.get() && System.currentTimeMillis() - q.this.c >= jLongValue) {
                            q.this.a.z().b("FullScreenAdTracker", "Resetting \"display\" state...");
                            q.this.b(obj);
                        }
                    }
                }, jLongValue);
            }
        }
    }

    public void a(boolean z) {
        synchronized (this.d) {
            this.e.set(z);
            if (z) {
                this.f = System.currentTimeMillis();
                this.a.z().b("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f);
                final long jLongValue = ((Long) this.a.a(com.applovin.impl.sdk.c.b.bU)).longValue();
                if (jLongValue >= 0) {
                    AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.q.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (q.this.a() && System.currentTimeMillis() - q.this.f >= jLongValue) {
                                q.this.a.z().b("FullScreenAdTracker", "Resetting \"pending display\" state...");
                                q.this.e.set(false);
                            }
                        }
                    }, jLongValue);
                }
            } else {
                this.f = 0L;
                this.a.z().b("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
            }
        }
    }

    public boolean a() {
        return this.e.get();
    }

    public void b(Object obj) {
        this.a.aj().b(obj);
        if (!com.applovin.impl.mediation.c.c.a(obj) && this.b.compareAndSet(true, false)) {
            this.g = null;
            this.a.z().b("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            this.a.ai().sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public boolean b() {
        return this.b.get();
    }

    public Object c() {
        return this.g;
    }
}
