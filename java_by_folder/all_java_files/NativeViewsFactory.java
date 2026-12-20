package com.my.target.nativeads.factories;

import android.content.Context;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.nativeads.views.NativeAdCardView;
import com.my.target.nativeads.views.NativeAdView;
import com.my.target.nativeads.views.NativeBannerAdView;
import com.my.target.nativeads.views.PromoCardRecyclerView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeViewsFactory {
    public static IconAdView getIconAdView(Context context) {
        return new IconAdView(context);
    }

    public static MediaAdView getMediaAdView(Context context) {
        return new MediaAdView(context);
    }

    public static NativeAdCardView getNativeAdCardView(Context context) {
        return new NativeAdCardView(context);
    }

    public static NativeAdView getNativeAdView(Context context) {
        return new NativeAdView(context, null, 0, false);
    }

    public static NativeAdView getNativeAdViewWithExtendedCards(Context context) {
        return new NativeAdView(context, null, 0, true);
    }

    public static NativeBannerAdView getNativeBannerAdView(Context context) {
        return new NativeBannerAdView(context);
    }

    public static PromoCardRecyclerView getPromoCardRecyclerView(Context context) {
        return new PromoCardRecyclerView(context);
    }
}
