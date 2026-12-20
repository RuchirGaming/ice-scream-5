package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dl {
    private final a adConfig;
    private final Context context;
    private final bp fi;
    private final eb fj;

    private dl(bp bpVar, a aVar, Context context) {
        this.fi = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fj = eb.j(bpVar, aVar, context);
    }

    public static dl a(bp bpVar, a aVar, Context context) {
        return new dl(bpVar, aVar, context);
    }

    private void f(String str, String str2) {
        dh.M(str).N(str2).v(this.adConfig.getSlotId()).O(this.fi.getUrl()).v(this.context);
    }

    public bp d(JSONObject jSONObject) {
        cy cyVarA;
        int iBe = this.fi.be();
        if (iBe >= 5) {
            ae.a("got additional data, but max redirects limit exceeded");
            return null;
        }
        int iOptInt = jSONObject.optInt("id", this.fi.getId());
        String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            f("Required field", "No url in additionalData Id = " + iOptInt);
            return null;
        }
        bp bpVarP = bp.p(strOptString);
        bpVarP.f(iBe + 1);
        bpVarP.setId(iOptInt);
        bpVarP.r(jSONObject.optBoolean("doAfter", bpVarP.aY()));
        bpVarP.g(jSONObject.optInt("doOnEmptyResponseFromId", bpVarP.aZ()));
        boolean zOptBoolean = jSONObject.optBoolean("isMidrollPoint", bpVarP.ba());
        bpVarP.t(zOptBoolean);
        bpVarP.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", this.fi.getAllowCloseDelay()));
        bpVarP.a(jSONObject.has("allowClose") ? Boolean.valueOf(jSONObject.optBoolean("allowClose")) : this.fi.bg());
        bpVarP.b(jSONObject.has("hasPause") ? Boolean.valueOf(jSONObject.optBoolean("hasPause")) : this.fi.bh());
        bpVarP.c(jSONObject.has("allowSeek") ? Boolean.valueOf(jSONObject.optBoolean("allowSeek")) : this.fi.bi());
        bpVarP.d(jSONObject.has("allowSkip") ? Boolean.valueOf(jSONObject.optBoolean("allowSkip")) : this.fi.bj());
        bpVarP.e(jSONObject.has("allowTrackChange") ? Boolean.valueOf(jSONObject.optBoolean("allowTrackChange")) : this.fi.bk());
        bpVarP.g(jSONObject.has("openInBrowser") ? Boolean.valueOf(jSONObject.optBoolean("openInBrowser")) : this.fi.bn());
        bpVarP.f(jSONObject.has("directLink") ? Boolean.valueOf(jSONObject.optBoolean("directLink")) : this.fi.bm());
        bpVarP.h(jSONObject.has("allowReplay") ? Boolean.valueOf(jSONObject.optBoolean("allowReplay")) : this.fi.bo());
        double dOptDouble = jSONObject.optDouble("point");
        double d = -1.0d;
        if (Double.isNaN(dOptDouble)) {
            dOptDouble = -1.0d;
        } else if (dOptDouble < 0.0d) {
            f("Bad value", "Wrong value " + dOptDouble + " for point in additionalData object");
        }
        double dOptDouble2 = jSONObject.optDouble("pointP");
        if (Double.isNaN(dOptDouble2)) {
            dOptDouble2 = -1.0d;
        } else if (dOptDouble2 < 0.0d) {
            f("Bad value", "Wrong value " + dOptDouble2 + " for pointP in additionalData object");
        }
        if (!zOptBoolean || dOptDouble >= 0.0d || dOptDouble2 >= 0.0d) {
            d = dOptDouble;
        } else {
            dOptDouble2 = 50.0d;
        }
        bpVarP.setPoint((float) d);
        bpVarP.setPointP((float) dOptDouble2);
        bpVarP.d(this.fi.bd());
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("serviceStatistics");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (cyVarA = this.fj.a(jSONObjectOptJSONObject, -1.0f)) != null) {
                    bpVarP.a(cyVarA);
                }
            }
        }
        this.fj.a(bpVarP.bl(), jSONObject, String.valueOf(bpVarP.getId()), -1.0f);
        return bpVarP;
    }
}
