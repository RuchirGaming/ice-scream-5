package com.vungle.mediation;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.ads.mediation.vungle.VungleBannerAd;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VunglePlayAdCallback;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Banners;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.VungleNativeAd;
import com.vungle.warren.error.VungleException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class VungleBannerAdapter implements PlayAdCallback {
    private static final String TAG = VungleBannerAdapter.class.getSimpleName();
    private RelativeLayout adLayout;
    private final AdConfig mAdConfig;
    private final MediationBannerAdapter mediationAdapter;
    private MediationBannerListener mediationListener;
    private final String placementId;
    private final String uniqueRequestId;
    private VungleBannerAd vungleBannerAd;
    private boolean mPendingRequestBanner = false;
    private boolean mVisibility = true;
    private final LoadAdCallback mAdLoadCallback = new LoadAdCallback() { // from class: com.vungle.mediation.VungleBannerAdapter.3
        @Override // com.vungle.warren.LoadAdCallback
        public void onAdLoad(String str) {
            VungleBannerAdapter.this.createBanner();
        }

        @Override // com.vungle.warren.LoadAdCallback
        public void onError(String str, VungleException vungleException) {
            Log.d(VungleBannerAdapter.TAG, "Ad load failed:" + VungleBannerAdapter.this);
            VungleBannerAdapter.this.mVungleManager.removeActiveBannerAd(VungleBannerAdapter.this.placementId, VungleBannerAdapter.this.vungleBannerAd);
            if (!VungleBannerAdapter.this.mPendingRequestBanner || VungleBannerAdapter.this.mediationAdapter == null || VungleBannerAdapter.this.mediationListener == null) {
                return;
            }
            VungleBannerAdapter.this.mediationListener.onAdFailedToLoad(VungleBannerAdapter.this.mediationAdapter, 3);
        }
    };
    private final VungleManager mVungleManager = VungleManager.getInstance();

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdEnd(String str) {
    }

    @Override // com.vungle.warren.PlayAdCallback
    @Deprecated
    public void onAdEnd(String str, boolean z, boolean z2) {
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdRewarded(String str) {
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdViewed(String str) {
    }

    VungleBannerAdapter(String str, String str2, AdConfig adConfig, MediationBannerAdapter mediationBannerAdapter) {
        this.placementId = str;
        this.uniqueRequestId = str2;
        this.mAdConfig = adConfig;
        this.mediationAdapter = mediationBannerAdapter;
    }

    public String getUniqueRequestId() {
        return this.uniqueRequestId;
    }

    public RelativeLayout getAdLayout() {
        return this.adLayout;
    }

    public boolean isRequestPending() {
        return this.mPendingRequestBanner;
    }

    void requestBannerAd(Context context, String str, AdSize adSize, MediationBannerListener mediationBannerListener) {
        this.adLayout = new RelativeLayout(context) { // from class: com.vungle.mediation.VungleBannerAdapter.1
            @Override // android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                VungleBannerAdapter.this.attach();
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                VungleBannerAdapter.this.detach();
            }
        };
        int heightInPixels = adSize.getHeightInPixels(context);
        if (heightInPixels <= 0) {
            heightInPixels = Math.round(this.mAdConfig.getAdSize().getHeight() * context.getResources().getDisplayMetrics().density);
        }
        this.adLayout.setLayoutParams(new RelativeLayout.LayoutParams(adSize.getWidthInPixels(context), heightInPixels));
        this.mediationListener = mediationBannerListener;
        Log.d(TAG, "requestBannerAd: " + this);
        this.mPendingRequestBanner = true;
        VungleInitializer.getInstance().initialize(str, context.getApplicationContext(), new VungleInitializer.VungleInitializationListener() { // from class: com.vungle.mediation.VungleBannerAdapter.2
            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeSuccess() {
                VungleBannerAdapter.this.loadBanner();
            }

            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeError(String str2) {
                Log.d(VungleBannerAdapter.TAG, "SDK init failed: " + VungleBannerAdapter.this);
                VungleBannerAdapter.this.mVungleManager.removeActiveBannerAd(VungleBannerAdapter.this.placementId, VungleBannerAdapter.this.vungleBannerAd);
                if (!VungleBannerAdapter.this.mPendingRequestBanner || VungleBannerAdapter.this.mediationAdapter == null || VungleBannerAdapter.this.mediationListener == null) {
                    return;
                }
                VungleBannerAdapter.this.mediationListener.onAdFailedToLoad(VungleBannerAdapter.this.mediationAdapter, 0);
            }
        });
    }

    void destroy() {
        Log.d(TAG, "Vungle banner adapter destroy:" + this);
        this.mVisibility = false;
        this.mVungleManager.removeActiveBannerAd(this.placementId, this.vungleBannerAd);
        VungleBannerAd vungleBannerAd = this.vungleBannerAd;
        if (vungleBannerAd != null) {
            vungleBannerAd.detach();
            this.vungleBannerAd.destroyAd();
        }
        this.vungleBannerAd = null;
        this.mPendingRequestBanner = false;
    }

    void preCache() {
        if (AdConfig.AdSize.isBannerAdSize(this.mAdConfig.getAdSize())) {
            Banners.loadBanner(this.placementId, this.mAdConfig.getAdSize(), null);
        } else {
            Vungle.loadAd(this.placementId, null);
        }
    }

    void updateVisibility(boolean z) {
        VungleBannerAd vungleBannerAd = this.vungleBannerAd;
        if (vungleBannerAd == null) {
            return;
        }
        this.mVisibility = z;
        if (vungleBannerAd.getVungleBanner() != null) {
            this.vungleBannerAd.getVungleBanner().setAdVisibility(z);
        }
        if (this.vungleBannerAd.getVungleMRECBanner() != null) {
            this.vungleBannerAd.getVungleMRECBanner().setAdVisibility(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadBanner() {
        Log.d(TAG, "loadBanner: " + this);
        if (AdConfig.AdSize.isBannerAdSize(this.mAdConfig.getAdSize())) {
            Banners.loadBanner(this.placementId, this.mAdConfig.getAdSize(), this.mAdLoadCallback);
        } else {
            Vungle.loadAd(this.placementId, this.mAdLoadCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createBanner() {
        MediationBannerListener mediationBannerListener;
        MediationBannerListener mediationBannerListener2;
        MediationBannerListener mediationBannerListener3;
        MediationBannerListener mediationBannerListener4;
        Log.d(TAG, "create banner: " + this);
        if (this.mPendingRequestBanner) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14, -1);
            layoutParams.addRule(15, -1);
            VungleBannerAd vungleBannerAd = this.mVungleManager.getVungleBannerAd(this.placementId);
            this.vungleBannerAd = vungleBannerAd;
            VunglePlayAdCallback vunglePlayAdCallback = new VunglePlayAdCallback(this, this, vungleBannerAd);
            if (AdConfig.AdSize.isBannerAdSize(this.mAdConfig.getAdSize())) {
                VungleBanner banner = Banners.getBanner(this.placementId, this.mAdConfig.getAdSize(), vunglePlayAdCallback);
                if (banner != null) {
                    Log.d(TAG, "display banner:" + banner.hashCode() + this);
                    VungleBannerAd vungleBannerAd2 = this.vungleBannerAd;
                    if (vungleBannerAd2 != null) {
                        vungleBannerAd2.setVungleBanner(banner);
                    }
                    updateVisibility(this.mVisibility);
                    banner.setLayoutParams(layoutParams);
                    MediationBannerAdapter mediationBannerAdapter = this.mediationAdapter;
                    if (mediationBannerAdapter == null || (mediationBannerListener4 = this.mediationListener) == null) {
                        return;
                    }
                    mediationBannerListener4.onAdLoaded(mediationBannerAdapter);
                    return;
                }
                MediationBannerAdapter mediationBannerAdapter2 = this.mediationAdapter;
                if (mediationBannerAdapter2 == null || (mediationBannerListener3 = this.mediationListener) == null) {
                    return;
                }
                mediationBannerListener3.onAdFailedToLoad(mediationBannerAdapter2, 0);
                return;
            }
            VungleNativeAd nativeAd = Vungle.getNativeAd(this.placementId, this.mAdConfig, vunglePlayAdCallback);
            View viewRenderNativeView = nativeAd != null ? nativeAd.renderNativeView() : null;
            if (viewRenderNativeView != null) {
                Log.d(TAG, "display MREC:" + nativeAd.hashCode() + this);
                VungleBannerAd vungleBannerAd3 = this.vungleBannerAd;
                if (vungleBannerAd3 != null) {
                    vungleBannerAd3.setVungleMRECBanner(nativeAd);
                }
                updateVisibility(this.mVisibility);
                viewRenderNativeView.setLayoutParams(layoutParams);
                MediationBannerAdapter mediationBannerAdapter3 = this.mediationAdapter;
                if (mediationBannerAdapter3 == null || (mediationBannerListener2 = this.mediationListener) == null) {
                    return;
                }
                mediationBannerListener2.onAdLoaded(mediationBannerAdapter3);
                return;
            }
            MediationBannerAdapter mediationBannerAdapter4 = this.mediationAdapter;
            if (mediationBannerAdapter4 == null || (mediationBannerListener = this.mediationListener) == null) {
                return;
            }
            mediationBannerListener.onAdFailedToLoad(mediationBannerAdapter4, 0);
        }
    }

    public String toString() {
        return " [placementId=" + this.placementId + " # uniqueRequestId=" + this.uniqueRequestId + " # hashcode=" + hashCode() + "] ";
    }

    void attach() {
        VungleBannerAd vungleBannerAd = this.vungleBannerAd;
        if (vungleBannerAd != null) {
            vungleBannerAd.attach();
        }
    }

    void detach() {
        VungleBannerAd vungleBannerAd = this.vungleBannerAd;
        if (vungleBannerAd != null) {
            vungleBannerAd.detach();
        }
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdStart(String str) {
        preCache();
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdClick(String str) {
        MediationBannerListener mediationBannerListener;
        MediationBannerAdapter mediationBannerAdapter = this.mediationAdapter;
        if (mediationBannerAdapter == null || (mediationBannerListener = this.mediationListener) == null) {
            return;
        }
        mediationBannerListener.onAdClicked(mediationBannerAdapter);
        this.mediationListener.onAdOpened(this.mediationAdapter);
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdLeftApplication(String str) {
        MediationBannerListener mediationBannerListener;
        MediationBannerAdapter mediationBannerAdapter = this.mediationAdapter;
        if (mediationBannerAdapter == null || (mediationBannerListener = this.mediationListener) == null) {
            return;
        }
        mediationBannerListener.onAdLeftApplication(mediationBannerAdapter);
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onError(String str, VungleException vungleException) {
        MediationBannerListener mediationBannerListener;
        Log.w(TAG, "Failed to load ad from Vungle: " + vungleException.getLocalizedMessage() + ";" + this);
        MediationBannerAdapter mediationBannerAdapter = this.mediationAdapter;
        if (mediationBannerAdapter == null || (mediationBannerListener = this.mediationListener) == null) {
            return;
        }
        mediationBannerListener.onAdFailedToLoad(mediationBannerAdapter, vungleException.getExceptionCode());
    }
}
