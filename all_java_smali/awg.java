package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class awg {
    private final awj a;

    awg(awj awjVar) {
        this.a = awjVar;
    }

    final int a(MediaFile mediaFile) {
        int bitrate = mediaFile.getBitrate();
        if (bitrate != 0) {
            return bitrate;
        }
        return (int) (((mediaFile.getWidth() * mediaFile.getHeight()) / (this.a.b() * this.a.a())) * this.a.c());
    }
}
