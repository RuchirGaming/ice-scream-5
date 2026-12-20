package com.ironsource.adapters.adcolony;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdOptions;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyReward;
import com.adcolony.sdk.AdColonyRewardListener;
import com.adcolony.sdk.AdColonyZone;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class AdColonyAdapter extends AbstractAdapter {
    private static final String GitHash = "3731b3643";
    private static final String META_DATA_ADCOLONY_COPPA = "AdColony_COPPA";
    private static final String VERSION = "4.3.7";
    private final String ADM;
    private final String ALL_ZONE_IDS;
    private final String APP_ID;
    private final String ZONE_ID;
    private AdColonyInterstitialListener mAdColonyInterstitialListener;
    private AdColonyRewardListener mAdColonyRewardListener;
    private AdColonyInterstitialListener mAdColonyRewardedVideoListener;
    private ConcurrentHashMap<String, AdColonyAdView> mZoneIdToBannerAdView;
    private ConcurrentHashMap<String, IronSourceBannerLayout> mZoneIdToBannerLayout;
    private ConcurrentHashMap<String, BannerSmashListener> mZoneIdToBannerListener;
    private ConcurrentHashMap<String, InterstitialSmashListener> mZoneIdToIsListener;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mZoneIdToRvListener;
    private ConcurrentHashMap<String, AdColonyInterstitial> mZoneToAdMap;
    private static AtomicBoolean mAlreadyInitiated = new AtomicBoolean(false);
    private static AdColonyAppOptions mAdColonyOptions = new AdColonyAppOptions();

    private interface ResultListener {
        void onFail(IronSourceError ironSourceError);

        void onSuccess();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "4.3.7";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public boolean shouldBindBannerViewOnReload() {
        return true;
    }

    public static AdColonyAdapter startAdapter(String str) {
        return new AdColonyAdapter(str);
    }

    private AdColonyAdapter(String str) {
        super(str);
        this.APP_ID = InneractiveMediationDefs.REMOTE_KEY_APP_ID;
        this.ZONE_ID = "zoneId";
        this.ALL_ZONE_IDS = "zoneIds";
        this.ADM = "adm";
        this.mZoneToAdMap = new ConcurrentHashMap<>();
        this.mZoneIdToBannerAdView = new ConcurrentHashMap<>();
        this.mZoneIdToRvListener = new ConcurrentHashMap<>();
        this.mZoneIdToIsListener = new ConcurrentHashMap<>();
        this.mZoneIdToBannerListener = new ConcurrentHashMap<>();
        this.mZoneIdToBannerLayout = new ConcurrentHashMap<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        IntegrationData integrationData = new IntegrationData("AdColony", "4.3.7");
        integrationData.activities = new String[]{"com.adcolony.sdk.AdColonyInterstitialActivity", "com.adcolony.sdk.AdColonyAdViewActivity"};
        return integrationData;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return AdColony.getSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z) {
        mAdColonyOptions.setPrivacyConsentString(AdColonyAppOptions.GDPR, z ? "1" : "0");
        mAdColonyOptions.setPrivacyFrameworkRequired(AdColonyAppOptions.GDPR, true);
        if (mAlreadyInitiated.get()) {
            IronLog.ADAPTER_API.verbose("consent = " + z);
            AdColony.setAppOptions(mAdColonyOptions);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMetaData(String str, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        String str2 = list.get(0);
        IronLog.ADAPTER_API.verbose("key = " + str + ", value = " + str2);
        if (MetaDataUtils.isValidCCPAMetaData(str, str2)) {
            setCCPAValue(str2);
        } else if (isCOPPAMetaData(str)) {
            String valueForType = MetaDataUtils.formatValueForType(str2, MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN);
            if (valueForType.length() > 0) {
                setCOPPAValue(valueForType);
            }
        }
    }

    private boolean isCOPPAMetaData(String str) {
        return str.equalsIgnoreCase(META_DATA_ADCOLONY_COPPA);
    }

    private void setCCPAValue(String str) {
        String str2 = MetaDataUtils.getMetaDataBooleanValue(str) ^ true ? "1" : "0";
        IronLog.ADAPTER_API.verbose("value = " + str + "consentString = " + str2);
        mAdColonyOptions.setPrivacyFrameworkRequired(AdColonyAppOptions.CCPA, true).setPrivacyConsentString(AdColonyAppOptions.CCPA, str2);
        if (mAlreadyInitiated.get()) {
            IronLog.ADAPTER_API.verbose("consent = " + str2);
            AdColony.setAppOptions(mAdColonyOptions);
        }
    }

    private void setCOPPAValue(String str) {
        IronLog.ADAPTER_API.verbose("value = " + str);
        boolean metaDataBooleanValue = MetaDataUtils.getMetaDataBooleanValue(str);
        mAdColonyOptions.setPrivacyFrameworkRequired(AdColonyAppOptions.COPPA, metaDataBooleanValue);
        if (mAlreadyInitiated.get()) {
            IronLog.ADAPTER_API.verbose("coppa = " + metaDataBooleanValue);
            AdColony.setAppOptions(mAdColonyOptions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init(String str, String str2, String[] strArr) {
        if (mAlreadyInitiated.compareAndSet(false, true)) {
            IronLog.ADAPTER_API.verbose("appId = " + str2);
            if (!TextUtils.isEmpty(str)) {
                IronLog.ADAPTER_API.verbose("setUserID to " + str);
                mAdColonyOptions.setUserID(str);
            }
            AdColony.configure(ContextProvider.getInstance().getCurrentActiveActivity(), mAdColonyOptions, str2, strArr);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initRewardedVideoForBidding(String str, String str2, JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        initRewardedVideoInternal(jSONObject, str2, true, rewardedVideoSmashListener, new ResultListener() { // from class: com.ironsource.adapters.adcolony.AdColonyAdapter.1
            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onSuccess() {
                rewardedVideoSmashListener.onRewardedVideoInitSuccess();
            }

            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                rewardedVideoSmashListener.onRewardedVideoInitFailed(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        initRewardedVideoInternal(jSONObject, str2, true, rewardedVideoSmashListener, new ResultListener() { // from class: com.ironsource.adapters.adcolony.AdColonyAdapter.2
            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onSuccess() {
                AdColonyAdapter.this.loadRewardedVideoInternal(jSONObject.optString("zoneId"));
            }

            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        });
    }

    private void initRewardedVideoInternal(final JSONObject jSONObject, final String str, boolean z, final RewardedVideoSmashListener rewardedVideoSmashListener, final ResultListener resultListener) {
        validateInitParams(jSONObject, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, new ResultListener() { // from class: com.ironsource.adapters.adcolony.AdColonyAdapter.3
            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onSuccess() {
                try {
                    String strOptString = jSONObject.optString(InneractiveMediationDefs.REMOTE_KEY_APP_ID);
                    String strOptString2 = jSONObject.optString("zoneId");
                    String strOptString3 = jSONObject.optString("zoneIds");
                    AdColonyAdapter.this.mZoneIdToRvListener.put(strOptString2, rewardedVideoSmashListener);
                    AdColonyAdapter.this.init(str, strOptString, strOptString3.split(","));
                    resultListener.onSuccess();
                } catch (Exception e) {
                    IronLog.INTERNAL.error("exception while trying to init rv " + e);
                    resultListener.onFail(ErrorBuilder.buildInitFailedError(e.getMessage(), IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                }
            }

            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                resultListener.onFail(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadRewardedVideoForBidding(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener, String str) {
        loadRewardedVideoInternalForBidding(jSONObject.optString("zoneId"), str);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        loadRewardedVideoInternal(jSONObject.optString("zoneId"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadRewardedVideoInternal(String str) {
        IronLog.ADAPTER_API.verbose("loading reward video with zone id " + str);
        AdColony.requestInterstitial(str, getRewardedVideoListener());
    }

    private void loadRewardedVideoInternalForBidding(String str, String str2) {
        IronLog.ADAPTER_API.verbose("loading reward video with zone id " + str);
        AdColony.requestInterstitial(str, getRewardedVideoListener(), new AdColonyAdOptions().setOption("adm", str2));
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        try {
            String strOptString = jSONObject.optString("zoneId");
            AdColonyInterstitial adColonyInterstitial = this.mZoneToAdMap.get(strOptString);
            if (adColonyInterstitial != null && !adColonyInterstitial.isExpired()) {
                IronLog.ADAPTER_API.verbose("show zoneId =" + strOptString);
                AdColony.setRewardListener(getRewardListener());
                adColonyInterstitial.show();
            } else {
                IronLog.INTERNAL.error("ad is expired");
                rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception while trying to show ad " + e);
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("zoneId");
            if (TextUtils.isEmpty(strOptString) || this.mZoneToAdMap.get(strOptString) == null) {
                return false;
            }
            boolean z = !this.mZoneToAdMap.get(strOptString).isExpired();
            IronLog.ADAPTER_API.verbose("isRewardedVideoAvailable=" + z);
            return z;
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception = " + e);
            return false;
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initInterstitialForBidding(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        initInterstitialInternal(str, str2, true, jSONObject, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        initInterstitialInternal(str, str2, false, jSONObject, interstitialSmashListener);
    }

    private void initInterstitialInternal(String str, final String str2, boolean z, final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        validateInitParams(jSONObject, "Interstitial", new ResultListener() { // from class: com.ironsource.adapters.adcolony.AdColonyAdapter.4
            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onSuccess() {
                try {
                    String strOptString = jSONObject.optString(InneractiveMediationDefs.REMOTE_KEY_APP_ID);
                    jSONObject.optString("zoneId");
                    String strOptString2 = jSONObject.optString("zoneIds");
                    AdColonyAdapter.this.mZoneIdToIsListener.put(jSONObject.optString("zoneId"), interstitialSmashListener);
                    AdColonyAdapter.this.init(str2, strOptString, strOptString2.split(","));
                    interstitialSmashListener.onInterstitialInitSuccess();
                } catch (Exception e) {
                    IronLog.INTERNAL.error("exception while trying to init IS " + e);
                    e.printStackTrace();
                }
            }

            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params", "Interstitial"));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadInterstitialForBidding(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, String str) {
        IronLog.ADAPTER_API.verbose("");
        loadInterstitialInternalForBidding(jSONObject, interstitialSmashListener, str);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        loadInterstitialInternal(jSONObject, interstitialSmashListener);
    }

    private void loadInterstitialInternal(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        try {
            String strOptString = jSONObject.optString("zoneId");
            IronLog.ADAPTER_API.verbose("loading interstitial with zone id " + strOptString);
            AdColony.requestInterstitial(strOptString, getInterstitialListener());
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception while trying to load IS ad " + e);
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    private void loadInterstitialInternalForBidding(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, String str) {
        try {
            String strOptString = jSONObject.optString("zoneId");
            IronLog.ADAPTER_API.verbose("loading interstitial with zone id " + strOptString);
            AdColony.requestInterstitial(strOptString, getInterstitialListener(), new AdColonyAdOptions().setOption("adm", str));
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception while trying to load IS for bidding ad " + e);
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        try {
            String strOptString = jSONObject.optString("zoneId");
            AdColonyInterstitial adColonyInterstitial = this.mZoneToAdMap.get(strOptString);
            if (adColonyInterstitial != null && !adColonyInterstitial.isExpired()) {
                IronLog.ADAPTER_API.verbose("show zoneId =" + strOptString);
                adColonyInterstitial.show();
            } else {
                IronLog.INTERNAL.error("ad is expired");
                interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
            }
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception while trying to show ad " + e);
            e.printStackTrace();
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject jSONObject) {
        try {
            AdColonyInterstitial adColonyInterstitial = this.mZoneToAdMap.get(jSONObject.optString("zoneId"));
            return (adColonyInterstitial == null || adColonyInterstitial.isExpired()) ? false : true;
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception = " + e);
            return false;
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void initBanners(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        initBannersInternal(str2, jSONObject, bannerSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initBannerForBidding(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        initBannersInternal(str2, jSONObject, bannerSmashListener);
    }

    private void initBannersInternal(final String str, final JSONObject jSONObject, final BannerSmashListener bannerSmashListener) {
        validateInitParams(jSONObject, IronSourceConstants.BANNER_AD_UNIT, new ResultListener() { // from class: com.ironsource.adapters.adcolony.AdColonyAdapter.5
            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onSuccess() {
                try {
                    String strOptString = jSONObject.optString(InneractiveMediationDefs.REMOTE_KEY_APP_ID);
                    AdColonyAdapter.this.mZoneIdToBannerListener.put(jSONObject.optString("zoneId"), bannerSmashListener);
                    AdColonyAdapter.this.init(str, strOptString, jSONObject.optString("zoneIds").split(","));
                    bannerSmashListener.onBannerInitSuccess();
                } catch (Exception e) {
                    IronLog.INTERNAL.error("exception while trying to init banner " + e);
                    e.printStackTrace();
                }
            }

            @Override // com.ironsource.adapters.adcolony.AdColonyAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params", IronSourceConstants.BANNER_AD_UNIT));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void loadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        loadBannerInternal(ironSourceBannerLayout, jSONObject, bannerSmashListener, null);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadBannerForBidding(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener, String str) {
        IronLog.ADAPTER_API.verbose("");
        loadBannerInternal(ironSourceBannerLayout, jSONObject, bannerSmashListener, new AdColonyAdOptions().setOption("adm", str));
    }

    private void loadBannerInternal(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener, AdColonyAdOptions adColonyAdOptions) {
        try {
            String strOptString = jSONObject.optString("zoneId");
            if (TextUtils.isEmpty(strOptString)) {
                IronLog.INTERNAL.error("error - missing param zoneId");
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(IronSourceConstants.BANNER_AD_UNIT, getProviderName(), "missing param = " + strOptString));
                return;
            }
            if (!isBannerSizeSupported(ironSourceBannerLayout.getSize())) {
                IronLog.INTERNAL.error("loadBanner - size not supported, size = " + ironSourceBannerLayout.getSize().getDescription());
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getProviderName()));
                return;
            }
            this.mZoneIdToBannerListener.put(strOptString, bannerSmashListener);
            this.mZoneIdToBannerLayout.put(strOptString, ironSourceBannerLayout);
            AdColonyAdSize bannerSize = getBannerSize(ironSourceBannerLayout.getSize());
            IronLog.ADAPTER_API.verbose("loading banner with zone id " + strOptString);
            AdColony.requestAdView(strOptString, getBannerListener(), bannerSize, adColonyAdOptions);
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception while trying to load banner ad " + e);
            e.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getBannerBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void reloadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String strOptString = jSONObject.optString("zoneId");
        IronLog.ADAPTER_API.verbose("zoneId = " + strOptString);
        BannerSmashListener bannerSmashListener2 = this.mZoneIdToBannerListener.get(strOptString);
        if (bannerSmashListener2 != null) {
            IronSourceBannerLayout ironSourceBannerLayout2 = this.mZoneIdToBannerLayout.get(strOptString);
            if (ironSourceBannerLayout2 == null || ironSourceBannerLayout2.getSize() == null) {
                IronLog.INTERNAL.error("error - missing data banner layout for zoneId = " + strOptString);
                bannerSmashListener2.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(IronSourceConstants.BANNER_AD_UNIT, getProviderName(), "missing param = " + strOptString));
                return;
            }
            loadBanner(ironSourceBannerLayout2, jSONObject, bannerSmashListener2);
            return;
        }
        IronLog.INTERNAL.error("error - missing listener for zoneId = " + strOptString);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void destroyBanner(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("zoneId");
        IronLog.ADAPTER_API.verbose("zoneId = " + strOptString);
        this.mZoneIdToBannerListener.remove(strOptString);
        this.mZoneIdToBannerLayout.remove(strOptString);
        AdColonyAdView adColonyAdView = this.mZoneIdToBannerAdView.get(strOptString);
        if (adColonyAdView != null) {
            adColonyAdView.destroy();
            this.mZoneIdToBannerAdView.remove(strOptString);
        }
    }

    private class AdColonyRewardedVideoAdUnitListener extends AdColonyInterstitialListener {
        public AdColonyRewardedVideoAdUnitListener() {
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            if (adColonyInterstitial == null || TextUtils.isEmpty(adColonyInterstitial.getZoneID())) {
                return;
            }
            AdColonyAdapter.this.mZoneToAdMap.put(adColonyInterstitial.getZoneID(), adColonyInterstitial);
            if (AdColonyAdapter.this.mZoneIdToRvListener.containsKey(adColonyInterstitial.getZoneID())) {
                ((RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyInterstitial.getZoneID())).onRewardedVideoAvailabilityChanged(true);
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onRequestNotFilled(AdColonyZone adColonyZone) {
            IronLog.ADAPTER_CALLBACK.verbose("zone = " + adColonyZone.getZoneID());
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyZone.getZoneID());
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Request Not Filled"));
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onOpened(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyInterstitial.getZoneID());
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdOpened();
                rewardedVideoSmashListener.onRewardedVideoAdStarted();
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onClosed(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyInterstitial.getZoneID());
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdEnded();
                rewardedVideoSmashListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onClicked(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyInterstitial.getZoneID());
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdClicked();
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onExpiring(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("rewarded video expired for " + adColonyInterstitial.getZoneID());
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyInterstitial.getZoneID());
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(IronSourceError.ERROR_RV_EXPIRED_ADS, "ads are expired"));
            }
        }
    }

    private class AdColonyRewardAdUnitListener implements AdColonyRewardListener {
        public AdColonyRewardAdUnitListener() {
        }

        @Override // com.adcolony.sdk.AdColonyRewardListener
        public void onReward(AdColonyReward adColonyReward) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyReward.success() = " + adColonyReward.success());
            try {
                RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) AdColonyAdapter.this.mZoneIdToRvListener.get(adColonyReward.getZoneID());
                if (!adColonyReward.success() || rewardedVideoSmashListener == null) {
                    return;
                }
                rewardedVideoSmashListener.onRewardedVideoAdRewarded();
            } catch (Throwable th) {
                IronLog.ADAPTER_CALLBACK.error("e = " + th);
            }
        }
    }

    private class AdColonyInterstitialAdUnitListener extends AdColonyInterstitialListener {
        public AdColonyInterstitialAdUnitListener() {
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            if (adColonyInterstitial != null && !TextUtils.isEmpty(adColonyInterstitial.getZoneID())) {
                AdColonyAdapter.this.mZoneToAdMap.put(adColonyInterstitial.getZoneID(), adColonyInterstitial);
            }
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) AdColonyAdapter.this.mZoneIdToIsListener.get(adColonyInterstitial.getZoneID());
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdReady();
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onRequestNotFilled(AdColonyZone adColonyZone) {
            IronLog.ADAPTER_CALLBACK.verbose("zone.getZoneID() = " + adColonyZone.getZoneID());
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) AdColonyAdapter.this.mZoneIdToIsListener.get(adColonyZone.getZoneID());
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Request Not Filled"));
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onOpened(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) AdColonyAdapter.this.mZoneIdToIsListener.get(adColonyInterstitial.getZoneID());
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdOpened();
                interstitialSmashListener.onInterstitialAdShowSucceeded();
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onClosed(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) AdColonyAdapter.this.mZoneIdToIsListener.get(adColonyInterstitial.getZoneID());
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdClosed();
                if (AdColonyAdapter.this.mZoneToAdMap.containsKey(adColonyInterstitial.getZoneID())) {
                    AdColonyAdapter.this.mZoneToAdMap.remove(adColonyInterstitial.getZoneID());
                }
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onClicked(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyInterstitial.getZoneID() = " + adColonyInterstitial.getZoneID());
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) AdColonyAdapter.this.mZoneIdToIsListener.get(adColonyInterstitial.getZoneID());
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdClicked();
            }
        }

        @Override // com.adcolony.sdk.AdColonyInterstitialListener
        public void onExpiring(AdColonyInterstitial adColonyInterstitial) {
            IronLog.ADAPTER_CALLBACK.verbose("interstitial expired for " + adColonyInterstitial.getZoneID());
        }
    }

    private class AdColonyBannerAdUnitListener extends AdColonyAdViewListener {
        public AdColonyBannerAdUnitListener() {
        }

        @Override // com.adcolony.sdk.AdColonyAdViewListener
        public void onRequestFilled(AdColonyAdView adColonyAdView) {
            String zoneId = adColonyAdView.getZoneId();
            IronLog.ADAPTER_CALLBACK.verbose("zoneId = " + zoneId);
            IronSourceBannerLayout ironSourceBannerLayout = (IronSourceBannerLayout) AdColonyAdapter.this.mZoneIdToBannerLayout.get(zoneId);
            if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
                IronLog.INTERNAL.error("banner layout is null");
                return;
            }
            if (!TextUtils.isEmpty(zoneId)) {
                AdColonyAdapter.this.mZoneIdToBannerAdView.put(zoneId, adColonyAdView);
            }
            BannerSmashListener bannerSmashListener = (BannerSmashListener) AdColonyAdapter.this.mZoneIdToBannerListener.get(zoneId);
            if (bannerSmashListener != null) {
                View view = (View) AdColonyAdapter.this.mZoneIdToBannerAdView.get(zoneId);
                AdColonyAdapter adColonyAdapter = AdColonyAdapter.this;
                bannerSmashListener.onBannerAdLoaded(view, adColonyAdapter.getBannerLayoutParams(((IronSourceBannerLayout) adColonyAdapter.mZoneIdToBannerLayout.get(zoneId)).getSize()));
            }
        }

        @Override // com.adcolony.sdk.AdColonyAdViewListener
        public void onRequestNotFilled(AdColonyZone adColonyZone) {
            IronLog.ADAPTER_CALLBACK.verbose("zone.getZoneID() = " + adColonyZone.getZoneID());
            BannerSmashListener bannerSmashListener = (BannerSmashListener) AdColonyAdapter.this.mZoneIdToBannerListener.get(adColonyZone.getZoneID());
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Request Not Filled"));
            }
        }

        @Override // com.adcolony.sdk.AdColonyAdViewListener
        public void onLeftApplication(AdColonyAdView adColonyAdView) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyAdView.getZoneId() = " + adColonyAdView.getZoneId());
            BannerSmashListener bannerSmashListener = (BannerSmashListener) AdColonyAdapter.this.mZoneIdToBannerListener.get(adColonyAdView.getZoneId());
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLeftApplication();
            }
        }

        @Override // com.adcolony.sdk.AdColonyAdViewListener
        public void onClicked(AdColonyAdView adColonyAdView) {
            IronLog.ADAPTER_CALLBACK.verbose("adColonyAdView.getZoneId() = " + adColonyAdView.getZoneId());
            BannerSmashListener bannerSmashListener = (BannerSmashListener) AdColonyAdapter.this.mZoneIdToBannerListener.get(adColonyAdView.getZoneId());
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdClicked();
            }
        }
    }

    private AdColonyInterstitialListener getRewardedVideoListener() {
        if (this.mAdColonyRewardedVideoListener == null) {
            this.mAdColonyRewardedVideoListener = new AdColonyRewardedVideoAdUnitListener();
        }
        return this.mAdColonyRewardedVideoListener;
    }

    private AdColonyRewardListener getRewardListener() {
        if (this.mAdColonyRewardListener == null) {
            this.mAdColonyRewardListener = new AdColonyRewardAdUnitListener();
        }
        return this.mAdColonyRewardListener;
    }

    private AdColonyInterstitialListener getInterstitialListener() {
        if (this.mAdColonyInterstitialListener == null) {
            this.mAdColonyInterstitialListener = new AdColonyInterstitialAdUnitListener();
        }
        return this.mAdColonyInterstitialListener;
    }

    private AdColonyAdViewListener getBannerListener() {
        return new AdColonyBannerAdUnitListener();
    }

    private void validateInitParams(JSONObject jSONObject, String str, ResultListener resultListener) {
        String strOptString = jSONObject.optString(InneractiveMediationDefs.REMOTE_KEY_APP_ID);
        String strOptString2 = jSONObject.optString("zoneId");
        String strOptString3 = jSONObject.optString("zoneIds");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("error - missing param = appID");
            resultListener.onFail(ErrorBuilder.buildInitFailedError("missing param = appID", str));
        } else if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error("error - missing param = zoneId");
            resultListener.onFail(ErrorBuilder.buildInitFailedError("missing param = zoneId", str));
        } else if (TextUtils.isEmpty(strOptString3)) {
            IronLog.INTERNAL.error("error - missing param = zoneIds");
            resultListener.onFail(ErrorBuilder.buildInitFailedError("missing param = zoneIds", str));
        } else {
            resultListener.onSuccess();
        }
    }

    private Map<String, Object> getBiddingData() {
        String strCollectSignals = AdColony.collectSignals();
        if (TextUtils.isEmpty(strCollectSignals)) {
            strCollectSignals = "";
        }
        String coreSDKVersion = getCoreSDKVersion();
        IronLog.ADAPTER_API.verbose("token = " + strCollectSignals);
        IronLog.ADAPTER_API.verbose("sdkVersion = " + coreSDKVersion);
        HashMap map = new HashMap();
        map.put(GeneralPropertiesWorker.SDK_VERSION, coreSDKVersion);
        map.put(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY, strCollectSignals);
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    private boolean isBannerSizeSupported(ISBannerSize iSBannerSize) {
        byte b;
        switch (iSBannerSize.getDescription()) {
            case "RECTANGLE":
                b = 2;
                break;
            case "LARGE":
                b = 1;
                break;
            case "SMART":
                b = 3;
                break;
            case "BANNER":
                b = 0;
                break;
            case "CUSTOM":
                b = 4;
                break;
            default:
                b = -1;
                break;
        }
        return b == 0 || b == 1 || b == 2 || b == 3 || b == 4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    private AdColonyAdSize getBannerSize(ISBannerSize iSBannerSize) {
        byte b;
        switch (iSBannerSize.getDescription()) {
            case "RECTANGLE":
                b = 2;
                break;
            case "LARGE":
                b = 1;
                break;
            case "SMART":
                b = 3;
                break;
            case "BANNER":
                b = 0;
                break;
            case "CUSTOM":
                b = 4;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            return AdColonyAdSize.BANNER;
        }
        if (b == 2) {
            return AdColonyAdSize.MEDIUM_RECTANGLE;
        }
        if (b == 3) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getCurrentActiveActivity()) ? AdColonyAdSize.LEADERBOARD : AdColonyAdSize.BANNER;
        }
        if (b != 4) {
            return null;
        }
        return new AdColonyAdSize(iSBannerSize.getWidth(), iSBannerSize.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public FrameLayout.LayoutParams getBannerLayoutParams(ISBannerSize iSBannerSize) {
        byte b = 0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        String description = iSBannerSize.getDescription();
        switch (description.hashCode()) {
            case -387072689:
                if (!description.equals("RECTANGLE")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 72205083:
                if (!description.equals("LARGE")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 79011241:
                if (!description.equals("SMART")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 1951953708:
                if (!description.equals("BANNER")) {
                    b = -1;
                }
                break;
            case 1999208305:
                if (!description.equals("CUSTOM")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 320), AdapterUtils.dpToPixels(currentActiveActivity, 50));
        } else if (b == 2) {
            layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 300), AdapterUtils.dpToPixels(currentActiveActivity, 250));
        } else if (b != 3) {
            if (b == 4) {
                layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, iSBannerSize.getWidth()), AdapterUtils.dpToPixels(currentActiveActivity, iSBannerSize.getHeight()));
            }
        } else if (AdapterUtils.isLargeScreen(currentActiveActivity)) {
            layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 728), AdapterUtils.dpToPixels(currentActiveActivity, 90));
        } else {
            layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 320), AdapterUtils.dpToPixels(currentActiveActivity, 50));
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }
}
