package com.my.target;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ac extends c<cu> implements du.a {
    private String mraidJs;

    private ac() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    private JSONObject a(JSONObject jSONObject, String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1292723836) {
            if (iHashCode != -1177968780) {
                if (iHashCode == 1312628413 && str.equals("standard")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str.equals("standard_728x90")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("standard_320x50")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("standard");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("standard_320x50");
            }
            return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObject.optJSONObject("standard_728x90");
        }
        if (b == 1) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("standard");
            return jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2 : jSONObject.optJSONObject("standard_320x50");
        }
        if (b != 2) {
            return jSONObject.optJSONObject(str);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("standard");
        return jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3 : jSONObject.optJSONObject("standard_728x90");
    }

    private ck c(JSONObject jSONObject, bp bpVar, a aVar, Context context) {
        dz dzVarI = dz.i(bpVar, aVar, context);
        ck ckVarNewBanner = ck.newBanner();
        if (dzVarI.a(jSONObject, ckVarNewBanner, this.mraidJs)) {
            return ckVarNewBanner;
        }
        return null;
    }

    public static c<cu> f() {
        return new ac();
    }

    @Override // com.my.target.c
    public cu a(String str, bp bpVar, cu cuVar, a aVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        ck ckVarC;
        JSONObject jSONObjectOptJSONObject2;
        cl clVarH;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null) {
            return null;
        }
        if (cuVar == null) {
            cuVar = cu.cp();
        }
        this.mraidJs = jSONObjectA.optString("mraid.js");
        JSONObject jSONObjectA2 = a(jSONObjectA, aVar.getFormat());
        if (jSONObjectA2 == null) {
            if (!aVar.isMediationEnabled() || (jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject("mediation")) == null || (clVarH = du.a(this, bpVar, aVar, context).h(jSONObjectOptJSONObject2)) == null) {
                return null;
            }
            cuVar.a(clVarH);
            return cuVar;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray("banners");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ea.cT().a(jSONObjectA2, cuVar);
            if (jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (ckVarC = c(jSONObjectOptJSONObject, bpVar, aVar, context)) != null) {
                cuVar.a(ckVarC);
                return cuVar;
            }
        }
        return null;
    }

    @Override // com.my.target.du.a
    public cn b(JSONObject jSONObject, bp bpVar, a aVar, Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("banners", jSONArray);
            new JSONObject().put(aVar.getFormat(), jSONObject2);
            cu cuVarCp = cu.cp();
            ck ckVarC = c(jSONObject, bpVar, aVar, context);
            if (ckVarC == null) {
                return null;
            }
            cuVarCp.a(ckVarC);
            return cuVarCp;
        } catch (Throwable unused) {
            return null;
        }
    }
}
