package com.fyber.inneractive.sdk.config;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i {
    private final Map<String, String> b = new HashMap();
    final Map<String, h> a = new HashMap();

    public final String a(String str, String str2) {
        return this.b.containsKey(str) ? this.b.get(str) : str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            i iVar = (i) obj;
            if (this.b.equals(iVar.b) && this.a.equals(iVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public static void a(JSONObject jSONObject, i iVar) {
        JSONArray jSONArrayNames = jSONObject.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i, null);
            String strOptString2 = jSONObject.optString(strOptString, null);
            if (strOptString != null && strOptString2 != null) {
                iVar.b.put(strOptString, strOptString2);
            }
        }
    }

    public final int a(String str, int i, int i2) {
        try {
            i = Integer.parseInt(a(str, Integer.toString(i)));
        } catch (Throwable unused) {
        }
        return i < i2 ? i2 : i;
    }

    public final boolean a(String str, boolean z) {
        try {
            return Boolean.parseBoolean(a(str, Boolean.toString(z)));
        } catch (Throwable unused) {
            return z;
        }
    }

    public static void b(JSONObject jSONObject, i iVar) {
        if (jSONObject != null) {
            JSONArray jSONArrayNames = jSONObject.names();
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String strOptString = jSONArrayNames.optString(i, null);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strOptString);
                if (strOptString != null && jSONObjectOptJSONObject != null) {
                    iVar.a.put(strOptString, new h(jSONObjectOptJSONObject));
                }
            }
        }
    }

    public final h a(String str) {
        if (this.a.containsKey(str)) {
            return this.a.get(str);
        }
        return new h();
    }

    public final g b(String str) {
        h hVarA = a(IAConfigManager.k());
        return hVarA.a.containsKey(str) ? hVarA.a.get(str) : new g();
    }
}
