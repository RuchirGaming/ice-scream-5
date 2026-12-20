package com.yandex.mobile.ads.nativeads;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ao implements aq<View> {
    private final NativeAdViewBinder a;

    @Override // com.yandex.mobile.ads.nativeads.aq
    public final /* synthetic */ ar a(View view) {
        return new ar.a(view).a(this.a.getAgeView()).b(this.a.getBodyView()).c(this.a.getCallToActionTextView()).d(this.a.getDomainView()).a(this.a.getFaviconView()).e(this.a.getFeedbackTextView()).b(this.a.getIconView()).a(this.a.getMediaView()).f(this.a.getPriceView()).a(this.a.getRatingView()).g(this.a.getReviewCountView()).h(this.a.getSponsoredView()).i(this.a.getTitleView()).j(this.a.getWarningView()).a();
    }

    ao(NativeAdViewBinder nativeAdViewBinder) {
        this.a = nativeAdViewBinder;
    }
}
