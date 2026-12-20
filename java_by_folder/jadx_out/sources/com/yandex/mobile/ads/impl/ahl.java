package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ahl implements kc.a {
    private final alf a;
    private final com.yandex.mobile.ads.nativeads.r b = new com.yandex.mobile.ads.nativeads.r();

    public ahl(alf alfVar) {
        this.a = alfVar;
    }

    @Override // com.yandex.mobile.ads.impl.kc.a
    public final Map<String, Object> a() {
        HashMap map = new HashMap();
        alf alfVar = this.a;
        if (alfVar != null) {
            List<String> listA = com.yandex.mobile.ads.nativeads.r.a(alfVar.c());
            if (!listA.isEmpty()) {
                map.put("image_sizes", listA);
            }
        }
        return map;
    }
}
