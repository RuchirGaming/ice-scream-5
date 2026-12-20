package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqj {
    private final ka a;
    private final aqi b;

    public aqj(Context context, hg hgVar, aa aaVar) {
        this.a = ka.a(context);
        this.b = new aqi(hgVar, aaVar);
    }

    public final void a(String str) {
        fl flVar = new fl(this.b.a());
        flVar.a("error_message", str);
        this.a.a(new kc(kc.b.VIDEO_AD_PLAYER_ERROR, flVar.a()));
    }
}
