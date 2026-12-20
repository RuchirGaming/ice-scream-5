package com.fyber.inneractive.sdk.config.b;

import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d {
    public a a;
    public List<g> b = null;
    public String c;
    public String d;

    public static List<g> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spots");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                g gVar = null;
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("id", null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        g gVar2 = new g();
                        gVar2.a = strOptString;
                        gVar2.b = jSONObjectOptJSONObject.optString("isActive", null);
                        gVar2.c = b.a(jSONObjectOptJSONObject.optJSONObject("display"));
                        gVar2.d = e.a(jSONObjectOptJSONObject.optJSONObject("monitor"));
                        gVar2.e = f.a(jSONObjectOptJSONObject.optJSONObject(TapjoyConstants.TJC_PLUGIN_NATIVE));
                        gVar2.f = i.a(jSONObjectOptJSONObject.optJSONObject("video"));
                        gVar2.g = j.a(jSONObjectOptJSONObject.optJSONObject("viewability"));
                        gVar2.h = g.a(jSONObjectOptJSONObject.optJSONArray("units"));
                        gVar = gVar2;
                    }
                }
                if (gVar != null) {
                    arrayList.add(gVar);
                }
            }
        }
        return arrayList;
    }
}
