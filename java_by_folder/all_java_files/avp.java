package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.impl.avq;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.MediaFile;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avp<T extends avq> {
    private final awh a;
    private final avr<T> b;

    public avp(Context context, avr<T> avrVar) {
        this.a = new awh(context);
        this.b = avrVar;
    }

    public final avo<T> a(List<VideoAd> list) {
        MediaFile mediaFileA;
        VideoAd videoAd = list.isEmpty() ? null : list.get(0);
        if (videoAd == null) {
            return null;
        }
        Creative creative = videoAd.getCreatives().isEmpty() ? null : videoAd.getCreatives().get(0);
        if (creative == null || (mediaFileA = this.a.a(creative)) == null) {
            return null;
        }
        return new avo<>(creative, videoAd, this.b.a(creative, mediaFileA));
    }
}
