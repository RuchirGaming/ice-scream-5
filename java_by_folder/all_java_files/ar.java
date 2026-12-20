package com.my.target;

import android.view.View;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ar {
    String ad();

    float ae();

    NativeBanner ag();

    void registerView(View view, List<View> list, int i);

    void setMediaListener(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener);

    void unregisterView();
}
