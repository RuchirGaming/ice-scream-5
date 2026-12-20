package com.yodo1.mas.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public interface BannerCallback {
    void onBannerClicked();

    void onBannerClosed();

    void onBannerShow();

    void onBannerShowFailed(AdErrorCode adErrorCode);
}
