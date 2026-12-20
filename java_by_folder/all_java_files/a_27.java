package com.yandex.mobile.ads.interstitial.template.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.interstitial.template.InterstitialNativeAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    public static InterstitialNativeAdView a(Context context, ViewGroup viewGroup) {
        View viewB = b(context, viewGroup);
        if (!(viewB instanceof InterstitialNativeAdView)) {
            return null;
        }
        InterstitialNativeAdView interstitialNativeAdView = (InterstitialNativeAdView) viewB;
        viewB.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return interstitialNativeAdView;
    }

    private static View b(Context context, ViewGroup viewGroup) {
        try {
            return LayoutInflater.from(context).inflate(R.layout.yandex_ads_internal_native_interstitial, viewGroup, false);
        } catch (Exception unused) {
            return null;
        }
    }
}
