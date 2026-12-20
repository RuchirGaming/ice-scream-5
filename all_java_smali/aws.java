package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aws {
    private final awr a = new awr();
    private final com.yandex.mobile.ads.video.models.ad.h b;
    private final com.yandex.mobile.ads.video.models.ad.f c;

    public aws(VideoAd videoAd) {
        this.b = new com.yandex.mobile.ads.video.models.ad.h(videoAd);
        this.c = new com.yandex.mobile.ads.video.models.ad.f(videoAd);
    }

    public final List<VideoAd> a(List<VideoAd> list) {
        ath athVarA = this.b.a();
        if (athVarA == null) {
            return list;
        }
        if (!athVarA.b()) {
            list = awr.a(list).a();
        }
        if (!athVarA.a() && !list.isEmpty()) {
            list = Collections.singletonList(list.get(0));
        }
        return this.c.a(list);
    }
}
