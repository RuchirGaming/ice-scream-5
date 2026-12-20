package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAdRequestConfiguration;
import com.yandex.mobile.ads.video.VastRequestConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ada {
    private final is a;

    ada(Context context) {
        this.a = new is(context);
    }

    final void a(String str, String str2, String str3) {
        this.a.me(str, str2, str3, null);
    }

    public final void a(Context context, VastRequestConfiguration vastRequestConfiguration, add addVar) {
        this.a.lvad(context, vastRequestConfiguration, addVar);
    }

    final void a(Context context, InstreamAdRequestConfiguration instreamAdRequestConfiguration, acy acyVar) {
        this.a.liad(context, instreamAdRequestConfiguration.getCategoryId(), instreamAdRequestConfiguration.getPageId(), instreamAdRequestConfiguration.getParameters(), acyVar);
    }
}
