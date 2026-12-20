package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class awt {
    private final atn a;
    private final awm b;

    awt(Context context, awm awmVar) {
        this.b = awmVar;
        this.a = atn.a(context);
    }

    final void a(Context context, VideoAd videoAd, RequestListener<List<VideoAd>> requestListener) {
        this.a.a(context, videoAd, this.b, new awu(videoAd, requestListener));
    }
}
