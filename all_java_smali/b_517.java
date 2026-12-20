package com.yandex.mobile.ads.mediation.interstitial;

import android.content.Context;
import com.yandex.mobile.ads.impl.bj;
import com.yandex.mobile.ads.impl.bl;
import com.yandex.mobile.ads.impl.bn;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class b implements bl<MediatedInterstitialAdapter> {
    private final bn<MediatedInterstitialAdapter> a;

    b(bn<MediatedInterstitialAdapter> bnVar) {
        this.a = bnVar;
    }

    @Override // com.yandex.mobile.ads.impl.bl
    public final bj<MediatedInterstitialAdapter> a(Context context) {
        return this.a.a(context, MediatedInterstitialAdapter.class);
    }
}
