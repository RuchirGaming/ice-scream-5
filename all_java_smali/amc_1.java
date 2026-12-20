package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amc {
    private final cl a = new cl();

    public static String a(JSONObject jSONObject, String str) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = cl.a(amd.a(jSONObject, str));
        if (TextUtils.isEmpty(strA)) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has attribute with broken base64 encoding");
        }
        return strA;
    }
}
