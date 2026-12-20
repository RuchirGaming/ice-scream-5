package com.fyber.inneractive.sdk.config.b;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class f {
    public UnitDisplayType a;

    public static f a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        f fVar = new f();
        UnitDisplayType unitDisplayTypeFromValue = UnitDisplayType.fromValue(jSONObject.optString("unitDisplayType"));
        if (unitDisplayTypeFromValue == null) {
            return null;
        }
        fVar.a = unitDisplayTypeFromValue;
        return fVar;
    }
}
