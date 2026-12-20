package com.fyber.inneractive.sdk.config.b;

import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g implements c.a, c.b {
    public String a;
    String b;
    public b c;
    public e d;
    f e;
    public i f;
    public j g;
    public List<h> h = null;

    @Override // com.fyber.inneractive.sdk.config.b.c.b
    public final i a() {
        return this.f;
    }

    @Override // com.fyber.inneractive.sdk.config.b.c.a
    public final String b() {
        return this.b;
    }

    static List<h> a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                h hVar = null;
                if (jSONObjectOptJSONObject != null) {
                    h hVar2 = new h();
                    hVar2.a = jSONObjectOptJSONObject.optString("id", null);
                    hVar2.b = jSONObjectOptJSONObject.optString(InneractiveFullscreenAdActivity.EXTRA_KEY_SPOT_ID, null);
                    hVar2.c = b.a(jSONObjectOptJSONObject.optJSONObject("display"));
                    hVar2.d = e.a(jSONObjectOptJSONObject.optJSONObject("monitor"));
                    hVar2.e = f.a(jSONObjectOptJSONObject.optJSONObject(TapjoyConstants.TJC_PLUGIN_NATIVE));
                    hVar2.f = i.a(jSONObjectOptJSONObject.optJSONObject("video"));
                    hVar2.g = j.a(jSONObjectOptJSONObject.optJSONObject("viewability"));
                    hVar = hVar2;
                }
                if (hVar != null) {
                    arrayList.add(hVar);
                }
            }
        }
        return arrayList;
    }
}
