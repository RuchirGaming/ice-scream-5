package com.yandex.mobile.ads.mediation.interstitial;

import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.impl.bh;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.u;
import com.yandex.mobile.ads.impl.zu;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class a implements MediatedInterstitialAdapter.MediatedInterstitialAdapterListener {
    private final WeakReference<zu> a;
    private final bk<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> b;

    a(zu zuVar, bk<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> bkVar) {
        this.a = new WeakReference<>(zuVar);
        this.b = bkVar;
    }

    @Override // com.yandex.mobile.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialDismissed() {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            zuVar.G();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialFailedToLoad(AdRequestError adRequestError) {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            this.b.a(zuVar.p(), new u(adRequestError.getCode(), adRequestError.getDescription()), this);
        }
    }

    @Override // com.yandex.mobile.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialLoaded() {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            this.b.e(zuVar.p());
            zuVar.b(new bh(this.b).a());
            zuVar.f();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialShown() {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            this.b.c(zuVar.p());
            zuVar.F();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialClicked() {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            this.b.b(zuVar.p());
        }
    }

    @Override // com.yandex.mobile.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialLeftApplication() {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            zuVar.x();
        }
    }
}
