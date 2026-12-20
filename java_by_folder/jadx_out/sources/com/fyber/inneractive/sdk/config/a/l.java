package com.fyber.inneractive.sdk.config.a;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class l {
    final Map<String, q> a = new HashMap();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((l) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public static l a(JSONObject jSONObject) throws Exception {
        l lVar = new l();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("features");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
            q qVar = new q();
            qVar.a = jSONObject2.getString("id");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                qVar.a(jSONObjectOptJSONObject);
            } else {
                IAlog.b("RemoteFeature fromJson. feature %s has no params!", qVar.a);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("experiments");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    b bVarA = b.a(jSONArrayOptJSONArray2.getJSONObject(i2));
                    qVar.b.put(bVarA.a, bVarA);
                }
            }
            lVar.a.put(qVar.a, qVar);
        }
        return lVar;
    }

    public final String toString() {
        return String.format("remoteConfig - features: %s", this.a.values());
    }
}
