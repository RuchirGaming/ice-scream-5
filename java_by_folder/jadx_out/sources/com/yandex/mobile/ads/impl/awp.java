package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awp implements kd<VideoAd, List<VideoAd>> {
    private final awm a;

    public awp(awm awmVar) {
        this.a = awmVar;
    }

    private Map<String, Object> a() {
        HashMap map = new HashMap();
        map.put("page_id", this.a.a());
        map.put("imp_id", this.a.b());
        return map;
    }

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(aro<List<VideoAd>> aroVar, int i, VideoAd videoAd) {
        kc.c cVar;
        Map<String, Object> mapA = a();
        if (204 == i) {
            cVar = kc.c.NO_ADS;
        } else if (aroVar == null || aroVar.a == null || i != 200) {
            cVar = kc.c.ERROR;
        } else {
            cVar = aroVar.a.isEmpty() ? kc.c.NO_ADS : kc.c.SUCCESS;
        }
        mapA.put("status", cVar.a());
        return new kc(kc.b.VAST_WRAPPER_RESPONSE, mapA);
    }

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(VideoAd videoAd) {
        return new kc(kc.b.VAST_WRAPPER_REQUEST, a());
    }
}
