package com.yandex.mobile.ads.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aml implements amj {
    aml() {
    }

    @Override // com.yandex.mobile.ads.impl.amj
    public final ali a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return new alj(amd.a(jSONObject, "type"));
    }
}
