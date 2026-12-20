package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import com.yandex.mobile.ads.interstitial.template.InterstitialNativeAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afz {
    private final Handler a = new Handler(Looper.getMainLooper());
    private final agb<TextView> b = new agc();

    public final void a(InterstitialNativeAdView interstitialNativeAdView) {
        this.a.postDelayed(new aga(interstitialNativeAdView.a(), this.b), 3000L);
    }

    public final void a() {
        this.a.removeCallbacksAndMessages(null);
    }
}
