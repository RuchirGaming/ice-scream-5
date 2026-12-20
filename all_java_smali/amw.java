package com.yandex.mobile.ads.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amw implements amv<aky> {
    @Override // com.yandex.mobile.ads.impl.amv
    public final /* synthetic */ aky b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        if (jSONObject.has("value") && jSONObject.isNull("value")) {
            return new aky(com.yandex.mobile.ads.nativeads.bb.a.IMAGE, null);
        }
        return new aky(com.yandex.mobile.ads.nativeads.bb.a.TEXT, amd.a(jSONObject, "value"));
    }
}
