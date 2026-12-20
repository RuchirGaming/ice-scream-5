package com.fyber.inneractive.sdk.config.a;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q extends p {
    String a;
    final Map<String, b> b = new HashMap();

    q() {
    }

    final void a(JSONObject jSONObject) {
        a(new o(jSONObject));
    }

    public final String toString() {
        return String.format("feature: id=%s, params=%s, exp=%s", this.a, this.c, this.b);
    }
}
