package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ahu {
    private final ahn a;
    private final hg b;
    private final az c;
    private final ahv d;

    public ahu(ahn ahnVar, hg hgVar, az azVar, ahv ahvVar) {
        this.a = ahnVar;
        this.b = hgVar;
        this.c = azVar;
        this.d = ahvVar;
    }

    public final aih a(MediaView mediaView, com.yandex.mobile.ads.nativeads.j jVar) {
        return this.d.a(mediaView, this.b, jVar, this.c, this.a.a());
    }
}
