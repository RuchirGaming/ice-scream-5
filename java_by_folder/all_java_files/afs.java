package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.models.ad.Creative;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afs {
    private final er a;

    public afs(Context context, Creative creative) {
        hg hgVar = new hg(com.yandex.mobile.ads.b.INSTREAM);
        com.yandex.mobile.ads.video.models.ad.a aVarA = com.yandex.mobile.ads.video.models.ad.b.a(creative);
        this.a = new er(context, hgVar, aVarA != null ? aVarA.a() : null);
    }

    public final void a() {
        this.a.c();
    }
}
