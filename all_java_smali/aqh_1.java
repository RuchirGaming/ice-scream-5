package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqh {
    private final ka a;
    private final aqi b;

    public aqh(Context context, hg hgVar, aa<?> aaVar) {
        this.a = ka.a(context);
        this.b = new aqi(hgVar, aaVar);
    }

    public final void a() {
        this.a.a(new kc(kc.b.VIDEO_AD_START, this.b.a()));
    }

    public final void b() {
        this.a.a(new kc(kc.b.VIDEO_AD_COMPLETE, this.b.a()));
    }
}
