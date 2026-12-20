package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ane implements and<ala> {
    private final amf a;

    @Override // com.yandex.mobile.ads.impl.and
    public final /* synthetic */ ala a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return b(jSONObject);
    }

    public ane(amf amfVar) {
        this.a = amfVar;
    }

    public static ala b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        ala alaVar = new ala();
        alaVar.a(amf.a(jSONObject, "url"));
        alaVar.a(jSONObject.getInt("w"));
        alaVar.b(jSONObject.getInt("h"));
        String strOptString = jSONObject.optString("sizeType");
        if (!TextUtils.isEmpty(strOptString)) {
            alaVar.b(strOptString);
        }
        return alaVar;
    }
}
