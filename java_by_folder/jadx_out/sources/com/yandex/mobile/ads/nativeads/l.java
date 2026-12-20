package com.yandex.mobile.ads.nativeads;

import android.widget.ImageView;
import android.widget.TextView;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.interstitial.template.InterstitialNativeAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class l implements aq<InterstitialNativeAdView> {
    l() {
    }

    @Override // com.yandex.mobile.ads.nativeads.aq
    public final /* synthetic */ ar a(InterstitialNativeAdView interstitialNativeAdView) {
        InterstitialNativeAdView interstitialNativeAdView2 = interstitialNativeAdView;
        return new ar.a(interstitialNativeAdView2).a((TextView) interstitialNativeAdView2.findViewById(R.id.age)).b((TextView) interstitialNativeAdView2.findViewById(R.id.body)).c(interstitialNativeAdView2.a()).d((TextView) interstitialNativeAdView2.findViewById(R.id.domain)).b((ImageView) interstitialNativeAdView2.findViewById(R.id.icon)).a((MediaView) interstitialNativeAdView2.findViewById(R.id.media)).f((TextView) interstitialNativeAdView2.findViewById(R.id.price)).a(interstitialNativeAdView2.findViewById(R.id.rating)).g((TextView) interstitialNativeAdView2.findViewById(R.id.review_count)).h((TextView) interstitialNativeAdView2.findViewById(R.id.sponsored)).i((TextView) interstitialNativeAdView2.findViewById(R.id.title)).j((TextView) interstitialNativeAdView2.findViewById(R.id.warning)).a();
    }
}
