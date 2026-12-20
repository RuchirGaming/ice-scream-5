package com.yandex.mobile.ads.video.models.ad;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class f {
    private final VideoAd a;
    private final e b;

    public f(VideoAd videoAd) {
        this.a = videoAd;
        this.b = new e(videoAd);
    }

    public final List<VideoAd> a(List<VideoAd> list) {
        ArrayList arrayList = new ArrayList();
        for (VideoAd videoAd : list) {
            List<Creative> listA = this.b.a(videoAd);
            arrayList.add(new VideoAd.a(videoAd.isWrapper()).a(listA).a(videoAd.getTrackingEvents()).b(videoAd.getAdSystem()).c(videoAd.getAdTitle()).d(videoAd.getDescription()).a(videoAd.b()).e(videoAd.getSurvey()).a(videoAd.getVastAdTagUri()).a(videoAd.a()).a(this.a.getTrackingEvents()).a());
        }
        return arrayList;
    }
}
