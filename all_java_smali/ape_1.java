package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ape {
    private final aim a;
    private final apk b;
    private final hg c;
    private final aa<?> d;

    public ape(aim aimVar, apk apkVar, hg hgVar, aa<?> aaVar) {
        this.a = aimVar;
        this.b = apkVar;
        this.c = hgVar;
        this.d = aaVar;
    }

    public final apd a(Context context, apq apqVar, avo<apm> avoVar) {
        return new apd(context, apqVar, avoVar, this.b, this.a, new aqh(context, this.c, this.d));
    }
}
