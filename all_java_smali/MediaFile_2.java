package com.yandex.mobile.ads.instream.model;

import com.yandex.mobile.ads.impl.avq;
import com.yandex.mobile.ads.instream.InstreamAdSkipInfo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class MediaFile implements avq {
    private final InstreamAdSkipInfo a;
    private final String b;
    private final int c;
    private final int d;

    public MediaFile(InstreamAdSkipInfo instreamAdSkipInfo, String str, int i, int i2) {
        this.a = instreamAdSkipInfo;
        this.b = str;
        this.c = i;
        this.d = i2;
    }

    @Override // com.yandex.mobile.ads.impl.avq
    public String getUrl() {
        return this.b;
    }

    public InstreamAdSkipInfo getSkipInfo() {
        return this.a;
    }

    public int getAdWidth() {
        return this.c;
    }

    public int getAdHeight() {
        return this.d;
    }
}
