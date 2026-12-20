package com.my.target;

import android.graphics.Color;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dt {
    public static int a(JSONObject jSONObject, String str, int i) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return i;
        }
        try {
            return Color.parseColor(strOptString);
        } catch (Throwable unused) {
            ae.b("error parsing color " + strOptString);
            return i;
        }
    }
}
