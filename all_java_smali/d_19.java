package com.yandex.mobile.ads.mediation.rewarded;

import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.impl.bh;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.u;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class d implements MediatedRewardedAdapterListener {
    private final WeakReference<com.yandex.mobile.ads.rewarded.b> a;
    private final bk<MediatedRewardedAdapter, MediatedRewardedAdapterListener> b;

    d(com.yandex.mobile.ads.rewarded.b bVar, bk<MediatedRewardedAdapter, MediatedRewardedAdapterListener> bkVar) {
        this.a = new WeakReference<>(bVar);
        this.b = bkVar;
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdClicked() {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            this.b.b(bVar.p());
        }
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdDismissed() {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            bVar.G();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdFailedToLoad(AdRequestError adRequestError) {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            this.b.a(bVar.p(), new u(adRequestError.getCode(), adRequestError.getDescription()), this);
        }
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdLeftApplication() {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            bVar.x();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdLoaded() {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            this.b.e(bVar.p());
            bVar.b(new bh(this.b).a());
            bVar.f();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdShown() {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            this.b.c(bVar.p());
            bVar.F();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewarded(MediatedReward mediatedReward) {
        com.yandex.mobile.ads.rewarded.b bVar = this.a.get();
        if (bVar != null) {
            this.b.a(bVar.p(), bVar.C());
            bVar.K();
        }
    }
}
