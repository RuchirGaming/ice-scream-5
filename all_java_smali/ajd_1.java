package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.ad.Creative;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajd implements aja {
    private final aqo a;
    private final Creative b;

    public ajd(aqo aqoVar, Creative creative) {
        this.a = aqoVar;
        this.b = creative;
    }

    @Override // com.yandex.mobile.ads.impl.aja
    public final void a(alb albVar, ajb ajbVar) {
        this.a.setOnClickListener(new ajk(this.a.getContext(), albVar, ajbVar, this.b));
    }
}
