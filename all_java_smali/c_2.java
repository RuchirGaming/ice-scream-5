package com.my.target;

import android.content.Context;
import com.my.target.cn;
import com.unity3d.ads.metadata.MediationMetaData;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class c<T extends cn> {
    private void a(JSONObject jSONObject) {
        if (ae.enabled || !jSONObject.optBoolean("sdk_debug_mode", false)) {
            return;
        }
        ae.enabled = true;
    }

    private boolean b(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString(MediationMetaData.KEY_VERSION);
            ae.a("json version: " + string);
            int iIndexOf = string.indexOf(".");
            return iIndexOf > 0 && Integer.parseInt(string.substring(0, iIndexOf), 10) == 2;
        } catch (Throwable th) {
            ae.a("Check version failed: " + th.getMessage());
        }
    }

    static boolean isVast(String str) {
        String strTrim = str.trim();
        return strTrim.startsWith("<VAST") || strTrim.startsWith("<?xml");
    }

    public abstract T a(String str, bp bpVar, T t, a aVar, Context context);

    protected JSONObject a(String str, Context context) {
        String str2;
        if (str != null) {
            str = str.trim();
        }
        if (str == null || "".equals(str)) {
            str2 = "parsing ad response: empty data";
        } else {
            ae.a("Converting to JSON...");
            try {
                JSONObject jSONObject = new JSONObject(str);
                a(jSONObject);
                ae.a("done");
                if (b(jSONObject)) {
                    return jSONObject;
                }
                ae.a("invalid json version");
                return null;
            } catch (Throwable th) {
                str2 = "parsing ad response error: " + th.getMessage();
            }
        }
        ae.a(str2);
        return null;
    }
}
