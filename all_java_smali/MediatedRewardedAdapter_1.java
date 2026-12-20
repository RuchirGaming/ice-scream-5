package com.yandex.mobile.ads.mediation.rewarded;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class MediatedRewardedAdapter extends com.yandex.mobile.ads.mediation.base.a {
    abstract boolean isLoaded();

    abstract void loadRewardedAd(Context context, MediatedRewardedAdapterListener mediatedRewardedAdapterListener, Map<String, Object> map, Map<String, String> map2);

    abstract void onInvalidate();

    abstract void showRewardedAd();

    MediatedRewardedAdapter() {
    }
}
