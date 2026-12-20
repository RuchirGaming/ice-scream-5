package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.common.base.Ascii;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.controllers.PublisherCallbacks;

/* JADX INFO: compiled from: BannerUnifiedAdManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class v extends ah {
    private static final String k = v.class.getSimpleName();
    private static final String l = "InMobi";
    private u m;
    private u n;
    private u o;
    private u p;

    public void a(Context context, ba baVar, String str) {
        ao aoVarA = new ao.a("banner", l).b(d.a(context)).a(baVar.a).c(baVar.b).a(baVar.c).a(str).a(baVar.d).d(baVar.e).a();
        u uVar = this.m;
        if (uVar == null || this.n == null) {
            this.m = new u(context, aoVarA, this);
            this.n = new u(context, aoVarA, this);
            this.p = this.m;
        } else {
            uVar.a(context, aoVarA, this);
            this.n.a(context, aoVarA, this);
        }
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public final void a(final AdMetaInfo adMetaInfo) {
        this.j = adMetaInfo;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        u uVar = this.p;
        if (uVar == null) {
            a((r) null, inMobiAdRequestStatus);
        } else if (uVar.u() == null) {
            a((r) null, inMobiAdRequestStatus);
        } else {
            super.a(adMetaInfo);
            this.i.post(new Runnable() { // from class: com.inmobi.media.v.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (v.this.h != null) {
                        v.this.h.onAdFetchSuccessful(adMetaInfo);
                    }
                }
            });
        }
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public void b(final AdMetaInfo adMetaInfo) {
        super.b(adMetaInfo);
        this.f = (byte) 0;
        this.i.post(new Runnable() { // from class: com.inmobi.media.v.2
            @Override // java.lang.Runnable
            public final void run() {
                if (v.this.h != null) {
                    v.this.h.onAdLoadSucceeded(adMetaInfo);
                }
            }
        });
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public void c() {
        this.f = (byte) 0;
        super.c();
    }

    @Override // com.inmobi.media.r.a
    public void j() {
        r rVarM = m();
        if (rVarM != null) {
            rVarM.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    @Override // com.inmobi.media.r.a
    public void a(int i, final int i2, n nVar) {
        super.a(i, i2, nVar);
        try {
            InMobiBanner inMobiBanner = (InMobiBanner) nVar.getParent();
            if (inMobiBanner != null && this.o != null) {
                this.o.a(i, true, i2);
                c(inMobiBanner);
                this.i.post(new Runnable() { // from class: com.inmobi.media.v.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        v.this.o.d(i2);
                    }
                });
                return;
            }
            this.o.a(i, false, i2);
        } catch (Exception unused) {
            this.o.a(i, false, i2);
        }
    }

    public boolean l() {
        u uVar;
        u uVar2 = this.p;
        return (uVar2 == null || uVar2.j() == 4 || this.p.j() == 1 || this.p.j() == 2 || ((uVar = this.o) != null && uVar.j() == 7)) ? false : true;
    }

    @Override // com.inmobi.media.ah
    public r m() {
        if (y()) {
            return this.o;
        }
        return this.p;
    }

    private boolean y() {
        u uVar = this.o;
        if (uVar != null) {
            return uVar.j() == 4 || this.o.j() == 7 || this.o.j() == 6;
        }
        return false;
    }

    public void a(PublisherCallbacks publisherCallbacks, String str, boolean z) {
        if (this.g != null && !this.g.booleanValue()) {
            u uVar = this.p;
            if (uVar != null) {
                uVar.b((byte) 52);
            }
            ha.a((byte) 1, l, "Cannot call load() API after calling load(byte[])");
            return;
        }
        this.g = Boolean.TRUE;
        u uVar2 = this.p;
        if (uVar2 == null || !a(l, uVar2.i().toString(), publisherCallbacks)) {
            return;
        }
        this.f = (byte) 1;
        this.j = null;
        this.h = publisherCallbacks;
        this.p.c(str);
        this.p.b(z);
    }

    public void n() throws IllegalStateException {
        u uVar = this.p;
        if (uVar == null) {
            throw new IllegalStateException(ah.d);
        }
        if (a(l, uVar.i().toString())) {
            this.f = (byte) 8;
            if (this.p.e((byte) 1)) {
                this.p.S();
            }
        }
    }

    public void o() {
        u uVar = this.p;
        if (uVar != null) {
            uVar.z();
        }
    }

    @Override // com.inmobi.media.ah
    public void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        if (this.g != null && this.g.booleanValue()) {
            ha.a((byte) 1, l, "Cannot call load(byte[]) API after load() API is called");
            return;
        }
        this.g = Boolean.FALSE;
        this.f = (byte) 1;
        if (this.p != null) {
            u uVar = this.o;
            if (uVar == null || !uVar.A()) {
                this.h = publisherCallbacks;
                this.p.l = false;
                this.p.a(bArr);
            }
        }
    }

    public void p() {
        u uVar = this.o;
        if (uVar == null) {
            this.o = this.m;
            this.p = this.n;
        } else if (uVar.equals(this.m)) {
            this.o = this.n;
            this.p = this.m;
        } else if (this.o.equals(this.n)) {
            this.o = this.m;
            this.p = this.n;
        }
    }

    public void a(RelativeLayout relativeLayout) {
        n nVar;
        u uVar = this.o;
        if (uVar == null || (nVar = (n) uVar.s()) == null) {
            return;
        }
        dd viewableAd = nVar.getViewableAd();
        if (this.o.i().f()) {
            nVar.a();
        }
        ViewGroup viewGroup = (ViewGroup) nVar.getParent();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View viewC = viewableAd.c();
        viewableAd.a(new View[0]);
        u uVar2 = this.p;
        if (uVar2 != null) {
            uVar2.Z();
        }
        if (viewGroup == null) {
            relativeLayout.addView(viewC, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewC, layoutParams);
        }
        this.p.D();
    }

    public void q() {
        u uVar = this.o;
        if (uVar != null) {
            uVar.aa();
        }
    }

    public void r() {
        u uVar = this.o;
        if (uVar != null) {
            uVar.Z();
        }
    }

    public int a(int i, int i2) {
        u uVar = this.p;
        if (uVar != null) {
            return i < uVar.o().minimumRefreshInterval ? this.p.o().minimumRefreshInterval : i;
        }
        return i2;
    }

    public int s() {
        r rVarM = m();
        if (rVarM != null) {
            return rVarM.o().defaultRefreshInterval;
        }
        return -1;
    }

    public boolean a(long j) {
        u uVar = this.p;
        if (uVar == null) {
            return false;
        }
        int i = uVar.o().minimumRefreshInterval;
        if (SystemClock.elapsedRealtime() - j >= i * 1000) {
            return true;
        }
        a(Ascii.DLE);
        c(this.p, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + i + " seconds"));
        ha.a((byte) 1, k, "Ad cannot be refreshed before " + i + " seconds (AdPlacement Id = " + this.p.i().toString() + ")");
        return false;
    }

    public boolean t() {
        u uVar = this.o;
        return uVar != null && uVar.Y();
    }

    public void u() {
        u uVar = this.m;
        if (uVar != null) {
            uVar.ab();
        }
        u uVar2 = this.n;
        if (uVar2 != null) {
            uVar2.ab();
        }
    }

    public boolean b(RelativeLayout relativeLayout) {
        if (this.o == null) {
            return true;
        }
        u uVar = this.p;
        if ((uVar != null && uVar.j() == 4) || !this.o.V()) {
            return true;
        }
        c(relativeLayout);
        this.o.W();
        return false;
    }

    protected void c(RelativeLayout relativeLayout) {
        n nVar;
        u uVar = this.o;
        if (uVar == null || (nVar = (n) uVar.s()) == null) {
            return;
        }
        dd viewableAd = nVar.getViewableAd();
        if (this.o.i().f()) {
            nVar.a();
        }
        View viewC = viewableAd.c();
        viewableAd.a(new View[0]);
        ViewGroup viewGroup = (ViewGroup) nVar.getParent();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (viewGroup == null) {
            relativeLayout.addView(viewC, layoutParams);
        } else {
            viewGroup.removeAllViews();
            viewGroup.addView(viewC, layoutParams);
        }
    }

    @Override // com.inmobi.media.ah, com.inmobi.media.r.a
    public final void a(r rVar, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (c(inMobiAdRequestStatus)) {
            u uVar = this.o;
            if (uVar != null && uVar.equals(rVar)) {
                this.o.q = true;
            }
            if (rVar != null) {
                rVar.b(inMobiAdRequestStatus);
                return;
            }
            return;
        }
        c(rVar, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.media.ah
    public void b(r rVar, boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (2 == this.f) {
            if (z) {
            }
        } else {
            if (z) {
                return;
            }
            rVar.W();
            c(rVar, inMobiAdRequestStatus);
        }
    }

    public void v() {
        u uVar = this.m;
        if (uVar != null) {
            uVar.ac();
        }
        u uVar2 = this.n;
        if (uVar2 != null) {
            uVar2.ac();
        }
    }

    public void w() {
        u();
        u uVar = this.m;
        if (uVar != null) {
            uVar.D();
            this.m = null;
        }
        u uVar2 = this.n;
        if (uVar2 != null) {
            uVar2.D();
            this.n = null;
        }
        this.o = null;
        this.p = null;
        this.g = null;
    }

    public void x() {
        r rVarM = m();
        if (rVarM != null) {
            rVarM.J();
        }
    }

    public void a(byte b) {
        r rVarM = m();
        if (rVarM != null) {
            rVarM.b(b);
        }
    }

    public void b(byte b) {
        r rVarM = m();
        if (rVarM != null) {
            rVarM.a(b);
        }
    }
}
