package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dz {
    private final a adConfig;
    private final Context context;
    private final bp fk;
    private final dn fl;
    private boolean logErrors = true;

    private dz(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fl = dn.b(bpVar, aVar, context);
    }

    private void b(String str, String str2, String str3) {
        if (this.logErrors) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(str3).O(this.fk.getUrl()).v(this.context);
        }
    }

    public static dz i(bp bpVar, a aVar, Context context) {
        return new dz(bpVar, aVar, context);
    }

    public boolean a(JSONObject jSONObject, ck ckVar, String str) {
        this.fl.a(jSONObject, ckVar);
        this.logErrors = ckVar.isLogErrors();
        if (!TJAdUnitConstants.String.HTML.equals(ckVar.getType())) {
            ae.a("standard banner with unsupported type " + ckVar.getType());
            return false;
        }
        if (jSONObject.has("timeout")) {
            int iOptInt = jSONObject.optInt("timeout");
            if (iOptInt >= 5) {
                ckVar.setTimeout(iOptInt);
            } else {
                b("Required field", "Wrong banner timeout: " + iOptInt, ckVar.getId());
            }
        }
        String strOptString = jSONObject.optString("source", "");
        if (TextUtils.isEmpty(strOptString)) {
            b("Required field", "Banner has no source field", ckVar.getId());
            return false;
        }
        String strDecode = ip.decode(strOptString);
        if (!TextUtils.isEmpty(str)) {
            ckVar.setMraidJs(str);
            String strG = dn.g(str, strDecode);
            if (strG != null) {
                ckVar.setSource(strG);
                ckVar.setType("mraid");
                strDecode = strG;
            }
        }
        ckVar.setSource(strDecode);
        return true;
    }
}
