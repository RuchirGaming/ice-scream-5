package com.applovin.impl.adview.activity.b;

import android.graphics.PointF;
import android.net.Uri;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.a.h;
import com.applovin.impl.a.i;
import com.applovin.impl.a.j;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d extends f {
    private final com.applovin.impl.a.a w;
    private final Set<com.applovin.impl.a.g> x;

    public d(com.applovin.impl.sdk.a.g gVar, AppLovinFullscreenActivity appLovinFullscreenActivity, k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(gVar, appLovinFullscreenActivity, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.x = new HashSet();
        com.applovin.impl.a.a aVar = (com.applovin.impl.a.a) gVar;
        this.w = aVar;
        this.x.addAll(aVar.a(com.applovin.impl.a.a.c.VIDEO, h.a));
        a(com.applovin.impl.a.a.c.IMPRESSION);
        a(com.applovin.impl.a.a.c.VIDEO, Tracker.Events.CREATIVE_VIEW);
    }

    private void a(com.applovin.impl.a.a.c cVar) {
        a(cVar, com.applovin.impl.a.d.UNSPECIFIED);
    }

    private void a(com.applovin.impl.a.a.c cVar, com.applovin.impl.a.d dVar) {
        a(cVar, "", dVar);
    }

    private void a(com.applovin.impl.a.a.c cVar, String str) {
        a(cVar, str, com.applovin.impl.a.d.UNSPECIFIED);
    }

    private void a(com.applovin.impl.a.a.c cVar, String str, com.applovin.impl.a.d dVar) {
        a(this.w.a(cVar, str), dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Set<com.applovin.impl.a.g> set) {
        a(set, com.applovin.impl.a.d.UNSPECIFIED);
    }

    private void a(Set<com.applovin.impl.a.g> set, com.applovin.impl.a.d dVar) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.r.getCurrentPosition());
        com.applovin.impl.a.k kVarM = this.w.m();
        Uri uriA = kVarM != null ? kVarM.a() : null;
        this.c.b("InterActivityV2", "Firing " + set.size() + " tracker(s): " + set);
        i.a(set, seconds, uriA, dVar, this.b);
    }

    private void y() {
        if (!p() || this.x.isEmpty()) {
            return;
        }
        this.c.d("InterActivityV2", "Firing " + this.x.size() + " un-fired video progress trackers when video was completed.");
        a(this.x);
    }

    @Override // com.applovin.impl.adview.activity.b.f
    public void a(PointF pointF) {
        a(com.applovin.impl.a.a.c.VIDEO_CLICK);
        super.a(pointF);
    }

    @Override // com.applovin.impl.adview.activity.b.f
    protected void c() {
        this.s.c();
        super.c();
    }

    @Override // com.applovin.impl.adview.activity.b.f
    public void c(String str) {
        a(com.applovin.impl.a.a.c.ERROR, com.applovin.impl.a.d.MEDIA_FILE_ERROR);
        super.c(str);
    }

    @Override // com.applovin.impl.adview.activity.b.f, com.applovin.impl.adview.activity.b.a
    public void d() {
        super.d();
        this.s.a("PROGRESS_TRACKING", ((Long) this.b.a(com.applovin.impl.sdk.c.b.ef)).longValue(), new com.applovin.impl.adview.k.a() { // from class: com.applovin.impl.adview.activity.b.d.1
            @Override // com.applovin.impl.adview.k.a
            public void a() {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(d.this.u - ((long) (d.this.r.getDuration() - d.this.r.getCurrentPosition())));
                HashSet hashSet = new HashSet();
                for (com.applovin.impl.a.g gVar : new HashSet(d.this.x)) {
                    if (gVar.a(seconds, d.this.x())) {
                        hashSet.add(gVar);
                        d.this.x.remove(gVar);
                    }
                }
                d.this.a(hashSet);
            }

            @Override // com.applovin.impl.adview.k.a
            public boolean b() {
                return !d.this.v;
            }
        });
    }

    @Override // com.applovin.impl.adview.activity.b.a
    public void e() {
        super.e();
        a(this.v ? com.applovin.impl.a.a.c.COMPANION : com.applovin.impl.a.a.c.VIDEO, Tracker.Events.CREATIVE_RESUME);
    }

    @Override // com.applovin.impl.adview.activity.b.a
    public void f() {
        super.f();
        a(this.v ? com.applovin.impl.a.a.c.COMPANION : com.applovin.impl.a.a.c.VIDEO, Tracker.Events.CREATIVE_PAUSE);
    }

    @Override // com.applovin.impl.adview.activity.b.f, com.applovin.impl.adview.activity.b.a
    public void g() {
        a(com.applovin.impl.a.a.c.VIDEO, "close");
        a(com.applovin.impl.a.a.c.COMPANION, "close");
        super.g();
    }

    @Override // com.applovin.impl.adview.activity.b.f, com.applovin.impl.adview.activity.b.a
    protected void s() {
        long jAc;
        int iU;
        long millis = 0;
        if (this.w.ac() >= 0 || this.w.ad() >= 0) {
            long jAc2 = this.w.ac();
            com.applovin.impl.a.a aVar = this.w;
            if (jAc2 >= 0) {
                jAc = aVar.ac();
            } else {
                j jVarL = aVar.l();
                if (jVarL != null && jVarL.b() > 0) {
                    millis = 0 + TimeUnit.SECONDS.toMillis(jVarL.b());
                } else if (this.u > 0) {
                    millis = 0 + this.u;
                }
                if (aVar.ae() && (iU = (int) aVar.u()) > 0) {
                    millis += TimeUnit.SECONDS.toMillis(iU);
                }
                double d = millis;
                double dAd = this.w.ad();
                Double.isNaN(dAd);
                Double.isNaN(d);
                jAc = (long) (d * (dAd / 100.0d));
            }
            a(jAc);
        }
    }

    @Override // com.applovin.impl.adview.activity.b.f
    public void u() {
        a(com.applovin.impl.a.a.c.VIDEO, Tracker.Events.CREATIVE_SKIP);
        super.u();
    }

    @Override // com.applovin.impl.adview.activity.b.f
    public void v() {
        super.v();
        a(com.applovin.impl.a.a.c.VIDEO, this.t ? "mute" : "unmute");
    }

    @Override // com.applovin.impl.adview.activity.b.f
    public void w() {
        y();
        if (!i.c(this.w)) {
            this.c.b("InterActivityV2", "VAST ad does not have valid companion ad - dismissing...");
            g();
        } else {
            if (this.v) {
                return;
            }
            a(com.applovin.impl.a.a.c.COMPANION, Tracker.Events.CREATIVE_VIEW);
            super.w();
        }
    }
}
