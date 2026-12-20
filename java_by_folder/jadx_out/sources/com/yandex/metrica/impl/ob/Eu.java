package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Eu {
    private static final C1702nq.o a = new C1702nq.o();

    public C1491fu a(Lx.a aVar, String str) {
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cell");
        C1491fu.a aVarA = jSONObjectOptJSONObject2 != null ? a(jSONObjectOptJSONObject2) : null;
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("wifi");
        return new C1491fu(aVarA, jSONObjectOptJSONObject3 != null ? a(jSONObjectOptJSONObject3) : null);
    }

    private C1491fu.a a(JSONObject jSONObject) {
        return new C1491fu.a(jSONObject.optInt("refresh_event_count", a.b), jSONObject.optLong("refresh_period_seconds", a.c));
    }
}
