package com.yandex.mobile.ads.video;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface RequestListener<T> {
    void onFailure(VideoAdError videoAdError);

    void onSuccess(T t);
}
