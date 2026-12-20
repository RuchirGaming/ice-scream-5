package com.yandex.mobile.ads.impl;

import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class amn implements amj<all> {
    private final amf a;

    public amn(amf amfVar) {
        this.a = amfVar;
    }

    @Override // com.yandex.mobile.ads.impl.amj
    public final /* synthetic */ ali a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        return new all(amd.a(jSONObject, "type"), amd.a(jSONObject, InMobiNetworkValues.ICON), amd.a(jSONObject, "title"), amf.a(jSONObject, "url"));
    }
}
