package com.ironsource.mediationsdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface INetworkInitCallbackListener {
    void onNetworkInitCallbackFailed(String str);

    void onNetworkInitCallbackLoadSuccess(String str);

    void onNetworkInitCallbackSuccess();
}
