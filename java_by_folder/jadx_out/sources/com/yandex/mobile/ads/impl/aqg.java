package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqg {
    private final avj a;
    private final avl b;
    private final avx c;

    public aqg(aim aimVar, apq apqVar, avx avxVar) {
        this.c = avxVar;
        this.a = new aoz(apqVar);
        this.b = new aqk(aimVar);
    }

    public final avu a(Context context) {
        return new avs(this.a, this.b, this.c).a(context);
    }
}
