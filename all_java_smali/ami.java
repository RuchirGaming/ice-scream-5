package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ami {
    private final amk a = new amk();

    private static String a(JSONObject jSONObject, String str) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        if (jSONObject.has(str)) {
            return amd.a(jSONObject, str);
        }
        return null;
    }

    public final alb a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
        ev evVar = null;
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                amj amjVarA = this.a.a(jSONObject2);
                if (amjVarA != null) {
                    arrayList.add(amjVarA.a(jSONObject2));
                }
            }
        } else {
            arrayList = null;
        }
        String strA = a(jSONObject, "falseClickUrl");
        Long lValueOf = Long.valueOf(jSONObject.optLong("falseClickInterval", 0L));
        if (strA != null && lValueOf != null) {
            evVar = new ev(strA, lValueOf.longValue());
        }
        return new alb(arrayList, evVar, a(jSONObject, "trackingUrl"), a(jSONObject, "url"));
    }
}
