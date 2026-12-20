package com.yandex.mobile.ads.video.models.ad;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class e {
    private final g a = new g();
    private final VideoAd b;

    e(VideoAd videoAd) {
        this.b = videoAd;
    }

    final List<Creative> a(VideoAd videoAd) {
        List<Creative> creatives = this.b.getCreatives();
        HashMap map = new HashMap();
        Iterator<Creative> it = creatives.iterator();
        while (it.hasNext()) {
            map.putAll(it.next().getTrackingEvents());
        }
        ArrayList arrayList = new ArrayList();
        for (Creative creative : videoAd.getCreatives()) {
            arrayList.add(new Creative.a().a(creative.getMediaFiles()).b(creative.getIcons()).a(creative.getTrackingEvents()).b(creative.getClickThroughUrl()).a(creative.getSkipOffset()).a(creative.getDurationMillis()).b(g.a(creative, creatives)).a(map).a());
        }
        return arrayList;
    }
}
