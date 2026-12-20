package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dy extends eb {
    private dy(bp bpVar, a aVar, Context context) {
        super(bpVar, aVar, context);
    }

    private cy e(JSONObject jSONObject, String str) {
        if (!str.contains("[CONTENTPLAYHEAD]")) {
            f("Required field", "failed to parse researchTimerStat: no [CONTENTPLAYHEAD] macros");
            return null;
        }
        int iOptInt = jSONObject.optInt("startTimer", 0);
        int iOptInt2 = jSONObject.optInt("endTimer", 0);
        if (iOptInt < 0) {
            f("Bad value", "failed to parse researchTimerStat: wrong start timer " + iOptInt);
            return null;
        }
        if (iOptInt2 < 0) {
            f("Bad value", "failed to parse researchTimerStat: wrong end timer " + iOptInt);
            return null;
        }
        if (iOptInt2 == 0 || iOptInt < iOptInt2) {
            bv bvVarS = bv.s(str);
            bvVarS.q(jSONObject.optInt("rate", 1));
            bvVarS.o(iOptInt);
            bvVarS.p(iOptInt2);
            return bvVarS;
        }
        f("Bad value", "failed to parse researchTimerStat: start timer (" + iOptInt + ") cannot be less than end timer (" + iOptInt + ")");
        return null;
    }

    private cy f(JSONObject jSONObject, String str) {
        String string;
        StringBuilder sb;
        String str2;
        int iOptInt = jSONObject.optInt("viewablePercent", -1);
        if (iOptInt < 0 || iOptInt > 100) {
            string = "failed to parse viewabilityStat: invalid viewable percent value";
        } else {
            int iOptInt2 = jSONObject.optInt(IronSourceConstants.EVENTS_DURATION, -1);
            if (iOptInt2 < 0) {
                return null;
            }
            int iOptInt3 = jSONObject.optInt("startTimer", 0);
            int iOptInt4 = jSONObject.optInt("endTimer", 0);
            if (iOptInt3 < 0) {
                sb = new StringBuilder();
                str2 = "failed to parse viewabilityStat: wrong start timer ";
            } else if (iOptInt4 < 0) {
                sb = new StringBuilder();
                str2 = "failed to parse viewabilityStat: wrong end timer ";
            } else {
                if (iOptInt4 == 0 || iOptInt3 < iOptInt4) {
                    bw bwVarT = bw.t(str);
                    bwVarT.u(iOptInt);
                    bwVarT.setDuration(iOptInt2);
                    bwVarT.o(iOptInt3);
                    bwVarT.p(iOptInt4);
                    return bwVarT;
                }
                string = "failed to parse viewabilityStat: start timer (" + iOptInt3 + ") cannot be less than end timer (" + iOptInt4 + ")";
            }
            sb.append(str2);
            sb.append(iOptInt3);
            string = sb.toString();
        }
        f("Bad value", string);
        return null;
    }

    public static dy h(bp bpVar, a aVar, Context context) {
        return new dy(bpVar, aVar, context);
    }

    @Override // com.my.target.eb
    public cy a(JSONObject jSONObject, float f) {
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            f("Required field", "failed to parse stat: no type or url");
            return null;
        }
        byte b = -1;
        int iHashCode = strOptString.hashCode();
        if (iHashCode != -1053159584) {
            if (iHashCode != 1669348544) {
                if (iHashCode == 1788134515 && strOptString.equals("playheadReachedValue")) {
                    b = 2;
                }
            } else if (strOptString.equals("playheadViewabilityValue")) {
                b = 0;
            }
        } else if (strOptString.equals("playheadTimerValue")) {
            b = 1;
        }
        if (b == 0) {
            return f(jSONObject, strOptString2);
        }
        if (b == 1) {
            return e(jSONObject, strOptString2);
        }
        if (b != 2) {
            return super.a(jSONObject, f);
        }
        cx cxVarA = super.a(jSONObject, strOptString2, f);
        if (cxVarA == null || cxVarA.cu() < 0.0f) {
            return null;
        }
        return cxVarA;
    }
}
