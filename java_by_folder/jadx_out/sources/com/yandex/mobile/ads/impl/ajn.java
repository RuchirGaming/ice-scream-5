package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ajn {
    private static final Map<ak, ajm> a = new HashMap<ak, ajm>() { // from class: com.yandex.mobile.ads.impl.ajn.1
        {
            put(ak.AD, new ajs());
            put(ak.AD_UNIT, new ajr());
        }
    };

    ajn() {
    }

    static ajm a(ak akVar) {
        return a.get(akVar);
    }
}
