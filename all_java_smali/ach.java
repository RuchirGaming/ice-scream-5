package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ach {
    private final com.yandex.mobile.ads.instream.view.a a;
    private final acg b;
    private final avo<MediaFile> c;
    private final afh d;
    private final afg e;
    private boolean f;

    ach(com.yandex.mobile.ads.instream.view.a aVar, acg acgVar, avo<MediaFile> avoVar, afi afiVar) {
        this.a = aVar;
        this.b = acgVar;
        this.c = avoVar;
        this.d = new afh(afiVar);
        this.e = new afg(afiVar);
    }

    final void a() {
        InstreamAdView instreamAdViewA = this.a.a();
        if (this.f || instreamAdViewA == null) {
            return;
        }
        this.f = true;
        this.b.a(instreamAdViewA, this.d.a(this.c));
    }

    final void b() {
        InstreamAdView instreamAdViewA = this.a.a();
        if (!this.f || instreamAdViewA == null) {
            return;
        }
        this.f = false;
        this.e.a(this.c, instreamAdViewA);
        this.b.a(instreamAdViewA);
    }
}
