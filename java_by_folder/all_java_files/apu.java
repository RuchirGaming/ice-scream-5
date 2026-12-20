package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apu {
    private final Context a;
    private final hg b;
    private final aa c;

    public apu(Context context, hg hgVar, aa aaVar) {
        this.a = context.getApplicationContext();
        this.b = hgVar;
        this.c = aaVar;
    }

    public final apx a() {
        return new apx(new lu.a(this.a).a(), new aqa(this.a), new aqj(this.a, this.b, this.c));
    }
}
