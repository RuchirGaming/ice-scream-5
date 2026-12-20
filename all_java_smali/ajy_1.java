package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajy {
    private static final Map<NativeAdType, ajx> a = new HashMap<NativeAdType, ajx>() { // from class: com.yandex.mobile.ads.impl.ajy.1
        {
            put(NativeAdType.APP_INSTALL, new aju());
            put(NativeAdType.CONTENT, new ajv());
            put(NativeAdType.IMAGE, new ajw());
        }
    };

    public static ajx a(NativeAdType nativeAdType) {
        return a.get(nativeAdType);
    }
}
