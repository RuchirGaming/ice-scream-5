package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class amq {
    private final amp a = new amp();
    private final amf b;

    amq(amf amfVar) {
        this.b = amfVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    static aln a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        HashMap map;
        String strA = amd.a(jSONObject, "package");
        String strA2 = amf.a(jSONObject, "url");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extras");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            if (itKeys.hasNext()) {
                map = new HashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObjectOptJSONObject.isNull(next)) {
                        map.put(next, jSONObjectOptJSONObject.get(next));
                    }
                }
            } else {
                map = null;
            }
        } else {
            map = null;
        }
        return new aln(strA, strA2, map);
    }
}
