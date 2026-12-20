package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;

/* JADX INFO: compiled from: InterstitialUnifiedAdManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aa extends ah {
    private static final String k = aa.class.getSimpleName();
    private static final String l = "InMobi";
    private z m;
    private boolean n;

    private void d(final AdMetaInfo adMetaInfo) {
        super.b(adMetaInfo);
        this.f = (byte) 2;
        this.i.post(new Runnable() { // from class: com.inmobi.media.aa.1
            @Override // java.lang.Runnable
            public final void run() {
                if (aa.this.h != null) {
                    aa.this.h.onAdLoadSucceeded(adMetaInfo);
                }
            }
        });
    }

    private void a(boolean z, byte b) {
        z zVar = this.m;
        if (zVar != null && b != 0) {
            zVar.c((int) b);
        }
        this.i.post(new Runnable() { // from class: com.inmobi.media.aa.2
            @Override // java.lang.Runnable
            public final void run() {
                if (aa.this.h != null) {
                    aa.this.h.onAdDisplayFailed();
                }
                aa.this.q();
            }
        });
        if (z) {
            this.f = (byte) 6;
            z zVar2 = this.m;
            if (zVar2 != null) {
                zVar2.D();
            }
        }
    }

    public void a(ba baVar, Context context) {
        if (this.m == null) {
            this.m = new z(context, new ao.a("int", l).a(baVar.a).c(baVar.b).a(baVar.c).d(baVar.e).a(), this);
        }
        if (!TextUtils.isEmpty(baVar.e)) {
            this.m.J();
        }
        this.m.a(context);
        this.m.a(baVar.c);
        this.m.b("activity");
        if (baVar.d) {
            this.m.Z();
        }
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public void a(final AdMetaInfo adMetaInfo) {
        this.j = adMetaInfo;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        if (this.m == null) {
            a((r) null, inMobiAdRequestStatus);
        } else {
            super.a(adMetaInfo);
            this.i.post(new Runnable() { // from class: com.inmobi.media.aa.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (aa.this.h != null) {
                        aa.this.h.onAdFetchSuccessful(adMetaInfo);
                    }
                }
            });
        }
    }

    public void l() throws IllegalStateException {
        z zVar = this.m;
        if (zVar == null) {
            throw new IllegalStateException(ah.d);
        }
        if (!zVar.Y() || this.j == null) {
            if (this.n) {
                this.m.a((byte) 89);
                ha.a((byte) 1, l, ah.b);
                return;
            }
            ai aiVarU = this.m.u();
            boolean zA = a(l, this.m.i().toString());
            if (aiVarU == null || this.j == null || !zA) {
                return;
            }
            if (aiVarU.l()) {
                this.f = (byte) 8;
                if (this.m.e((byte) 1)) {
                    this.m.S();
                    return;
                }
                return;
            }
        }
        d(this.j);
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public final void b(AdMetaInfo adMetaInfo) {
        z zVar = this.m;
        if (zVar == null) {
            d(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        try {
            if (a(zVar, true) && !this.n) {
                d(adMetaInfo);
            } else {
                this.m.K();
                this.m.h(this);
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.inmobi.media.r.a
    public final void a() {
        z zVar = this.m;
        if (zVar != null) {
            zVar.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public final void c() {
        z zVar = this.m;
        if (zVar == null || zVar.V()) {
            return;
        }
        this.i.post(new Runnable() { // from class: com.inmobi.media.aa.4
            @Override // java.lang.Runnable
            public final void run() {
                if (aa.this.h != null) {
                    aa.this.h.onAdDismissed();
                }
            }
        });
        this.m.D();
        this.f = (byte) 0;
        this.g = null;
        this.m.W();
    }

    @Override // com.inmobi.media.ah
    public r m() {
        return this.m;
    }

    public void a(PublisherCallbacks publisherCallbacks) {
        if (this.g != null && !this.g.booleanValue()) {
            this.m.b((byte) 52);
            ha.a((byte) 1, l, "Cannot call load() API after calling load(byte[])");
            return;
        }
        if (this.n) {
            this.m.b((byte) 89);
            ha.a((byte) 1, l, ah.b);
            return;
        }
        this.g = Boolean.TRUE;
        z zVar = this.m;
        if (zVar == null || !a(l, zVar.i().toString(), publisherCallbacks)) {
            return;
        }
        this.f = (byte) 1;
        this.h = publisherCallbacks;
        ha.a((byte) 2, k, "Fetching an Interstitial ad for placement id: " + this.m.i().toString());
        this.m.a(this);
        this.m.y();
    }

    public boolean n() {
        if (this.m == null || 2 != this.f) {
            return false;
        }
        try {
            return !a(this.m, false) || this.m.Y();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public void o() {
        this.m.K();
        if (p()) {
            if (!hl.h()) {
                z zVar = this.m;
                if (zVar != null) {
                    zVar.c(21);
                    d(this.m, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED));
                    this.m.D();
                    return;
                }
                return;
            }
            z zVar2 = this.m;
            if (zVar2 == null || !zVar2.e((byte) 4)) {
                return;
            }
            this.n = true;
            try {
                if (a(this.m, true)) {
                    this.m.h(this);
                } else {
                    this.m.S();
                }
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // com.inmobi.media.r.a
    public void i() {
        r rVarM = m();
        if (rVarM != null) {
            if (rVarM.j() == 6 || rVarM.j() == 7) {
                z zVar = this.m;
                if (zVar != null) {
                    zVar.W();
                }
                rVarM.g(this);
                return;
            }
            a(true, (byte) 45);
        }
    }

    @Override // com.inmobi.media.r.a
    public void j() {
        z zVar = this.m;
        if (zVar != null) {
            zVar.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    @Override // com.inmobi.media.ah
    void b(r rVar, boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (z) {
            return;
        }
        d(rVar, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public final void a(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (inMobiAdRequestStatus != null && InMobiAdRequestStatus.StatusCode.AD_ACTIVE.equals(inMobiAdRequestStatus.getStatusCode())) {
            c(rVar, inMobiAdRequestStatus);
        } else {
            super.a(rVar, inMobiAdRequestStatus);
        }
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public void c(AdMetaInfo adMetaInfo) {
        super.c(adMetaInfo);
        r rVarM = m();
        if (rVarM != null) {
            rVarM.L();
        }
        this.n = false;
    }

    private boolean a(z zVar, boolean z) throws IllegalStateException {
        ap apVar = zVar.p;
        if ((apVar == null ? null : apVar.l()) == null) {
            if (z) {
                d(zVar, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            throw new IllegalStateException("AdUnit doesn't have a current ad");
        }
        return apVar.j();
    }

    private void d(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        byte b = this.f;
        if (b != 1) {
            if (b == 2) {
                ha.a((byte) 1, l, "Unable to Show Ad, canShowAd Failed");
                a(true, (byte) 0);
                return;
            } else {
                if (b == 5) {
                    ha.a((byte) 1, l, "Ad will be dismissed, Internal error");
                    z zVar = this.m;
                    if (zVar != null) {
                        zVar.W();
                    }
                    q();
                    c();
                    return;
                }
                if (b != 8) {
                    return;
                }
            }
        }
        c(rVar, inMobiAdRequestStatus);
    }

    private boolean p() {
        byte b = this.f;
        if (b != 1) {
            if (b == 5) {
                if (this.m != null) {
                    ha.a((byte) 1, l, ah.a + this.m.i().toString());
                    a(false, Ascii.SI);
                }
                return false;
            }
            if (b != 7) {
                if (!this.n) {
                    return true;
                }
                z zVar = this.m;
                if (zVar != null) {
                    zVar.c(89);
                }
                ha.a((byte) 1, l, ah.b);
                return false;
            }
        }
        ha.a((byte) 1, l, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        z zVar = this.m;
        if (zVar != null) {
            zVar.f((byte) 4);
        }
    }
}
