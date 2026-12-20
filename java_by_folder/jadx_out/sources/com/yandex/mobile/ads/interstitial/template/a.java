package com.yandex.mobile.ads.interstitial.template;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.impl.aac;
import com.yandex.mobile.ads.impl.afz;
import com.yandex.mobile.ads.nativeads.NativeAdAssets;
import com.yandex.mobile.ads.nativeads.NativeAdEventListener;
import com.yandex.mobile.ads.nativeads.NativeAdException;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;
import com.yandex.mobile.ads.nativeads.ae;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    private final Context a;
    private final NativeGenericAd b;
    private final aac c;
    private final com.yandex.mobile.ads.interstitial.template.view.a d = new com.yandex.mobile.ads.interstitial.template.view.a();
    private final afz e = new afz();

    public a(Context context, NativeGenericAd nativeGenericAd, aac aacVar) {
        this.a = context;
        this.b = nativeGenericAd;
        this.c = aacVar;
    }

    public final void a(RelativeLayout relativeLayout, NativeAdEventListener nativeAdEventListener) {
        InterstitialNativeAdView interstitialNativeAdViewA = com.yandex.mobile.ads.interstitial.template.view.a.a(this.a, relativeLayout);
        if (interstitialNativeAdViewA == null) {
            this.c.h();
            return;
        }
        this.b.setAdEventListener(nativeAdEventListener);
        NativeGenericAd nativeGenericAd = this.b;
        if (nativeGenericAd instanceof ae) {
            try {
                ((ae) nativeGenericAd).a(interstitialNativeAdViewA);
            } catch (NativeAdException unused) {
                this.c.h();
            }
        } else {
            this.c.h();
        }
        View viewFindViewById = interstitialNativeAdViewA.findViewById(R.id.close);
        ViewOnClickListenerC0207a viewOnClickListenerC0207a = new ViewOnClickListenerC0207a(this.c);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(viewOnClickListenerC0207a);
        }
        ViewGroup viewGroup = (ViewGroup) interstitialNativeAdViewA.findViewById(R.id.media_container);
        NativeAdAssets adAssets = this.b.getAdAssets();
        if (adAssets.getImage() == null && adAssets.getMedia() == null && viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) interstitialNativeAdViewA.findViewById(R.id.rating_container);
        if (this.b.getAdAssets().getRating() == null && viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        this.e.a(interstitialNativeAdViewA);
        relativeLayout.addView(interstitialNativeAdViewA);
    }

    public final void a() {
        this.e.a();
        this.b.setAdEventListener(null);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.interstitial.template.a$a, reason: collision with other inner class name */
    private static class ViewOnClickListenerC0207a implements View.OnClickListener {
        private final aac a;

        ViewOnClickListenerC0207a(aac aacVar) {
            this.a = aacVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.h();
        }
    }
}
