package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.video.models.ad.Creative;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adu implements avr<MediaFile> {
    private final adw a = new adw();

    @Override // com.yandex.mobile.ads.impl.avr
    public final /* synthetic */ avq a(Creative creative, com.yandex.mobile.ads.video.models.ad.MediaFile mediaFile) {
        return new MediaFile(this.a.a(creative), mediaFile.getUri(), mediaFile.getWidth(), mediaFile.getHeight());
    }
}
