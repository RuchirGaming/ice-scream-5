package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.video.VastRequestConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awk implements awm {
    private final com.yandex.mobile.ads.video.models.vmap.b a;

    public awk(VastRequestConfiguration vastRequestConfiguration) {
        this.a = new com.yandex.mobile.ads.video.models.vmap.b(vastRequestConfiguration);
    }

    @Override // com.yandex.mobile.ads.impl.awm
    public final String a() {
        String strC = this.a.c();
        return TextUtils.isEmpty(strC) ? "null" : strC;
    }

    @Override // com.yandex.mobile.ads.impl.awm
    public final String b() {
        String strB = this.a.b();
        return TextUtils.isEmpty(strB) ? "null" : strB;
    }
}
