package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awr {
    public static awq a(List<VideoAd> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (VideoAd videoAd : list) {
            if (videoAd.isWrapper()) {
                arrayList2.add(videoAd);
            } else {
                arrayList.add(videoAd);
            }
        }
        return new awq(arrayList, arrayList2);
    }
}
