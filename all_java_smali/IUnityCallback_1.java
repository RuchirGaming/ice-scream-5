package com.unity.purchasing.common;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IUnityCallback {
    void OnProductsRetrieved(String str);

    void OnPurchaseFailed(String str);

    void OnPurchaseSucceeded(String str, String str2, String str3);

    void OnSetupFailed(String str);
}
