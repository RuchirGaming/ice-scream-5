package com.unity3d.ads.purchasing;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IPurchasing {
    void onGetProductCatalog();

    void onGetPurchasingVersion();

    void onInitializePurchasing();

    void onPurchasingCommand(String str);
}
