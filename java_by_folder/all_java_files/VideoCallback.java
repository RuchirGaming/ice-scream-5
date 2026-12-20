package com.yodo1.mas.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public interface VideoCallback {
    void onVideoClicked();

    void onVideoClosed(boolean z);

    void onVideoShow();

    void onVideoShowFailed(AdErrorCode adErrorCode);
}
