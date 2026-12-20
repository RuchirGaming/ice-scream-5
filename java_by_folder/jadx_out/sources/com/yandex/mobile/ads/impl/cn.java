package com.yandex.mobile.ads.impl;

import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cn {
    private static final Map<String, bt> a = new HashMap<String, bt>() { // from class: com.yandex.mobile.ads.impl.cn.1
        {
            put(TJAdUnitConstants.String.HTML, bt.HTML);
            put(TapjoyConstants.TJC_PLUGIN_NATIVE, bt.NATIVE);
        }
    };

    public static bt a(Map<String, String> map) {
        return a.get(cb.a(map, are.YMAD_CONTENT_TYPE));
    }
}
