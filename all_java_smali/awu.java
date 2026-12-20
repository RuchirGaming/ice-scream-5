package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awu implements RequestListener<List<VideoAd>> {
    private final aws a;
    private final RequestListener<List<VideoAd>> b;

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(List<VideoAd> list) {
        this.b.onSuccess(this.a.a(list));
    }

    awu(VideoAd videoAd, RequestListener<List<VideoAd>> requestListener) {
        this.b = requestListener;
        this.a = new aws(videoAd);
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(VideoAdError videoAdError) {
        this.b.onFailure(videoAdError);
    }
}
