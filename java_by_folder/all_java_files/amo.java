package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amo implements amj<alm> {
    private final amr a;
    private final amf b;

    public amo(amf amfVar) {
        this.b = amfVar;
        this.a = new amr(amfVar);
    }

    @Override // com.yandex.mobile.ads.impl.amj
    public final /* synthetic */ ali a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = amd.a(jSONObject, "type");
        String strA2 = amf.a(jSONObject, "fallbackUrl");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("preferredPackages");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(amq.a(jSONObjectOptJSONObject));
                }
            }
        }
        return new alm(strA, strA2, arrayList);
    }
}
