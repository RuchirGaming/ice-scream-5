package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0545Ds extends C1178b7 {
    public PZ A00;

    public final void A04(NativeAdLayout nativeAdLayout, XT xt, NativeAd nativeAd, C0696Jt c0696Jt) {
        OA oa = new OA(xt);
        MediaView mediaView = new MediaView(xt);
        AdOptionsView adOptionsView = new AdOptionsView(xt, nativeAd, nativeAdLayout);
        c0696Jt.A09(adOptionsView, 28);
        this.A00 = new C0849Px(xt, nativeAd, c0696Jt, C0939Tj.A0J(nativeAd.getInternalNativeAd()).A15(), oa, mediaView, adOptionsView);
        M5.A0M(nativeAdLayout, c0696Jt.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, oa, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass57, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
