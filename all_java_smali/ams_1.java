package com.yandex.mobile.ads.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ams {
    private final ami a;
    private final amt b;

    public ams(ami amiVar, amf amfVar) {
        this.a = amiVar;
        this.b = new amt(amfVar);
    }

    public final alp a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return new alp(this.a.a(jSONObject.getJSONObject("link")), amd.a(jSONObject, "name"), amt.a(jSONObject.getJSONObject("value")));
    }
}
