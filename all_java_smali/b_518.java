package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.fo;
import com.yandex.mobile.ads.nativeads.NativeAdLoaderConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class b {
    private final Context a;

    b(Context context) {
        this.a = context.getApplicationContext();
    }

    final String a(int i, int i2) {
        int iA = fo.a(this.a, i);
        int iA2 = fo.a(this.a, i2);
        Integer.valueOf(i);
        Integer.valueOf(i2);
        Integer.valueOf(iA);
        Integer.valueOf(iA2);
        if (iA >= 320 || iA2 >= 240) {
            return NativeAdLoaderConfiguration.NATIVE_IMAGE_SIZE_LARGE;
        }
        return (iA >= 160 || iA2 >= 160) ? NativeAdLoaderConfiguration.NATIVE_IMAGE_SIZE_MEDIUM : NativeAdLoaderConfiguration.NATIVE_IMAGE_SIZE_SMALL;
    }
}
