package com.yandex.metrica.impl.ob;

import com.tapjoy.TJAdUnitConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1706nu {
    private final C1508gk a;

    public C1706nu() {
        this(new C1508gk());
    }

    void a(Du du, Lx.a aVar) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("diagnostics");
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("functionalities")) == null) {
            return;
        }
        C1800rl c1800rl = null;
        C1800rl c1800rl2 = null;
        C1800rl c1800rl3 = null;
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                String string = jSONObject.getString("tag");
                C1800rl c1800rlB = this.a.b(a(jSONObject));
                if ("activation".equals(string)) {
                    c1800rl = c1800rlB;
                } else if ("satellite_clids".equals(string)) {
                    c1800rl2 = c1800rlB;
                } else if ("preload_info".equals(string)) {
                    c1800rl3 = c1800rlB;
                }
            } catch (Throwable unused) {
            }
        }
        du.a(new C1826sl(c1800rl, c1800rl2, c1800rl3));
    }

    C1706nu(C1508gk c1508gk) {
        this.a = c1508gk;
    }

    private C1702nq.c a(JSONObject jSONObject) throws JSONException {
        C1702nq.c cVar = new C1702nq.c();
        cVar.b = jSONObject.getLong("expiration_timestamp");
        cVar.c = jSONObject.optInt(TJAdUnitConstants.String.INTERVAL, cVar.c);
        return cVar;
    }
}
