package com.yandex.mobile.ads.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ana implements amv<String> {
    private final anb a = new anb();

    @Override // com.yandex.mobile.ads.impl.amv
    public final /* synthetic */ String b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = amd.a(jSONObject, "name");
        String strA2 = amd.a(jSONObject, "value");
        return "review_count".equals(strA) ? this.a.a(strA2) : strA2;
    }
}
