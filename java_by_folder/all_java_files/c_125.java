package com.fyber.inneractive.sdk.a.a;

import com.applovin.sdk.AppLovinEventTypes;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    HashMap<com.fyber.inneractive.sdk.a.a.a.b, b> a = new HashMap<com.fyber.inneractive.sdk.a.a.a.b, b>() { // from class: com.fyber.inneractive.sdk.a.a.c.1
        {
            for (com.fyber.inneractive.sdk.a.a.a.b bVar : com.fyber.inneractive.sdk.a.a.a.b.values()) {
                if (bVar != com.fyber.inneractive.sdk.a.a.a.b.NONE) {
                    put(bVar, new b());
                }
            }
        }
    };

    c() {
    }

    final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<com.fyber.inneractive.sdk.a.a.a.b, b> entry : this.a.entrySet()) {
                com.fyber.inneractive.sdk.a.a.a.b key = entry.getKey();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", key.h.value());
                    jSONObject2.put("subType", key.name().toLowerCase().contains("video") ? "video" : "display");
                    jSONObject2.put("session_data", entry.getValue().a(true, true));
                    jSONArray.put(jSONObject2);
                } catch (Exception unused) {
                }
            }
            jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONArray);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }
}
