package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;

/* JADX INFO: compiled from: BannerAdUnit.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class u extends r implements Application.ActivityLifecycleCallbacks {
    private static final String x = u.class.getSimpleName();
    private boolean y;
    private int z;

    @Override // com.inmobi.media.i
    public void b() {
    }

    @Override // com.inmobi.media.i
    public void b(n nVar) {
    }

    @Override // com.inmobi.media.r
    public String k() {
        return "banner";
    }

    @Override // com.inmobi.media.r
    protected final byte l() {
        return (byte) 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    static /* synthetic */ int a(u uVar) {
        int i = uVar.z;
        uVar.z = i + 1;
        return i;
    }

    static /* synthetic */ int b(u uVar) {
        int i = uVar.z - 1;
        uVar.z = i;
        return i;
    }

    public u(Context context, ao aoVar, r.a aVar) {
        super(context, aoVar, aVar);
        this.y = false;
        this.z = 0;
        aoVar.e();
        a(context, aoVar, aVar);
    }

    @Override // com.inmobi.media.r
    final boolean x() {
        try {
            CustomTabsClient.class.getName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public void b(boolean z) {
        if (z) {
            ha.a((byte) 2, "InMobi", "Initiating Banner refresh for placement id: " + i().toString());
        }
        this.y = z;
        y();
    }

    public boolean Y() {
        return j() == 7;
    }

    @Override // com.inmobi.media.r
    public n t() {
        n nVarT = super.t();
        if (i().f() && nVarT != null) {
            nVarT.a();
        }
        return nVarT;
    }

    public void c(String str) {
        i().a(str);
    }

    @Override // com.inmobi.media.r
    protected final Map<String, String> m() {
        Map<String, String> mapM = super.m();
        mapM.put("u-rt", this.y ? "1" : "0");
        mapM.put("mk-ad-slot", i().l());
        return mapM;
    }

    @Override // com.inmobi.media.r
    final void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        r.a aVarP;
        super.a(z, inMobiAdRequestStatus);
        ha.a((byte) 2, "InMobi", "Banner ad fetch successful for placement id: " + i().toString());
        if (j() != 2 || (aVarP = p()) == null) {
            return;
        }
        b(aVarP);
    }

    @Override // com.inmobi.media.r
    public void S() {
        F();
        try {
            if (R()) {
                return;
            }
            T();
            this.i.post(new Runnable() { // from class: com.inmobi.media.u.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (u.this.v) {
                        u.this.t = System.currentTimeMillis();
                        for (int i = 0; i < u.this.p.b().size(); i++) {
                            u.this.u.add(Integer.valueOf(i));
                        }
                    }
                    u.this.a(true);
                }
            });
        } catch (IllegalStateException unused) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (byte) 48);
        }
    }

    @Override // com.inmobi.media.r
    protected void h(n nVar) {
        super.h(nVar);
        if (this.v && this.d.indexOf(nVar) > 0 && j() == 6) {
            f((byte) 2);
            this.d.get(this.s).a(true);
            return;
        }
        if (j() == 2) {
            f((byte) 2);
            this.b = (byte) 4;
            I();
            ha.a((byte) 2, "InMobi", "Successfully loaded Banner ad markup in the WebView for placement id: " + i().toString());
            r.a aVarP = p();
            if (aVarP != null) {
                c(aVarP);
            }
            B();
            if (U()) {
                return;
            }
            f();
        }
    }

    @Override // com.inmobi.media.r
    protected void i(n nVar) {
        super.i(nVar);
        if (this.v) {
            int iIndexOf = this.d.indexOf(nVar);
            d(iIndexOf);
            if (iIndexOf > 0 && j() == 6) {
                f((byte) 2);
                this.d.get(this.s).a(false);
            }
        }
        if (j() == 2) {
            f((byte) 2);
            this.b = (byte) 3;
            ha.a((byte) 2, "InMobi", "Failed to load the Banner markup in the WebView for placement id: " + i().toString());
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 43);
        }
    }

    @Override // com.inmobi.media.r, com.inmobi.media.p
    public void f(n nVar) {
        super.f(nVar);
        this.i.post(new Runnable() { // from class: com.inmobi.media.u.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (u.this.j() == 4) {
                        u.this.b = (byte) 6;
                    }
                } catch (Exception unused) {
                    ha.a((byte) 1, "InMobi", "Unable to load ad; SDK encountered an internal error");
                    String unused2 = u.x;
                }
            }
        });
    }

    @Override // com.inmobi.media.p
    public synchronized void a_(n nVar) {
        super.a_(nVar);
        this.i.post(new Runnable() { // from class: com.inmobi.media.u.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (u.this.j() == 6) {
                        u.a(u.this);
                        u.this.b = (byte) 7;
                        ha.a((byte) 2, "InMobi", "Successfully displayed banner ad for placement Id : " + u.this.i().toString());
                        r.a aVarP = u.this.p();
                        if (aVarP != null) {
                            u.this.d(aVarP);
                            return;
                        }
                        return;
                    }
                    if (u.this.j() == 7) {
                        u.a(u.this);
                    }
                } catch (Exception unused) {
                    ha.a((byte) 1, "InMobi", "Unable to display ad; SDK encountered an internal error");
                    String unused2 = u.x;
                }
            }
        });
    }

    @Override // com.inmobi.media.p
    public synchronized void b_(n nVar) {
        super.b_(nVar);
        this.i.post(new Runnable() { // from class: com.inmobi.media.u.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (u.this.j() == 7 && u.b(u.this) == 0) {
                        u.this.b = (byte) 6;
                        if (u.this.p() != null) {
                            u.this.p().c();
                        }
                    }
                } catch (Exception unused) {
                    ha.a((byte) 1, "InMobi", "Unable to dismiss ad; SDK encountered an internal error");
                    String unused2 = u.x;
                }
            }
        });
    }

    public void Z() {
        h hVarS;
        dd viewableAd;
        byte bJ = j();
        if ((bJ != 4 && bJ != 6 && bJ != 7) || (hVarS = s()) == null || (viewableAd = hVarS.getViewableAd()) == null) {
            return;
        }
        viewableAd.a(h(), (byte) 1);
    }

    public void aa() {
        h hVarS;
        dd viewableAd;
        byte bJ = j();
        if ((bJ != 4 && bJ != 6 && bJ != 7) || (hVarS = s()) == null || (viewableAd = hVarS.getViewableAd()) == null) {
            return;
        }
        viewableAd.a(h(), (byte) 0);
    }

    public void ab() {
        if (h() instanceof Activity) {
            ((Activity) h()).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Context contextH = h();
        if (contextH == null || !contextH.equals(activity)) {
            return;
        }
        aa();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Context contextH = h();
        if (contextH == null || !contextH.equals(activity)) {
            return;
        }
        Z();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Context contextH = h();
        if (contextH == null || !contextH.equals(activity)) {
            return;
        }
        ((Activity) contextH).getApplication().unregisterActivityLifecycleCallbacks(this);
        D();
    }

    @Override // com.inmobi.media.r, com.inmobi.media.p
    public void g() {
        super.g();
        this.q = true;
        this.i.post(new Runnable() { // from class: com.inmobi.media.u.5
            @Override // java.lang.Runnable
            public final void run() {
                h hVarS = u.this.s();
                if (hVarS != null) {
                    hVarS.destroy();
                }
            }
        });
    }

    public void ac() {
        Context contextH = h();
        if (contextH != null) {
            gu.a(contextH, this);
        }
    }

    @Override // com.inmobi.media.i
    public void a(int i, n nVar) {
        if (!this.u.contains(Integer.valueOf(i)) || i <= this.d.indexOf(nVar)) {
            this.d.get(this.d.indexOf(nVar)).a(false);
        } else {
            this.r = i;
            this.i.post(new Runnable() { // from class: com.inmobi.media.u.6
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.a(true);
                }
            });
        }
    }

    @Override // com.inmobi.media.r
    final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        super.a(inMobiAdRequestStatus);
        if (!this.v || this.r <= 0) {
            return;
        }
        this.d.get(this.s).a(false);
        this.i.post(new Runnable() { // from class: com.inmobi.media.u.8
            @Override // java.lang.Runnable
            public final void run() {
                u uVar = u.this;
                uVar.d(uVar.r);
            }
        });
    }

    @Override // com.inmobi.media.r
    public void y() {
        boolean z = false;
        if (x()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (byte) 39);
        } else if (1 == j() || 2 == j()) {
            ha.a((byte) 1, x, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            b((byte) 53);
        } else if (7 == j()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, Ascii.SI);
            ha.a((byte) 1, "InMobi", ah.a + i().e());
        } else {
            ha.a((byte) 2, "InMobi", "Fetching a Banner ad for placement id: " + i().toString());
            this.l = false;
            z = true;
        }
        if (z) {
            super.y();
        }
    }

    @Override // com.inmobi.media.r, com.inmobi.media.i
    public void b(final int i, final n nVar) {
        if (!this.v) {
            this.d.get(this.d.indexOf(nVar)).d(false);
            return;
        }
        if (!this.u.contains(Integer.valueOf(i)) || i <= this.d.indexOf(nVar) || this.d.get(i) == null || !this.d.get(i).y) {
            this.d.get(this.d.indexOf(nVar)).d(false);
        } else {
            super.b(i, nVar);
            this.i.post(new Runnable() { // from class: com.inmobi.media.u.7
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        r.a aVarP = u.this.p();
                        if (aVarP != null) {
                            aVarP.a(i, u.this.d.indexOf(nVar), nVar);
                        }
                    } catch (Exception unused) {
                        u uVar = u.this;
                        uVar.a(i, false, uVar.d.indexOf(nVar));
                    }
                }
            });
        }
    }
}
