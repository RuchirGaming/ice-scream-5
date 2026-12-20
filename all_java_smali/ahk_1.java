package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ahk implements kc.a {
    private final hg a;

    public ahk(hg hgVar) {
        this.a = hgVar;
    }

    @Override // com.yandex.mobile.ads.impl.kc.a
    public final Map<String, Object> a() {
        HashMap map = new HashMap();
        String[] strArrJ = this.a.j();
        if (strArrJ != null && strArrJ.length > 0) {
            map.put("image_sizes", Arrays.asList(strArrJ));
        }
        return map;
    }
}
