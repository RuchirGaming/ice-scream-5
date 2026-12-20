package com.yandex.mobile.ads.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amt implements amv<alq> {
    private final ane a;

    @Override // com.yandex.mobile.ads.impl.amv
    public final /* synthetic */ alq b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return a(jSONObject);
    }

    public amt(amf amfVar) {
        this.a = new ane(amfVar);
    }

    public static alq a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return new alq(ane.b(jSONObject.getJSONObject("image")), amd.a(jSONObject, "title"));
    }
}
