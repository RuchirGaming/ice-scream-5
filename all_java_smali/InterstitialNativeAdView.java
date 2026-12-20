package com.yandex.mobile.ads.interstitial.template;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.nativeads.bg;
import com.yandex.mobile.ads.nativeads.v;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InterstitialNativeAdView extends v<bg> {
    public InterstitialNativeAdView(Context context) {
        super(context);
    }

    public InterstitialNativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InterstitialNativeAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final TextView a() {
        return (TextView) findViewById(R.id.call_to_action);
    }
}
