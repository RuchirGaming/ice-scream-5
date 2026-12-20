package com.ironsource.adapters.vungle;

import com.ironsource.mediationsdk.logger.IronLog;
import com.vungle.warren.InitCallback;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.VungleNativeAd;
import com.vungle.warren.error.VungleException;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class VungleSingletonAdapter implements InitCallback, VungleBannerListener.BannerListener, VungleInterstitialLoadListener.InterstitialListener, VungleInterstitialPlayListener.InterstitialListener, VungleRewardedVideoLoadListener.RewardedVideoListener, VungleRewardedVideoPlayListener.RewardedVideoListener {
    private static VungleSingletonAdapter mInstance;
    private WeakReference<VungleAdapter> mInitAdapter = null;
    private ConcurrentHashMap<String, WeakReference<VungleAdapter>> mRewardedVideoListeners = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, WeakReference<VungleAdapter>> mInterstitialListeners = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, WeakReference<VungleAdapter>> mBannerListeners = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, VungleBanner> mPlacementIdToBannerAd = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, VungleNativeAd> mPlacementIdToBannerRectangleAd = new ConcurrentHashMap<>();

    private VungleSingletonAdapter() {
    }

    static synchronized VungleSingletonAdapter getInstance() {
        if (mInstance == null) {
            mInstance = new VungleSingletonAdapter();
        }
        return mInstance;
    }

    void addRewardedVideoListener(String str, WeakReference<VungleAdapter> weakReference) {
        this.mRewardedVideoListeners.put(str, weakReference);
    }

    VungleRewardedVideoLoadListener createRewardedVideoLoadListener() {
        return new VungleRewardedVideoLoadListener(this);
    }

    VungleRewardedVideoPlayListener createRewardedVideoPlayListener() {
        return new VungleRewardedVideoPlayListener(this);
    }

    void addInterstitialListener(String str, WeakReference<VungleAdapter> weakReference) {
        this.mInterstitialListeners.put(str, weakReference);
    }

    VungleInterstitialLoadListener createInterstitialLoadListener() {
        return new VungleInterstitialLoadListener(this);
    }

    VungleInterstitialPlayListener createInterstitialPlayListener() {
        return new VungleInterstitialPlayListener(this);
    }

    void addBannerListener(String str, WeakReference<VungleAdapter> weakReference) {
        this.mBannerListeners.put(str, weakReference);
    }

    VungleBannerListener createBannerListener() {
        return new VungleBannerListener(this);
    }

    void addBannerAdView(String str, VungleBanner vungleBanner) {
        this.mPlacementIdToBannerAd.put(str, vungleBanner);
    }

    void addBannerRectangleAdView(String str, VungleNativeAd vungleNativeAd) {
        this.mPlacementIdToBannerRectangleAd.put(str, vungleNativeAd);
    }

    VungleBanner getBannerAdView(String str) {
        return this.mPlacementIdToBannerAd.get(str);
    }

    VungleNativeAd getBannerRectangleAdView(String str) {
        return this.mPlacementIdToBannerRectangleAd.get(str);
    }

    void removeBannerAdView(String str) {
        this.mPlacementIdToBannerAd.remove(str);
    }

    void removeBannerRectangleAdView(String str) {
        this.mPlacementIdToBannerRectangleAd.remove(str);
    }

    void addFirstInitiator(WeakReference<VungleAdapter> weakReference) {
        this.mInitAdapter = weakReference;
    }

    @Override // com.vungle.warren.InitCallback
    public void onSuccess() {
        VungleAdapter vungleAdapter;
        WeakReference<VungleAdapter> weakReference = this.mInitAdapter;
        if (weakReference != null && (vungleAdapter = weakReference.get()) != null) {
            vungleAdapter.onSuccess();
        }
        this.mInitAdapter = null;
    }

    @Override // com.vungle.warren.InitCallback
    public void onError(VungleException vungleException) {
        VungleAdapter vungleAdapter;
        WeakReference<VungleAdapter> weakReference = this.mInitAdapter;
        if (weakReference != null && (vungleAdapter = weakReference.get()) != null) {
            vungleAdapter.onError(vungleException);
        }
        this.mInitAdapter = null;
    }

    @Override // com.vungle.warren.InitCallback
    public void onAutoCacheAdAvailable(String str) {
        VungleAdapter vungleAdapter;
        WeakReference<VungleAdapter> weakReference = this.mInitAdapter;
        if (weakReference != null && (vungleAdapter = weakReference.get()) != null) {
            vungleAdapter.onAutoCacheAdAvailable(str);
        }
        this.mInitAdapter = null;
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerLoadSuccess(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mBannerListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onBannerLoadSuccess(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerError(String str, VungleException vungleException) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str + ", exception = " + vungleException);
        WeakReference<VungleAdapter> weakReference = this.mBannerListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onBannerError(str, vungleException);
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerClick(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mBannerListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onBannerClick(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerLeftApplication(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mBannerListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onBannerLeftApplication(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialLoadListener.InterstitialListener
    public void onInterstitialLoadSuccess(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mInterstitialListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onInterstitialLoadSuccess(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialLoadListener.InterstitialListener
    public void onInterstitialLoadError(String str, VungleException vungleException) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mInterstitialListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onInterstitialLoadError(str, vungleException);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialPlayError(String str, VungleException vungleException) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mInterstitialListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onInterstitialPlayError(str, vungleException);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdStart(String str) {
        IronLog.INTERNAL.verbose("placementId = " + str);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdEnd(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mInterstitialListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onInterstitialAdEnd(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdClick(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mInterstitialListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onInterstitialAdClick(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdViewed(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mInterstitialListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onInterstitialAdViewed(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoLoadListener.RewardedVideoListener
    public void onRewardedVideoLoadSuccess(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoLoadSuccess(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoLoadListener.RewardedVideoListener
    public void onRewardedVideoLoadError(String str, VungleException vungleException) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoLoadError(str, vungleException);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoShowError(String str, VungleException vungleException) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoShowError(str, vungleException);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdStart(String str) {
        IronLog.INTERNAL.verbose("placementId = " + str);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdViewed(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoAdViewed(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdEnd(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoAdEnd(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdClick(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoAdClick(str);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdRewarded(String str) {
        VungleAdapter vungleAdapter;
        IronLog.INTERNAL.verbose("placementId = " + str);
        WeakReference<VungleAdapter> weakReference = this.mRewardedVideoListeners.get(str);
        if (weakReference == null || (vungleAdapter = weakReference.get()) == null) {
            return;
        }
        vungleAdapter.onRewardedVideoAdRewarded(str);
    }
}
