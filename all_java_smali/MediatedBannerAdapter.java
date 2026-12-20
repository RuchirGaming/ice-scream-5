package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import android.view.View;
import com.yandex.mobile.ads.AdRequestError;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class MediatedBannerAdapter extends com.yandex.mobile.ads.mediation.base.a {

    interface MediatedBannerAdapterListener {
        void onAdClicked();

        void onAdFailedToLoad(AdRequestError adRequestError);

        void onAdLeftApplication();

        void onAdLoaded(View view);
    }

    abstract void loadBanner(Context context, MediatedBannerAdapterListener mediatedBannerAdapterListener, Map<String, Object> map, Map<String, String> map2);

    abstract void onInvalidate();

    MediatedBannerAdapter() {
    }
}
