package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class add implements RequestListener<List<VideoAd>> {
    private final AdBreak a;
    private final RequestListener<com.yandex.mobile.ads.instream.model.b> b;
    private final adv c;

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(List<VideoAd> list) {
        com.yandex.mobile.ads.instream.model.b bVarA = this.c.a(this.a, list);
        if (bVarA != null) {
            this.b.onSuccess(bVarA);
        } else {
            this.b.onFailure(VideoAdError.createInternalError("Failed to parse ad break"));
        }
    }

    add(Context context, AdBreak adBreak, RequestListener<com.yandex.mobile.ads.instream.model.b> requestListener) {
        this.a = adBreak;
        this.b = requestListener;
        this.c = new adv(context);
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(VideoAdError videoAdError) {
        this.b.onFailure(videoAdError);
    }
}
