package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amh {
    public static alr a(JSONObject jSONObject, String str) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("installedPackages");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                if (ame.a(jSONObject3, "name")) {
                    arrayList.add(new als(amd.a(jSONObject3, "name"), fc.a(jSONObject3, "minVersion", 0), fc.a(jSONObject3, "maxVersion", Integer.MAX_VALUE)));
                } else {
                    throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
                }
            }
        }
        return new alr(arrayList);
    }
}
