package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amk {
    private final amf a = new amf();
    private Map<String, amj> b;

    public final amj a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = amd.a(jSONObject, "type");
        if (this.b == null) {
            this.b = new HashMap<String, amj>() { // from class: com.yandex.mobile.ads.impl.amk.1
                {
                    put("close", new aml());
                    put("deeplink", new amo(amk.this.a));
                    put("feedback", new amm(amk.this.a));
                    put("shortcut", new amn(amk.this.a));
                    put("social_action", new amu(amk.this.a));
                }
            };
        }
        return this.b.get(strA);
    }
}
