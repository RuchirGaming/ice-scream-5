package com.my.target;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class t extends c<cs> implements du.a {
    private t() {
    }

    public static c<cs> f() {
        return new t();
    }

    @Override // com.my.target.c
    public cs a(String str, bp bpVar, cs csVar, a aVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        cl clVarH;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null) {
            return null;
        }
        if (csVar == null) {
            csVar = cs.cg();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject(aVar.getFormat());
        if (jSONObjectOptJSONObject2 == null) {
            if (!aVar.isMediationEnabled() || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject("mediation")) == null || (clVarH = du.a(this, bpVar, aVar, context).h(jSONObjectOptJSONObject)) == null) {
                return null;
            }
            csVar.a(clVarH);
            return csVar;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("banners");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            dv dvVarF = dv.f(bpVar, aVar, context);
            int bannersCount = aVar.getBannersCount();
            if (bannersCount > 0) {
                int length = jSONArrayOptJSONArray.length();
                if (bannersCount > length) {
                    bannersCount = length;
                }
            } else {
                bannersCount = 1;
            }
            for (int i = 0; i < bannersCount; i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 != null) {
                    cg cgVarNewBanner = cg.newBanner();
                    dvVarF.a(jSONObjectOptJSONObject3, cgVarNewBanner);
                    csVar.a(cgVarNewBanner);
                }
            }
            if (csVar.getBannersCount() > 0) {
                return csVar;
            }
        }
        return null;
    }

    @Override // com.my.target.du.a
    public cn b(JSONObject jSONObject, bp bpVar, a aVar, Context context) {
        cs csVarCg = cs.cg();
        dv dvVarF = dv.f(bpVar, aVar, context);
        cg cgVarNewBanner = cg.newBanner();
        dvVarF.a(jSONObject, cgVarNewBanner);
        csVarCg.a(cgVarNewBanner);
        return csVarCg;
    }
}
