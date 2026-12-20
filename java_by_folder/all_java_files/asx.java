package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asx implements RequestListener<atg> {
    private final RequestListener<List<VideoAd>> a;

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(atg atgVar) {
        this.a.onSuccess(atgVar.a().b());
    }

    public asx(RequestListener<List<VideoAd>> requestListener) {
        this.a = requestListener;
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(VideoAdError videoAdError) {
        this.a.onFailure(videoAdError);
    }
}
