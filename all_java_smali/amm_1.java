package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class amm implements amj<alk> {
    private final amf a;

    public amm(amf amfVar) {
        this.a = amfVar;
    }

    @Override // com.yandex.mobile.ads.impl.amj
    public final /* synthetic */ ali a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = amd.a(jSONObject, "type");
        JSONArray jSONArray = jSONObject.getJSONArray("items");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            arrayList.add(new alk.a(amd.a(jSONObject2, "title"), amf.a(jSONObject2, "url")));
        }
        if (arrayList.isEmpty()) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
        }
        return new alk(strA, arrayList);
    }
}
