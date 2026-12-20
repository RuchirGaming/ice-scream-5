package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.common.base.Ascii;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: InterstitialAdUnit.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class z extends r {
    private static final String x = z.class.getSimpleName();
    private int y;
    private boolean z;

    @Override // com.inmobi.media.i
    public void a(int i, n nVar) {
    }

    @Override // com.inmobi.media.r
    public String k() {
        return "int";
    }

    @Override // com.inmobi.media.r
    protected final byte l() {
        return (byte) 1;
    }

    public z(Context context, ao aoVar, r.a aVar) {
        super(context, aoVar, aVar);
        this.y = 0;
        this.z = false;
        aoVar.e();
        a(context, aoVar, aVar);
        b("activity");
    }

    @Override // com.inmobi.media.r
    public n t() {
        n nVarT = super.t();
        if (this.z && nVarT != null) {
            nVarT.a();
        }
        return nVarT;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    private boolean aa() {
        boolean z;
        r.a aVarP;
        if (x()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (byte) 39);
            return false;
        }
        r.a aVarP2 = p();
        if (aVarP2 == null) {
            return false;
        }
        byte bJ = j();
        if (bJ == 1) {
            ha.a((byte) 1, "InMobiInterstitial", ah.e + i().toString());
            b((byte) 53);
        } else {
            if (bJ != 2) {
                if (bJ == 6 || bJ == 7) {
                    ha.a((byte) 1, "InMobiInterstitial", ah.a + i().toString());
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE);
                    a(Ascii.SI);
                    if (aVarP2 != null) {
                        aVarP2.a(this, inMobiAdRequestStatus);
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return false;
                }
                if (4 == j()) {
                    if (q()) {
                        D();
                    } else {
                        aVarP = p();
                        if (aVarP == null) {
                            ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                        } else {
                            b(aVarP);
                            c(aVarP);
                        }
                        return false;
                    }
                }
                this.l = false;
                return true;
            }
            if (TJAdUnitConstants.String.HTML.equals(n())) {
                ha.a((byte) 1, "InMobiInterstitial", ah.e + i().toString());
                b((byte) 53);
            } else if (aVarP2 != null) {
                b(aVarP2);
            }
        }
        z = true;
        if (z) {
            return false;
        }
        if (4 == j()) {
            if (q()) {
                D();
            } else {
                aVarP = p();
                if (aVarP == null) {
                    ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                } else {
                    b(aVarP);
                    c(aVarP);
                }
                return false;
            }
        }
        this.l = false;
        return true;
    }

    @Override // com.inmobi.media.r
    public void y() {
        if (aa()) {
            super.y();
        }
    }

    @Override // com.inmobi.media.r
    public void a(byte[] bArr) {
        if (aa()) {
            super.a(bArr);
        }
    }

    public void h(r.a aVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, (byte) 44);
            ha.a((byte) 1, "InMobiInterstitial", "Please ensure that you call show() on the UI thread");
            return;
        }
        if (aVar == null) {
            ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            return;
        }
        if (!Y()) {
            ha.a((byte) 1, x, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(aVar, (byte) 50);
            return;
        }
        a(aVar);
        this.b = (byte) 6;
        if (TJAdUnitConstants.String.HTML.equals(n())) {
            if (q()) {
                b(aVar, (byte) 36);
                h hVarS = s();
                if (hVarS != null) {
                    hVarS.destroy();
                    return;
                }
                return;
            }
            i(aVar);
            return;
        }
        this.w.a(hashCode(), new y(this, aVar));
    }

    final void i(r.a aVar) {
        boolean zAb = ab();
        if (aVar == null) {
            ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        } else if (zAb) {
            aVar.b();
        } else {
            this.b = (byte) 3;
            a(aVar, (byte) 51);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ab() {
        try {
            InMobiAdActivity.class.getSimpleName();
            h hVarS = s();
            if (hVarS != null && !"unknown".equals(hVarS.getMarkupType())) {
                int iA = InMobiAdActivity.a(hVarS);
                Intent intent = new Intent(h(), (Class<?>) InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iA);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", TJAdUnitConstants.String.HTML.equals(n()) ? 200 : 201);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
                if (this.v) {
                    if (this.s > 0) {
                        intent.setFlags(603979776);
                    } else {
                        this.t = System.currentTimeMillis();
                    }
                }
                gu.a(h(), intent);
                return true;
            }
            return false;
        } catch (Exception e) {
            ha.a((byte) 1, "InMobiInterstitial", "Cannot show ad; SDK encountered an unexpected error");
            fq.a().a(new gq(e));
            return false;
        }
    }

    public boolean Y() {
        return j() == 4;
    }

    public void Z() {
        h hVarS = s();
        if (hVarS == null) {
            return;
        }
        this.z = true;
        hVarS.a();
    }

    @Override // com.inmobi.media.r
    final Integer w() {
        return Integer.valueOf(this.c.minimumRefreshInterval);
    }

    @Override // com.inmobi.media.r
    final void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        super.a(z, inMobiAdRequestStatus);
        if (j() == 2) {
            ha.a((byte) 2, "InMobiInterstitial", "Interstitial ad successfully fetched for placement id: " + i().toString());
            Q();
        }
    }

    @Override // com.inmobi.media.r
    public void S() {
        F();
        try {
            if (R()) {
                return;
            }
            T();
            String strN = n();
            byte b = -1;
            int iHashCode = strN.hashCode();
            if (iHashCode != -1084172778) {
                if (iHashCode == 3213227 && strN.equals(TJAdUnitConstants.String.HTML)) {
                    b = 0;
                }
            } else if (strN.equals("inmobiJson")) {
                b = 1;
            }
            if (b == 0) {
                this.i.post(new Runnable() { // from class: com.inmobi.media.z.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        z.this.a(true);
                        if (z.this.v) {
                            for (int i = 1; i < z.this.p.b().size(); i++) {
                                z.this.r++;
                                z.this.a(false);
                            }
                        }
                    }
                });
            } else if (b != 1) {
                n();
            }
        } catch (IllegalStateException unused) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (byte) 48);
        }
    }

    @Override // com.inmobi.media.r, com.inmobi.media.cy
    public void a(ai aiVar, boolean z, byte b) {
        if (!z) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, b);
            return;
        }
        try {
            super.a(aiVar, z, b);
        } catch (IllegalStateException unused) {
        }
        ai aiVarU = u();
        if (aiVarU == null) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (byte) 55);
        } else if (aiVarU.d()) {
            this.j = true;
            N();
        } else {
            a(aiVarU);
        }
    }

    @Override // com.inmobi.media.r
    public void a(ao aoVar, boolean z) {
        super.a(aoVar, z);
        if (!z) {
            if (i().equals(aoVar)) {
                if (2 == j() || 4 == j()) {
                    this.b = (byte) 0;
                    a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), false, (byte) 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i().equals(aoVar) && 2 == j()) {
            if (!this.j) {
                P();
            } else {
                this.k = true;
                O();
            }
        }
    }

    @Override // com.inmobi.media.r
    final void P() {
        I();
        this.b = (byte) 4;
        r.a aVarP = p();
        if (aVarP == null || !aVarP.g()) {
            return;
        }
        c(aVarP);
    }

    @Override // com.inmobi.media.r
    public void h(n nVar) {
        super.h(nVar);
        if (this.v) {
            int iIndexOf = this.d.indexOf(nVar);
            if (iIndexOf < this.s) {
                return;
            }
            this.u.add(Integer.valueOf(iIndexOf));
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= iIndexOf) {
                    z = true;
                    break;
                } else if (this.d.get(i) != null) {
                    break;
                } else {
                    i++;
                }
            }
            if (z && j() == 2) {
                f((byte) 2);
                this.s = iIndexOf;
                ac();
                return;
            }
            return;
        }
        if (j() == 2) {
            f((byte) 2);
            ac();
        }
    }

    @Override // com.inmobi.media.r
    public void i(n nVar) {
        boolean z;
        super.i(nVar);
        if (this.v) {
            d(this.d.indexOf(nVar));
            int iIndexOf = this.d.indexOf(nVar);
            int i = 0;
            while (true) {
                if (i >= iIndexOf) {
                    z = true;
                    break;
                } else {
                    if (this.d.get(i) != null) {
                        z = false;
                        break;
                    }
                    i++;
                }
            }
            boolean z2 = true;
            boolean z3 = false;
            for (int i2 = iIndexOf + 1; i2 < this.d.size(); i2++) {
                if (this.d.get(i2) != null) {
                    if (z2 && this.u.contains(Integer.valueOf(i2))) {
                        this.s = i2;
                        z3 = true;
                    }
                    z2 = false;
                }
            }
            if (!z || !z2) {
                if (z3 && j() == 2) {
                    f((byte) 2);
                    this.s = iIndexOf;
                    ac();
                    return;
                }
                return;
            }
        }
        if (j() == 2) {
            f((byte) 2);
            this.b = (byte) 3;
            ha.a((byte) 2, "InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + i().toString());
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 43);
        }
    }

    private void ac() {
        ha.a((byte) 2, "InMobiInterstitial", "Successfully loaded Interstitial ad markup in the WebView for placement id: " + i().toString());
        B();
        P();
    }

    @Override // com.inmobi.media.r
    protected final void G() {
        if (2 == j()) {
            f((byte) 2);
            this.b = (byte) 3;
            ha.a((byte) 2, "InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + i().toString());
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false, (byte) 42);
        }
    }

    @Override // com.inmobi.media.p
    public synchronized void a_(n nVar) {
        super.a_(nVar);
        this.i.post(new Runnable() { // from class: com.inmobi.media.z.2
            @Override // java.lang.Runnable
            public final void run() {
                z zVar = z.this;
                zVar.f(zVar.p());
            }
        });
    }

    @Override // com.inmobi.media.r
    final void f(r.a aVar) {
        if (j() == 6) {
            int i = this.y + 1;
            this.y = i;
            if (i == 1) {
                ha.a((byte) 2, "InMobiInterstitial", "Successfully displayed Interstitial for placement id: " + i().toString());
                if (aVar != null) {
                    if (n().equals(TJAdUnitConstants.String.HTML) && !U()) {
                        f();
                    }
                    d(aVar);
                    return;
                }
                return;
            }
            this.b = (byte) 7;
            return;
        }
        if (j() == 7) {
            this.y++;
        }
    }

    @Override // com.inmobi.media.p
    public synchronized void b_(n nVar) {
        super.b_(nVar);
        this.i.post(new Runnable() { // from class: com.inmobi.media.z.3
            @Override // java.lang.Runnable
            public final void run() {
                z zVar = z.this;
                zVar.g(zVar.p());
            }
        });
    }

    @Override // com.inmobi.media.r
    final void g(r.a aVar) {
        if (j() == 7) {
            int i = this.y - 1;
            this.y = i;
            if (i == 1) {
                this.b = (byte) 6;
                return;
            }
            return;
        }
        if (j() == 6) {
            this.y--;
            ha.a((byte) 2, "InMobiInterstitial", "Interstitial ad dismissed for placement id: " + i().toString());
            if (aVar != null) {
                aVar.c();
            } else {
                ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    @Override // com.inmobi.media.r
    public boolean H() {
        return 2 == j();
    }

    @Override // com.inmobi.media.r
    final void Q() {
        r.a aVarP = p();
        if (aVarP != null) {
            b(aVarP);
        }
    }

    @Override // com.inmobi.media.r
    public void b(String str) {
        super.b("activity");
    }

    @Override // com.inmobi.media.r
    final void F() {
        super.F();
        this.y = 0;
    }

    @Override // com.inmobi.media.r, com.inmobi.media.p
    public void g() {
        Activity fullScreenActivity;
        super.g();
        h hVarS = s();
        if (!(hVarS instanceof n) || (fullScreenActivity = ((n) hVarS).getFullScreenActivity()) == null) {
            return;
        }
        this.q = true;
        fullScreenActivity.finish();
    }

    @Override // com.inmobi.media.r
    public void D() {
        super.D();
    }

    @Override // com.inmobi.media.r
    final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (this.v) {
            if (j() == 2) {
                if (this.u.isEmpty()) {
                    X();
                } else {
                    f((byte) 2);
                    this.u.first();
                    this.s = this.u.first().intValue();
                    ac();
                    for (int i = 0; i < this.d.size(); i++) {
                        if (!this.u.contains(Integer.valueOf(i))) {
                            d(i);
                        }
                    }
                    return;
                }
            } else {
                X();
                return;
            }
        }
        super.a(inMobiAdRequestStatus);
    }

    final void b(r.a aVar, byte b) {
        this.b = (byte) 0;
        if (aVar != null) {
            a(aVar, b);
        } else {
            ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        }
    }

    @Override // com.inmobi.media.r, com.inmobi.media.i
    public void b(final int i, final n nVar) {
        if (this.v) {
            if (!this.u.contains(Integer.valueOf(i)) || i <= this.d.indexOf(nVar) || this.d.get(i) == null || !this.d.get(i).y) {
                this.d.get(this.d.indexOf(nVar)).d(false);
            } else {
                super.b(i, nVar);
                this.i.post(new Runnable() { // from class: com.inmobi.media.z.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        final int iIndexOf = z.this.d.indexOf(nVar);
                        z.this.a(i, z.this.ab(), iIndexOf);
                        z.this.i.post(new Runnable() { // from class: com.inmobi.media.z.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                z.this.d(iIndexOf);
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // com.inmobi.media.i
    public void b(n nVar) {
        if (this.v) {
            Integer numHigher = this.u.higher(Integer.valueOf(this.d.indexOf(nVar)));
            if (numHigher != null) {
                b(numHigher.intValue(), nVar);
            } else {
                b();
            }
        }
    }

    @Override // com.inmobi.media.i
    public void b() {
        if (this.v) {
            this.i.post(new Runnable() { // from class: com.inmobi.media.z.5
                @Override // java.lang.Runnable
                public final void run() {
                    z.this.E();
                    ha.a((byte) 2, "InMobiInterstitial", "Interstitial ad dismissed for placement id: " + z.this.i().toString());
                    if (z.this.p() != null) {
                        z.this.p().c();
                    } else {
                        ha.a((byte) 2, "InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                    }
                }
            });
        }
    }
}
