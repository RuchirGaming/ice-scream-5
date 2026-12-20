package com.google.ads.mediation.unity;

import android.content.Context;
import com.adcolony.sdk.AdColonyAppOptions;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class UnityInitializer {
    private static UnityInitializer unityInitializerInstance;

    static synchronized UnityInitializer getInstance() {
        if (unityInitializerInstance == null) {
            unityInitializerInstance = new UnityInitializer();
        }
        return unityInitializerInstance;
    }

    public void initializeUnityAds(Context context, String gameId, IUnityAdsInitializationListener initializationListener) {
        if (UnityAds.isInitialized()) {
            initializationListener.onInitializationComplete();
            return;
        }
        MediationMetaData mediationMetaData = new MediationMetaData(context);
        mediationMetaData.setName(AdColonyAppOptions.ADMOB);
        mediationMetaData.setVersion("3.7.2");
        mediationMetaData.set(TapjoyConstants.TJC_ADAPTER_VERSION, UnityAds.getVersion());
        mediationMetaData.commit();
        UnityAds.initialize(context, gameId, false, true, initializationListener);
    }
}
