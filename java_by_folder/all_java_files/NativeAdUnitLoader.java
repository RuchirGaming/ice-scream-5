package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.AdRequest;
import com.yandex.mobile.ads.impl.aoe;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeAdUnitLoader {
    private final x a;
    private final Context b;

    public NativeAdUnitLoader(Context context, NativeAdLoaderConfiguration nativeAdLoaderConfiguration) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = new x(applicationContext, nativeAdLoaderConfiguration);
    }

    public void setNativeAdUnitLoadListener(NativeAdUnitLoadListener nativeAdUnitLoadListener) {
        this.a.a(nativeAdUnitLoadListener);
    }

    public void loadAdUnit(AdRequest adRequest) {
        this.a.a(new aoe(this.b), com.yandex.mobile.ads.impl.ak.AD_UNIT, com.yandex.mobile.ads.impl.al.AD, adRequest);
    }

    public void cancelLoading() {
        this.a.a();
    }
}
