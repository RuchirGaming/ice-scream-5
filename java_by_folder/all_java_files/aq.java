package com.my.target;

import android.view.View;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface aq {
    void a(View view, List<View> list, int i, MediaAdView mediaAdView);

    String ad();

    float ae();

    NativePromoBanner af();

    void setMediaListener(NativeAd.NativeAdMediaListener nativeAdMediaListener);

    void unregisterView();
}
