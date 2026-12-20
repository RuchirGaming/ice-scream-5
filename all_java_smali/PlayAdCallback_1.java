package com.vungle.warren;

import com.vungle.warren.error.VungleException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface PlayAdCallback {
    void onAdClick(String str);

    void onAdEnd(String str);

    @Deprecated
    void onAdEnd(String str, boolean z, boolean z2);

    void onAdLeftApplication(String str);

    void onAdRewarded(String str);

    void onAdStart(String str);

    void onAdViewed(String str);

    void onError(String str, VungleException vungleException);
}
