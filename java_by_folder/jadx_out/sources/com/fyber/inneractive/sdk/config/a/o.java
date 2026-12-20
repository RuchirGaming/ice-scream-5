package com.fyber.inneractive.sdk.config.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class o implements n {
    JSONObject a;

    o(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final String b(String str) {
        if (this.a.has(str)) {
            try {
                return this.a.getString(str);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final Integer c(String str) {
        if (this.a.has(str)) {
            try {
                return Integer.valueOf(this.a.getInt(str));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final Boolean d(String str) {
        if (this.a.has(str)) {
            try {
                return Boolean.valueOf(this.a.getBoolean(str));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final Double e(String str) {
        return Double.valueOf(this.a.optDouble(str, 0.0d));
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final String a(String str, String str2) {
        return this.a.optString(str, str2);
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final int a(String str, int i) {
        return this.a.optInt(str, i);
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final boolean a(String str, boolean z) {
        return this.a.optBoolean(str, z);
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final double a(String str, double d) {
        return this.a.optDouble(str, d);
    }

    @Override // com.fyber.inneractive.sdk.config.a.n
    public final Map<String, Object> a() {
        HashMap map = new HashMap();
        Iterator<String> itKeys = this.a.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, this.a.get(next));
            } catch (Exception unused) {
            }
        }
        return map;
    }

    public final String toString() {
        JSONObject jSONObject = this.a;
        return jSONObject != null ? jSONObject.toString() : "no params";
    }
}
