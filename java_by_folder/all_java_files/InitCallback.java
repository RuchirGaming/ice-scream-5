package com.vungle.warren;

import com.vungle.warren.error.VungleException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface InitCallback {
    void onAutoCacheAdAvailable(String str);

    void onError(VungleException vungleException);

    void onSuccess();
}
