package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.models.ad.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apc implements avr<apm> {
    @Override // com.yandex.mobile.ads.impl.avr
    public final /* synthetic */ avq a(Creative creative, MediaFile mediaFile) {
        return new apm(mediaFile.getUri(), mediaFile.getWidth(), mediaFile.getHeight());
    }
}
