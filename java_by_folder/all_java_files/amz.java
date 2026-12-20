package com.yandex.mobile.ads.impl;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amz implements amv<ald> {
    private final ang b;
    private final anf a = new anf();
    private final ane c = new ane(new amf());

    public amz(Context context) {
        this.b = new ang(context);
    }

    private static <T> T a(JSONObject jSONObject, String str, and<T> andVar) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        if (a(jSONObject, str)) {
            return andVar.a(jSONObject.getJSONObject(str));
        }
        return null;
    }

    private static boolean a(JSONObject jSONObject, String str) {
        return jSONObject.has(str) && !jSONObject.isNull(str);
    }

    @Override // com.yandex.mobile.ads.impl.amv
    public final /* synthetic */ ald b(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        if (a(jSONObject, "value")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("value");
            alc alcVar = (alc) a(jSONObject2, "media", this.a);
            ala alaVar = (ala) a(jSONObject2, "image", this.c);
            alh alhVar = (alh) a(jSONObject2, "video", this.b);
            if (alcVar == null && alaVar == null && alhVar == null) {
                throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
            }
            return new ald(alcVar, alhVar, alaVar);
        }
        throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
    }
}
