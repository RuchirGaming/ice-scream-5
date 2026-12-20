package com.my.target.mediation;

import android.content.Context;
import android.view.View;
import com.my.target.nativeads.banners.NativePromoBanner;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface MediationNativeAdAdapter extends MediationAdapter {

    public interface MediationNativeAdListener {
        void onClick(MediationNativeAdAdapter mediationNativeAdAdapter);

        void onLoad(NativePromoBanner nativePromoBanner, MediationNativeAdAdapter mediationNativeAdAdapter);

        void onNoAd(String str, MediationNativeAdAdapter mediationNativeAdAdapter);

        void onShow(MediationNativeAdAdapter mediationNativeAdAdapter);

        void onVideoComplete(MediationNativeAdAdapter mediationNativeAdAdapter);

        void onVideoPause(MediationNativeAdAdapter mediationNativeAdAdapter);

        void onVideoPlay(MediationNativeAdAdapter mediationNativeAdAdapter);
    }

    View getMediaView(Context context);

    void load(MediationNativeAdConfig mediationNativeAdConfig, MediationNativeAdListener mediationNativeAdListener, Context context);

    void registerView(View view, List<View> list, int i);

    void unregisterView();
}
