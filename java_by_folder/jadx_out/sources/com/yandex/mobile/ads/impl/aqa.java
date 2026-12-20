package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqa {
    private final Context a;
    private final kj b = new kj();

    public aqa(Context context) {
        this.a = context.getApplicationContext();
    }

    public final tk a(avq avqVar) {
        return new to.a(new xf(apz.a().a(this.a), new wo(this.a, kj.a(this.a)))).a(Uri.parse(avqVar.getUrl()));
    }
}
