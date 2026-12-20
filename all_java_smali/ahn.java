package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ahn {
    private final Map<String, Object> a;

    public ahn(List<akx> list) {
        this.a = a(list);
    }

    private static Map<String, Object> a(List<akx> list) {
        HashMap map = new HashMap();
        for (akx akxVar : list) {
            map.put(akxVar.a(), akxVar.c());
        }
        return map;
    }

    public final ald a() {
        Object obj = this.a.get("media");
        if (obj instanceof ald) {
            return (ald) obj;
        }
        return null;
    }
}
