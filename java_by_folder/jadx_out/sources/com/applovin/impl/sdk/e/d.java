package com.applovin.impl.sdk.e;

import android.net.Uri;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d extends c {
    private final com.applovin.impl.sdk.a.a c;
    private boolean d;
    private boolean e;

    public d(com.applovin.impl.sdk.a.a aVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", aVar, kVar, appLovinAdLoadListener);
        this.c = aVar;
    }

    private void j() {
        a("Caching HTML resources...");
        this.c.a(a(this.c.c(), this.c.J(), this.c));
        this.c.a(true);
        a("Finish caching non-video resources for ad #" + this.c.getAdIdNumber());
        this.b.z().a(e(), "Ad updated with cachedHTML = " + this.c.c());
    }

    private void k() {
        Uri uriE;
        if (b() || (uriE = e(this.c.i())) == null) {
            return;
        }
        if (this.c.aN()) {
            this.c.a(this.c.c().replaceFirst(this.c.e(), uriE.toString()));
            a("Replaced video URL with cached video URI in HTML for web video ad");
        }
        this.c.g();
        this.c.a(uriE);
    }

    @Override // com.applovin.impl.sdk.e.c, com.applovin.impl.mediation.h.a
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.mediation.a.a aVar) {
        super.a(aVar);
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void b(boolean z) {
        this.e = z;
    }

    @Override // com.applovin.impl.sdk.e.c, java.lang.Runnable
    public void run() {
        super.run();
        boolean zF = this.c.f();
        boolean z = this.e;
        if (zF || z) {
            a("Begin caching for streaming ad #" + this.c.getAdIdNumber() + "...");
            c();
            if (zF) {
                if (this.d) {
                    i();
                }
                j();
                if (!this.d) {
                    i();
                }
                k();
            } else {
                i();
                j();
            }
        } else {
            a("Begin processing for non-streaming ad #" + this.c.getAdIdNumber() + "...");
            c();
            j();
            k();
            i();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c.getCreatedAtMillis();
        com.applovin.impl.sdk.d.d.a(this.c, this.b);
        com.applovin.impl.sdk.d.d.a(jCurrentTimeMillis, this.c, this.b);
        a(this.c);
        a();
    }
}
