package com.yandex.mobile.ads.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amx implements amv<akz> {
    private final amy a;

    public amx(amy amyVar) {
        this.a = amyVar;
    }

    @Override // com.yandex.mobile.ads.impl.amv
    public final /* synthetic */ akz b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        if (jSONObject.has("value")) {
            return new akz(jSONObject.isNull("value") ? null : amy.a(jSONObject));
        }
        throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
    }
}
