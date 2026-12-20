package com.google.ads.mediation.vungle;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.vungle.mediation.VungleBannerAdapter;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.VungleNativeAd;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class VungleBannerAd {
    private static final String TAG = VungleBannerAd.class.getSimpleName();
    private WeakReference<VungleBannerAdapter> adapter;
    private String placementId;
    private VungleBanner vungleBanner;
    private VungleNativeAd vungleMRECBanner;

    public VungleBannerAd(String str, VungleBannerAdapter vungleBannerAdapter) {
        this.placementId = str;
        this.adapter = new WeakReference<>(vungleBannerAdapter);
    }

    public VungleBannerAdapter getAdapter() {
        return this.adapter.get();
    }

    public void setVungleBanner(VungleBanner vungleBanner) {
        this.vungleBanner = vungleBanner;
    }

    public void setVungleMRECBanner(VungleNativeAd vungleNativeAd) {
        this.vungleMRECBanner = vungleNativeAd;
    }

    public VungleBanner getVungleBanner() {
        return this.vungleBanner;
    }

    public VungleNativeAd getVungleMRECBanner() {
        return this.vungleMRECBanner;
    }

    public void attach() {
        RelativeLayout adLayout;
        View viewRenderNativeView;
        VungleBannerAdapter vungleBannerAdapter = this.adapter.get();
        if (vungleBannerAdapter == null || (adLayout = vungleBannerAdapter.getAdLayout()) == null) {
            return;
        }
        VungleBanner vungleBanner = this.vungleBanner;
        if (vungleBanner != null && vungleBanner.getParent() == null) {
            adLayout.addView(this.vungleBanner);
        }
        VungleNativeAd vungleNativeAd = this.vungleMRECBanner;
        if (vungleNativeAd == null || (viewRenderNativeView = vungleNativeAd.renderNativeView()) == null || viewRenderNativeView.getParent() != null) {
            return;
        }
        adLayout.addView(viewRenderNativeView);
    }

    public void detach() {
        View viewRenderNativeView;
        VungleBanner vungleBanner = this.vungleBanner;
        if (vungleBanner != null && vungleBanner.getParent() != null) {
            ((ViewGroup) this.vungleBanner.getParent()).removeView(this.vungleBanner);
        }
        VungleNativeAd vungleNativeAd = this.vungleMRECBanner;
        if (vungleNativeAd == null || (viewRenderNativeView = vungleNativeAd.renderNativeView()) == null || viewRenderNativeView.getParent() == null) {
            return;
        }
        ((ViewGroup) viewRenderNativeView.getParent()).removeView(viewRenderNativeView);
    }

    public void destroyAd() {
        if (this.vungleBanner != null) {
            Log.d(TAG, "Vungle banner adapter cleanUp: destroyAd # " + this.vungleBanner.hashCode());
            this.vungleBanner.destroyAd();
            this.vungleBanner = null;
        }
        if (this.vungleMRECBanner != null) {
            Log.d(TAG, "Vungle banner adapter cleanUp: finishDisplayingAd # " + this.vungleMRECBanner.hashCode());
            this.vungleMRECBanner.finishDisplayingAd();
            this.vungleMRECBanner = null;
        }
    }
}
