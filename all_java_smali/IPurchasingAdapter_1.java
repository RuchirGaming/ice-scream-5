package com.unity3d.services.purchasing.core;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface IPurchasingAdapter {
    void onPurchase(String str, ITransactionListener iTransactionListener, Map<String, Object> map);

    void retrieveProducts(IRetrieveProductsListener iRetrieveProductsListener);
}
