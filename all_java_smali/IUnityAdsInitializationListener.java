package com.unity3d.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IUnityAdsInitializationListener {
    void onInitializationComplete();

    void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str);
}
