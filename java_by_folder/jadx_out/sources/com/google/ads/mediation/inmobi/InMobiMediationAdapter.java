package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.VersionInfo;
import com.inmobi.sdk.InMobiSdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class InMobiMediationAdapter extends Adapter {
    static final int ERROR_AD_DISPLAY_FAILED = 106;
    static final int ERROR_AD_NOT_READY = 105;
    static final int ERROR_BANNER_SIZE_MISMATCH = 102;
    public static final String ERROR_DOMAIN = "com.google.ads.mediation.inmobi";
    static final int ERROR_INMOBI_FAILED_INITIALIZATION = 101;
    static final int ERROR_INMOBI_NOT_INITIALIZED = 104;
    static final int ERROR_INVALID_SERVER_PARAMETERS = 100;
    static final int ERROR_MALFORMED_IMAGE_URL = 108;
    static final int ERROR_MISSING_NATIVE_ASSETS = 107;
    static final int ERROR_NATIVE_ASSET_DOWNLOAD_FAILED = 109;
    static final int ERROR_NON_UNIFIED_NATIVE_REQUEST = 103;
    public static final String INMOBI_SDK_ERROR_DOMAIN = "com.inmobi.sdk";
    public static final String TAG = InMobiMediationAdapter.class.getSimpleName();
    static AtomicBoolean isSdkInitialized = new AtomicBoolean();
    private InMobiRewardedAd mInMobiRewarded;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = BuildConfig.VERSION_NAME.split("\\.");
        if (strArrSplit.length >= 4) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]));
        }
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", BuildConfig.VERSION_NAME));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getSDKVersionInfo() {
        String version = InMobiSdk.getVersion();
        String[] strArrSplit = version.split("\\.");
        if (strArrSplit.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", version));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, final InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list) {
        if (isSdkInitialized.get()) {
            initializationCompleteCallback.onInitializationSucceeded();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString("accountid");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            initializationCompleteCallback.onInitializationFailed(new AdError(100, "com.google.ads.mediation.inmobi", "Missing or Invalid Account ID.").getMessage());
            return;
        }
        String str = (String) hashSet.iterator().next();
        if (size > 1) {
            Log.w(TAG, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the InMobi SDK", "accountid", hashSet, str));
        }
        InMobiInitializer.getInstance().init(context, str, new InMobiInitializer.Listener(this) { // from class: com.google.ads.mediation.inmobi.InMobiMediationAdapter.1
            @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
            public void onInitializeSuccess() {
                InMobiMediationAdapter.isSdkInitialized.set(true);
                initializationCompleteCallback.onInitializationSucceeded();
            }

            @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
            public void onInitializeError(AdError adError) {
                initializationCompleteCallback.onInitializationFailed(adError.getMessage());
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        InMobiRewardedAd inMobiRewardedAd = new InMobiRewardedAd(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        this.mInMobiRewarded = inMobiRewardedAd;
        inMobiRewardedAd.load();
    }
}
