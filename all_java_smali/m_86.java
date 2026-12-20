package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class m extends c<bs> {
    private final int duration;

    private m(int i) {
        this.duration = i;
    }

    public static c<bs> a(int i) {
        return new m(i);
    }

    @Override // com.my.target.c
    public bs a(String str, bp bpVar, bs bsVar, a aVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(aVar.getFormat())) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners")) == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        br brVarNewBanner = br.newBanner();
        String strOptString = jSONObjectOptJSONObject2.optString("id");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = jSONObjectOptJSONObject2.optString("bannerID", brVarNewBanner.getId());
        }
        brVarNewBanner.setId(strOptString);
        String strOptString2 = jSONObjectOptJSONObject2.optString("type");
        if (!TextUtils.isEmpty(strOptString2)) {
            brVarNewBanner.setType(strOptString2);
        }
        if (jSONObjectOptJSONObject2.optJSONArray("statistics") != null) {
            dy.h(bpVar, aVar, context).a(brVarNewBanner.getStatHolder(), jSONObjectOptJSONObject2, strOptString, this.duration);
        }
        if (!brVarNewBanner.getStatHolder().cC()) {
            return null;
        }
        bs bsVarBq = bs.bq();
        bsVarBq.a(brVarNewBanner);
        return bsVarBq;
    }
}
