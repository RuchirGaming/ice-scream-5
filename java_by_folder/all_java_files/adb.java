package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VastRequestConfiguration;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class adb {
    private final ada a;

    adb(ada adaVar) {
        this.a = adaVar;
    }

    final void a(Context context, AdBreak adBreak, RequestListener<com.yandex.mobile.ads.instream.model.b> requestListener) {
        add addVar = new add(context, adBreak, requestListener);
        this.a.a(context, new VastRequestConfiguration.Builder(adBreak).build(), addVar);
    }
}
