package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amy implements amv<ala> {
    private final amf a = new amf();

    @Override // com.yandex.mobile.ads.impl.amv
    public final /* synthetic */ ala b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return a(jSONObject);
    }

    public static ala a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        if (jSONObject.has("value") && !jSONObject.isNull("value")) {
            ala alaVar = new ala();
            JSONObject jSONObject2 = jSONObject.getJSONObject("value");
            alaVar.a(amf.a(jSONObject2, "url"));
            alaVar.a(jSONObject2.getInt("w"));
            alaVar.b(jSONObject2.getInt("h"));
            String strOptString = jSONObject2.optString("sizeType");
            if (!TextUtils.isEmpty(strOptString)) {
                alaVar.b(strOptString);
            }
            return alaVar;
        }
        throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
    }
}
