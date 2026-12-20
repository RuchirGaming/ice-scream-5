package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VastRequestConfiguration;
import com.yandex.mobile.ads.video.models.vmap.Vmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asz {
    private final Context a;
    private final atb b = new atb();
    private final Object c = new Object();
    private com.yandex.mobile.ads.d d;

    public asz(Context context) {
        this.a = context.getApplicationContext();
    }

    public final void a(String str, String str2, String str3, String str4) {
        this.d = new com.yandex.mobile.ads.d.a().a(str3).b(str).c(str2).d(str4).a();
    }

    public final void a(Context context, ata ataVar, RequestListener<Vmap> requestListener) {
        atc.a(context).a(context, ataVar, this.c, this.d, requestListener);
    }

    public final void a(Context context, VastRequestConfiguration vastRequestConfiguration, RequestListener<atg> requestListener) {
        atc.a(context).a(context, vastRequestConfiguration, this.c, this.d, requestListener);
    }

    public final void a() {
        atc.a(this.a).a(this.c);
    }
}
