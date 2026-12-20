package com.yandex.mobile.ads.impl;

import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class anf implements and<alc> {
    private final amc a = new amc();

    @Override // com.yandex.mobile.ads.impl.and
    public final /* synthetic */ alc a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = amc.a(jSONObject, TJAdUnitConstants.String.HTML);
        float f = (float) jSONObject.getDouble(InMobiNetworkValues.ASPECT_RATIO);
        if (f == 0.0f) {
            f = 1.7777778f;
        }
        return new alc(strA, f);
    }
}
