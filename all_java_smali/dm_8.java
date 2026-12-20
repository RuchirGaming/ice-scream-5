package com.tapjoy.internal;

import android.os.Build;
import com.ironsource.sdk.constants.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dm {
    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        dn.a(jSONObject, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        dn.a(jSONObject, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        dn.a(jSONObject, "os", Constants.JAVASCRIPT_INTERFACE_NAME);
        return jSONObject;
    }
}
