package com.fyber.inneractive.sdk.config.a;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g {
    public static JSONArray a(Map<Class, com.fyber.inneractive.sdk.config.a.a.d> map, boolean z) {
        d dVarA;
        JSONArray jSONArray = new JSONArray();
        try {
            for (com.fyber.inneractive.sdk.config.a.a.d dVar : map.values()) {
                List<b> list = dVar.b;
                Map<String, k> map2 = dVar.d;
                for (b bVar : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", bVar.a);
                    if (map2.containsKey(bVar.a)) {
                        jSONObject.put("v", map2.get(bVar.a).a);
                    } else {
                        jSONObject.put("v", "control");
                    }
                    if (z && (dVarA = bVar.a(c.class)) != null) {
                        Set<Long> set = ((c) dVarA).a;
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<Long> it = set.iterator();
                        while (it.hasNext()) {
                            jSONArray2.put(it.next());
                        }
                        if (jSONArray2.length() > 0) {
                            jSONObject.put("d", jSONArray2);
                        }
                    }
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            IAlog.b("ExperimentParamBuilder: Json exception during experiments Json build!", new Object[0]);
            if (IAlog.a > 3) {
                return null;
            }
            e.printStackTrace();
            return null;
        }
    }
}
