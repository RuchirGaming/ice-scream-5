package com.yandex.mobile.ads.mediation.interstitial;

import android.content.Context;
import com.yandex.mobile.ads.AdRequestError;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class MediatedInterstitialAdapter extends com.yandex.mobile.ads.mediation.base.a {

    interface MediatedInterstitialAdapterListener {
        void onInterstitialClicked();

        void onInterstitialDismissed();

        void onInterstitialFailedToLoad(AdRequestError adRequestError);

        void onInterstitialLeftApplication();

        void onInterstitialLoaded();

        void onInterstitialShown();
    }

    abstract boolean isLoaded();

    abstract void loadInterstitial(Context context, MediatedInterstitialAdapterListener mediatedInterstitialAdapterListener, Map<String, Object> map, Map<String, String> map2);

    abstract void onInvalidate();

    abstract void showInterstitial();

    MediatedInterstitialAdapter() {
    }
}
