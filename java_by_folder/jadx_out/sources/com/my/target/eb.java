package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class eb {
    private final a adConfig;
    private final Context context;
    private String fc;
    private final bp fk;
    private boolean fm = true;

    protected eb(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
    }

    private cy b(JSONObject jSONObject, String str, float f) {
        int iOptInt = jSONObject.optInt("viewablePercent", -1);
        if (iOptInt < 0 || iOptInt > 100) {
            f("Bad value", "failed to parse viewabilityStat: invalid viewable percent value");
            return null;
        }
        if (jSONObject.has("ovv")) {
            cw cwVarI = cw.I(str);
            cwVarI.u(iOptInt);
            cwVarI.v(jSONObject.optBoolean("ovv", false));
            if (jSONObject.has("pvalue")) {
                float fOptDouble = (float) jSONObject.optDouble("pvalue", cwVarI.cv());
                if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                    if (f > 0.0f) {
                        cwVarI.l((fOptDouble * f) / 100.0f);
                    } else {
                        cwVarI.m(fOptDouble);
                    }
                    return cwVarI;
                }
            }
            if (jSONObject.has("value")) {
                float fOptDouble2 = (float) jSONObject.optDouble("value", cwVarI.cu());
                if (fOptDouble2 >= 0.0f) {
                    cwVarI.l(fOptDouble2);
                    return cwVarI;
                }
            }
        } else if (jSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
            cv cvVarH = cv.H(str);
            cvVarH.u(iOptInt);
            float fOptDouble3 = (float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, cvVarH.getDuration());
            if (fOptDouble3 >= 0.0f) {
                cvVarH.setDuration(fOptDouble3);
                return cvVarH;
            }
        } else {
            f("Bad value", "failed to parse viewabilityStat: no ovv or duration");
        }
        return null;
    }

    public static eb j(bp bpVar, a aVar, Context context) {
        return new eb(bpVar, aVar, context);
    }

    cx a(JSONObject jSONObject, String str, float f) {
        cx cxVarJ = cx.J(str);
        if (jSONObject.has("pvalue")) {
            float fOptDouble = (float) jSONObject.optDouble("pvalue", cxVarJ.cv());
            if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                if (f > 0.0f) {
                    cxVarJ.l((fOptDouble * f) / 100.0f);
                } else {
                    cxVarJ.m(fOptDouble);
                }
                return cxVarJ;
            }
        }
        if (!jSONObject.has("value")) {
            return null;
        }
        float fOptDouble2 = (float) jSONObject.optDouble("value", cxVarJ.cu());
        if (fOptDouble2 < 0.0f) {
            return null;
        }
        cxVarJ.l(fOptDouble2);
        return cxVarJ;
    }

    protected cy a(JSONObject jSONObject, float f) {
        cy cyVarA;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            f("Required field", "failed to parse stat: no type or url");
            return null;
        }
        byte b = -1;
        int iHashCode = strOptString.hashCode();
        if (iHashCode != 1669348544) {
            if (iHashCode == 1788134515 && strOptString.equals("playheadReachedValue")) {
                b = 0;
            }
        } else if (strOptString.equals("playheadViewabilityValue")) {
            b = 1;
        }
        if (b != 0) {
            cyVarA = b != 1 ? cy.c(strOptString, strOptString2) : b(jSONObject, strOptString2, f);
        } else {
            cyVarA = a(jSONObject, strOptString2, f);
        }
        if (cyVarA != null) {
            cyVarA.w(jSONObject.optBoolean("needDecodeUrl", cyVarA.cw()));
        }
        return cyVarA;
    }

    public void a(cz czVar, JSONObject jSONObject, String str, float f) {
        int length;
        cy cyVarA;
        czVar.a(this.fk.bl(), f);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("statistics");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            this.fc = str;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (cyVarA = a(jSONObjectOptJSONObject, f)) != null) {
                    czVar.b(cyVarA);
                }
            }
        }
    }

    protected void f(String str, String str2) {
        if (this.fm) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(this.fc).O(this.fk.getUrl()).v(this.context);
        }
    }

    public void i(Boolean bool) {
        this.fm = bool.booleanValue();
    }
}
