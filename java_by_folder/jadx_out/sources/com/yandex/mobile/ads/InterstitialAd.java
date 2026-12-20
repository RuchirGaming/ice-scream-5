package com.yandex.mobile.ads;

import android.content.Context;
import com.yandex.mobile.ads.impl.afw;
import com.yandex.mobile.ads.impl.afx;
import com.yandex.mobile.ads.impl.ag;
import com.yandex.mobile.ads.impl.ei;
import com.yandex.mobile.ads.impl.fc;
import com.yandex.mobile.ads.impl.kq;
import com.yandex.mobile.ads.impl.zp;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InterstitialAd extends zp {
    private final afx a;

    public InterstitialAd(Context context) {
        super(context);
        ei eiVar = new ei();
        afw afwVar = new afw(context, eiVar);
        afx afxVar = new afx(context, afwVar, eiVar);
        this.a = afxVar;
        afwVar.a(afxVar.s());
    }

    public final void setBlockId(String str) {
        this.a.a_(str);
    }

    public final String getBlockId() {
        return this.a.r();
    }

    public final void setInterstitialEventListener(InterstitialEventListener interstitialEventListener) {
        this.a.a(interstitialEventListener);
    }

    public final InterstitialEventListener getInterstitialEventListener() {
        return this.a.K();
    }

    public final void loadAd(AdRequest adRequest) {
        this.a.a(adRequest);
    }

    public final void shouldOpenLinksInApp(boolean z) {
        this.a.a_(z);
    }

    public final void show() {
        if (this.a.j()) {
            this.a.a();
        } else {
            kq.c("Failed to show not loaded ad", new Object[0]);
        }
    }

    public final boolean isLoaded() {
        return this.a.j();
    }

    public final void destroy() {
        if (fc.a((ag) this.a)) {
            return;
        }
        this.a.e();
    }
}
