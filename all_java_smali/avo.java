package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.impl.avq;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.VideoAd;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avo<T extends avq> {
    private final Creative a;
    private final VideoAd b;
    private final T c;

    public avo(Creative creative, VideoAd videoAd, T t) {
        this.a = creative;
        this.b = videoAd;
        this.c = t;
    }

    public final Creative a() {
        return this.a;
    }

    public final VideoAd b() {
        return this.b;
    }

    public final T c() {
        return this.c;
    }
}
