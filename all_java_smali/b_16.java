package com.yandex.mobile.ads.instream.model;

import com.yandex.mobile.ads.impl.avo;
import com.yandex.mobile.ads.instream.InstreamAdBreak;
import com.yandex.mobile.ads.instream.InstreamAdBreakPosition;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b implements InstreamAdBreak {
    private final avo<MediaFile> a;
    private final String b;
    private final AdBreak c;
    private final InstreamAdBreakPosition d;
    private final String e;

    public b(avo<MediaFile> avoVar, String str, AdBreak adBreak, InstreamAdBreakPosition instreamAdBreakPosition, String str2) {
        this.a = avoVar;
        this.b = str;
        this.c = adBreak;
        this.d = instreamAdBreakPosition;
        this.e = str2;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreak
    public final String getType() {
        return this.b;
    }

    public final avo<MediaFile> a() {
        return this.a;
    }

    public final AdBreak b() {
        return this.c;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreak
    public final String getAdBreakInfo() {
        return this.e;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreak
    public final InstreamAdBreakPosition getAdBreakPosition() {
        return this.d;
    }
}
