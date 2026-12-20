package com.ironsource.sdk.listeners;

import com.ironsource.sdk.data.ISNError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface OnNetworkSDKInitListener {
    void onFail(ISNError iSNError);

    void onSuccess();
}
