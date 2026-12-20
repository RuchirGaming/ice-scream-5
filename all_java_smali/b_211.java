package com.applovin.impl.adview.activity.b;

import android.os.SystemClock;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends a {
    private final com.applovin.impl.adview.activity.a.b r;
    private com.applovin.impl.sdk.utils.d s;
    private long t;
    private AtomicBoolean u;

    public b(com.applovin.impl.sdk.a.g gVar, AppLovinFullscreenActivity appLovinFullscreenActivity, k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(gVar, appLovinFullscreenActivity, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.r = new com.applovin.impl.adview.activity.a.b(this.a, this.d, this.b);
        this.u = new AtomicBoolean();
    }

    private long c() {
        if (!(this.a instanceof com.applovin.impl.sdk.a.a)) {
            return 0L;
        }
        float fL = ((com.applovin.impl.sdk.a.a) this.a).l();
        if (fL <= 0.0f) {
            fL = this.a.u();
        }
        double dSecondsToMillisLong = Utils.secondsToMillisLong(fL);
        double dQ = this.a.Q();
        Double.isNaN(dQ);
        Double.isNaN(dSecondsToMillisLong);
        return (long) (dSecondsToMillisLong * (dQ / 100.0d));
    }

    @Override // com.applovin.impl.sdk.b.b.a
    public void a() {
    }

    @Override // com.applovin.impl.sdk.b.b.a
    public void b() {
    }

    @Override // com.applovin.impl.adview.activity.b.a
    public void d() {
        this.r.a(this.g, this.f);
        a(false);
        this.f.renderAd(this.a);
        a("javascript:al_onPoststitialShow();", this.a.R());
        if (r()) {
            long jC = c();
            this.t = jC;
            if (jC > 0) {
                this.c.b("InterActivityV2", "Scheduling timer for ad fully watched in " + this.t + "ms...");
                this.s = com.applovin.impl.sdk.utils.d.a(this.t, this.b, new Runnable() { // from class: com.applovin.impl.adview.activity.b.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.c.b("InterActivityV2", "Marking ad as fully watched");
                        b.this.u.set(true);
                    }
                });
            }
        }
        if (this.g != null) {
            if (this.a.u() >= 0) {
                a(this.g, this.a.u(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.i = SystemClock.elapsedRealtime();
                    }
                });
            } else {
                this.g.setVisibility(0);
            }
        }
        s();
        super.b(t());
    }

    @Override // com.applovin.impl.adview.activity.b.a
    public void g() {
        l();
        com.applovin.impl.sdk.utils.d dVar = this.s;
        if (dVar != null) {
            dVar.a();
            this.s = null;
        }
        super.g();
    }

    @Override // com.applovin.impl.adview.activity.b.a
    protected void l() {
        com.applovin.impl.sdk.utils.d dVar;
        boolean zP = p();
        int iMin = 100;
        if (r()) {
            if (!zP && (dVar = this.s) != null) {
                double dB = this.t - dVar.b();
                double d = this.t;
                Double.isNaN(dB);
                Double.isNaN(d);
                iMin = (int) Math.min(100.0d, (dB / d) * 100.0d);
            }
            this.c.b("InterActivityV2", "Ad engaged at " + iMin + "%");
        }
        super.a(iMin, false, zP, -2L);
    }

    @Override // com.applovin.impl.adview.activity.b.a
    protected boolean p() {
        if (r()) {
            return this.u.get();
        }
        return true;
    }

    @Override // com.applovin.impl.adview.activity.b.a
    protected boolean q() {
        return false;
    }

    @Override // com.applovin.impl.adview.activity.b.a
    protected void s() {
        long jAc;
        long millis;
        long j = 0;
        if (this.a.ac() >= 0 || this.a.ad() >= 0) {
            long jAc2 = this.a.ac();
            com.applovin.impl.sdk.a.g gVar = this.a;
            if (jAc2 >= 0) {
                jAc = gVar.ac();
            } else {
                if (gVar.ae()) {
                    int iL = (int) ((com.applovin.impl.sdk.a.a) this.a).l();
                    if (iL > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iL);
                    } else {
                        int iU = (int) this.a.u();
                        if (iU > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iU);
                        }
                    }
                    j = 0 + millis;
                }
                double d = j;
                double dAd = this.a.ad();
                Double.isNaN(dAd);
                Double.isNaN(d);
                jAc = (long) (d * (dAd / 100.0d));
            }
            a(jAc);
        }
    }
}
