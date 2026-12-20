package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amf {
    public static String a(JSONObject jSONObject, String str) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        String strA = amd.a(jSONObject, str);
        if (TextUtils.isEmpty(strA)) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
        }
        return strA;
    }
}
