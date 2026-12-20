package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: NativeAdUnit.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ac extends r {
    public static final String x = ac.class.getSimpleName();
    private int A;
    public WeakReference<View> y;
    public boolean z;

    @Override // com.inmobi.media.i
    public final void a(int i, n nVar) {
    }

    @Override // com.inmobi.media.i
    public final void b() {
    }

    @Override // com.inmobi.media.i
    public final void b(n nVar) {
    }

    @Override // com.inmobi.media.r
    public final String k() {
        return TapjoyConstants.TJC_PLUGIN_NATIVE;
    }

    @Override // com.inmobi.media.r
    protected final byte l() {
        return (byte) 0;
    }

    ac(Context context, ao aoVar, r.a aVar) {
        super(context, aoVar, aVar);
        this.z = false;
        this.A = 0;
        aoVar.e();
        a(context, aoVar, aVar);
    }

    @Override // com.inmobi.media.r
    public final void a(Context context) {
        super.a(context);
        b(context);
    }

    private boolean aa() {
        r.a aVarP = p();
        if (x()) {
            if (aVarP != null) {
                aVarP.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
            }
            return false;
        }
        if (1 == j() || 2 == j()) {
            ha.a((byte) 1, x, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            return false;
        }
        ha.a((byte) 2, x, "Fetching a Native ad for placement id: " + i().toString());
        if (4 == j()) {
            if (!q()) {
                if (aVarP != null) {
                    b(h());
                    b(aVarP);
                    c(aVarP);
                }
                return false;
            }
            Y();
        }
        this.l = false;
        return true;
    }

    private void b(Context context) {
        h hVarS = s();
        if (hVarS instanceof k) {
            ((k) hVarS).a(context);
        }
    }

    @Override // com.inmobi.media.r
    protected final void a(ao aoVar, boolean z) {
        super.a(aoVar, z);
        if (!z) {
            if (i().equals(aoVar)) {
                if (2 == j() || 4 == j()) {
                    this.b = (byte) 0;
                    if (p() != null) {
                        p().a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!i().equals(aoVar) || 2 != j() || p() == null || h() == null) {
            return;
        }
        if (!this.j) {
            P();
        } else {
            this.k = true;
            O();
        }
    }

    @Override // com.inmobi.media.r
    protected final void b(ap apVar) {
        if (TJAdUnitConstants.String.HTML.equals(n())) {
            a(i(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (byte) 57);
        } else {
            super.b(apVar);
        }
    }

    @Override // com.inmobi.media.r
    final void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        r.a aVarP;
        super.a(z, inMobiAdRequestStatus);
        if (j() != 2 || (aVarP = p()) == null) {
            return;
        }
        b(aVarP);
    }

    @Override // com.inmobi.media.r
    public final void S() {
        F();
        try {
            if (R()) {
                return;
            }
            T();
        } catch (IllegalStateException unused) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (byte) 48);
        }
    }

    @Override // com.inmobi.media.r, com.inmobi.media.cy
    public final void a(ai aiVar, boolean z, byte b) {
        if (!z) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, b);
            return;
        }
        try {
            try {
                super.a(aiVar, z, b);
            } catch (IllegalStateException unused) {
            }
            ai aiVarU = u();
            if (aiVarU == null) {
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (byte) 55);
                return;
            }
            if (this.h == 0) {
                if (!aiVarU.d()) {
                    j(null);
                }
            } else {
                a(aiVarU);
            }
            if (aiVarU.d()) {
                this.j = true;
                N();
            }
        } catch (Exception unused2) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, Ascii.CR);
        }
    }

    @Override // com.inmobi.media.r
    final void P() {
        this.w.a(hashCode(), new ad(this));
    }

    public final void Y() {
        try {
            super.D();
        } catch (Exception e) {
            ha.a((byte) 1, "InMobi", "Could not destroy native ad; SDK encountered unexpected error");
            fq.a().a(new gq(e));
        }
    }

    public final boolean Z() {
        return j() == 4;
    }

    @Override // com.inmobi.media.r
    protected final Map<String, String> m() {
        Map<String, String> mapM = super.m();
        mapM.put("a-parentViewWidth", String.valueOf(hj.a().a));
        mapM.put("a-productVersion", "NS-1.0.0-20160411");
        mapM.put("trackerType", "url_ping");
        return mapM;
    }

    @Override // com.inmobi.media.r
    final void f(r.a aVar) {
        if (j() != 4) {
            if (j() == 6) {
                this.A++;
            }
        } else {
            this.b = (byte) 6;
        }
        ha.a((byte) 2, "InMobi", "Successfully displayed fullscreen for placement id: " + i().toString());
        if (this.A == 0) {
            if (aVar != null) {
                d(aVar);
            } else {
                ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    @Override // com.inmobi.media.r
    final void g(r.a aVar) {
        if (j() == 6) {
            int i = this.A;
            if (i > 0) {
                this.A = i - 1;
            } else {
                this.b = (byte) 4;
            }
        }
        ha.a((byte) 2, "InMobi", "Successfully dismissed fullscreen for placement id: " + i().toString());
        if (this.A == 0 && j() == 4) {
            if (aVar != null) {
                aVar.c();
            } else {
                ha.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    @Override // com.inmobi.media.r
    public final void y() {
        if (!this.l && aa()) {
            super.y();
        }
    }
}
