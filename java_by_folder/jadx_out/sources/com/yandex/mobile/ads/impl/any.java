package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class any {
    private final Context a;
    private final hg b;
    private final aa c;
    private kc.a d;

    public any(Context context, hg hgVar, aa aaVar) {
        this.a = context.getApplicationContext();
        this.b = hgVar;
        this.c = aaVar;
    }

    public final void a(kc.a aVar) {
        this.d = aVar;
    }

    public final dp a(String str, String str2) {
        return new dp(this.a, this.c, this.b, new anz(str, str2, this.d));
    }
}
