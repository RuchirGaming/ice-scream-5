package com.fyber.inneractive.sdk.config.a;

import com.fyber.inneractive.sdk.util.IAlog;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b {
    private static final String e = b.class.getSimpleName();
    public String a;
    int b;
    final List<k> c = new ArrayList();
    List<d> d = new ArrayList();

    private b() {
    }

    public static b a(JSONObject jSONObject) throws Exception {
        b bVar = new b();
        bVar.a = jSONObject.getString("id");
        bVar.b = jSONObject.optInt("perc", 10);
        JSONArray jSONArray = jSONObject.getJSONArray("variants");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            k kVar = new k();
            kVar.a = jSONObject2.getString("id");
            kVar.b = jSONObject2.getInt("perc");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                kVar.a(jSONObjectOptJSONObject);
            }
            bVar.c.add(kVar);
        }
        a(bVar, jSONObject.optJSONObject("include"), true);
        a(bVar, jSONObject.optJSONObject("exclude"), false);
        return bVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void a(b bVar, JSONObject jSONObject, boolean z) throws Exception {
        d jVar;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                byte b = -1;
                switch (next.hashCode()) {
                    case -1335432629:
                        if (next.equals("demand")) {
                            b = 1;
                        }
                        break;
                    case -977436259:
                        if (next.equals("pub_id")) {
                            b = 3;
                        }
                        break;
                    case -212583340:
                        if (next.equals("placement_type")) {
                            b = 4;
                        }
                        break;
                    case 3556:
                        if (next.equals("os")) {
                            b = 2;
                        }
                        break;
                    case 113722:
                        if (next.equals(TapjoyConstants.TJC_SDK_PLACEMENT)) {
                            b = 0;
                        }
                        break;
                }
                if (b == 0) {
                    jVar = new j(jSONObject.getString(next), z);
                } else if (b == 1) {
                    jVar = new c(jSONObject.getJSONArray(next), z);
                } else if (b == 2) {
                    jVar = new f(jSONObject.getString(next), z);
                } else if (b == 3) {
                    jVar = new i(jSONObject.getJSONArray(next), z);
                } else {
                    jVar = b != 4 ? null : new h(jSONObject.getJSONArray(next), z);
                }
                if (jVar != null) {
                    bVar.d.add(jVar);
                } else {
                    IAlog.b(String.format("%s: Unsupported filter type: %s", e, next), new Object[0]);
                }
            }
        }
    }

    public final d a(Class cls) {
        for (d dVar : this.d) {
            if (cls.equals(dVar.getClass())) {
                return dVar;
            }
        }
        return null;
    }

    public String toString() {
        return String.format("experiment: id=%s, variants=%s, filters=%s", this.a, this.c, this.d);
    }
}
