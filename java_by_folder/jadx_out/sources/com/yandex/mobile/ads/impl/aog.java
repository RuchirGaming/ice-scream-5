package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.NativeAdAssets;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aog {
    private final Set<String> a;

    public aog(NativeAdAssets nativeAdAssets) {
        this.a = com.yandex.mobile.ads.nativeads.template.a.a(nativeAdAssets);
    }

    public final boolean a() {
        return this.a.size() == 2 && (this.a.contains("feedback") && this.a.contains("media"));
    }
}
