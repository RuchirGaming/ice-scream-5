package com.yandex.mobile.ads.nativeads;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class an {
    an() {
    }

    static <T extends View> NativeAdViewBinder a(T t, ar arVar) {
        NativeAdViewBinder.Builder builder = new NativeAdViewBinder.Builder(t);
        try {
            NativeAdViewBinder.Builder priceView = builder.setAgeView(arVar.b()).setBodyView(arVar.c()).setCallToActionTextView(arVar.d()).setDomainView(arVar.f()).setFaviconView(arVar.g()).setFeedbackTextView(arVar.h()).setIconView(arVar.i()).setMediaView(arVar.k()).setPriceView(arVar.l());
            View viewM = arVar.m();
            if (!(viewM instanceof Rating)) {
                viewM = null;
            }
            priceView.setRatingView(viewM).setReviewCountView(arVar.n()).setSponsoredView(arVar.o()).setTitleView(arVar.p()).setWarningView(arVar.q());
        } catch (Exception unused) {
        }
        return builder.build();
    }
}
