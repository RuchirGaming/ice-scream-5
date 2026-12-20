package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajb {
    private final akx a;
    private final com.yandex.mobile.ads.nativeads.a b;
    private final com.yandex.mobile.ads.nativeads.am c;
    private final be d;

    public ajb(akx akxVar, com.yandex.mobile.ads.nativeads.a aVar, com.yandex.mobile.ads.nativeads.am amVar, be beVar) {
        this.a = akxVar;
        this.b = aVar;
        this.c = amVar;
        this.d = beVar;
    }

    public final View.OnClickListener a(alb albVar) {
        return this.c.e().a(this.a, albVar, this.b, this.c, this.d);
    }
}
