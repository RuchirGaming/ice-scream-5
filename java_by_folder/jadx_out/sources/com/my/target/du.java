package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class du {
    private final com.my.target.a adConfig;
    private final Context context;
    private final eb fj;
    private final bp fk;
    private final a fn;

    public interface a {
        cn b(JSONObject jSONObject, bp bpVar, com.my.target.a aVar, Context context);
    }

    private du(a aVar, bp bpVar, com.my.target.a aVar2, Context context) {
        this.fn = aVar;
        this.fk = bpVar;
        this.adConfig = aVar2;
        this.context = context;
        this.fj = eb.j(bpVar, aVar2, context);
    }

    public static du a(a aVar, bp bpVar, com.my.target.a aVar2, Context context) {
        return new du(aVar, bpVar, aVar2, context);
    }

    private void f(String str, String str2) {
        dh.M(str).N(str2).v(this.adConfig.getSlotId()).O(this.fk.getUrl()).v(this.context);
    }

    private cm i(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        StringBuilder sb;
        String str;
        String string;
        String strOptString = jSONObject.optString("name");
        if (TextUtils.isEmpty(strOptString)) {
            string = "no name in mediationAdNetwork";
        } else {
            String strOptString2 = jSONObject.optString("placementId");
            if (TextUtils.isEmpty(strOptString2)) {
                sb = new StringBuilder();
                str = "no placementId for ";
            } else {
                String strOptString3 = jSONObject.optString("adapter");
                if (!TextUtils.isEmpty(strOptString3)) {
                    cm cmVarA = cm.a(strOptString, strOptString2, strOptString3);
                    if ("myTarget".equals(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("banner")) != null) {
                        cmVarA.a(this.fn.b(jSONObjectOptJSONObject, this.fk, this.adConfig, this.context));
                    }
                    String strOptString4 = jSONObject.optString("payload");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        cmVarA.u(strOptString4);
                    }
                    int iOptInt = jSONObject.optInt("timeout", cmVarA.getTimeout());
                    if (iOptInt > 0) {
                        cmVarA.setTimeout(iOptInt);
                    } else {
                        f("Bad value", "timeout <= 0 for " + strOptString + " mediationAdNetwork");
                    }
                    cmVarA.i((float) jSONObject.optDouble("priority", cmVarA.bO()));
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next)) {
                                cmVarA.b(next, jSONObjectOptJSONObject2.optString(next));
                            }
                        }
                    }
                    this.fj.a(cmVarA.getStatHolder(), jSONObject, strOptString, -1.0f);
                    return cmVarA;
                }
                sb = new StringBuilder();
                str = "no adapter for ";
            }
            sb.append(str);
            sb.append(strOptString);
            sb.append(" mediationAdNetwork");
            string = sb.toString();
        }
        f("Required field", string);
        return null;
    }

    public cl h(JSONObject jSONObject) {
        cm cmVarI;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("networks");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        cl clVarBI = cl.bI();
        int iOptInt = jSONObject.optInt("refreshTimeout", clVarBI.bJ());
        if (iOptInt >= 0) {
            clVarBI.r(iOptInt);
        } else {
            f("Bad value", "refreshTimeout < 0");
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (cmVarI = i(jSONObjectOptJSONObject)) != null) {
                clVarBI.b(cmVarI);
            }
        }
        if (clVarBI.bL()) {
            return clVarBI;
        }
        return null;
    }
}
