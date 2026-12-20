package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anz implements kc.a {
    private final String a;
    private final String b;
    private final kc.a c;

    public anz(String str, String str2, kc.a aVar) {
        this.a = str;
        this.b = str2;
        this.c = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.kc.a
    public final Map<String, Object> a() {
        HashMap map = new HashMap();
        map.put("asset_name", this.a);
        map.put("action_type", this.b);
        kc.a aVar = this.c;
        if (aVar != null) {
            map.putAll(aVar.a());
        }
        return map;
    }
}
