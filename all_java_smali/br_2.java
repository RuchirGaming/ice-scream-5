package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class br {
    static Map<String, String> a(aa aaVar) {
        by byVarR;
        HashMap map = new HashMap();
        if (aaVar != null && (byVarR = aaVar.r()) != null) {
            map.put("rewarding_side", byVarR.c() ? "server_side" : "client_side");
        }
        return map;
    }
}
