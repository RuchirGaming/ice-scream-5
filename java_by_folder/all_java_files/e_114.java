package com.applovin.impl.sdk.network;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class e {
    private static final Object a = new Object();

    private static JSONObject a(String str, Context context) {
        JSONObject jSONObjectB = b(context);
        if (jSONObjectB == null) {
            jSONObjectB = new JSONObject();
        }
        if (!jSONObjectB.has(str)) {
            try {
                jSONObjectB.put(str, new JSONObject());
            } catch (JSONException unused) {
            }
        }
        return jSONObjectB;
    }

    static void a(int i, String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (a) {
            String strUrlStringWithoutQueryParameters = Utils.urlStringWithoutQueryParameters(str);
            JSONObject jSONObjectA = a(strUrlStringWithoutQueryParameters, context);
            String string = Integer.toString(i);
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(strUrlStringWithoutQueryParameters);
            try {
                jSONObjectOptJSONObject.put(string, jSONObjectOptJSONObject.optInt(string) + 1);
            } catch (JSONException unused) {
            }
            try {
                jSONObjectA.put(strUrlStringWithoutQueryParameters, jSONObjectOptJSONObject);
            } catch (JSONException unused2) {
            }
            a(jSONObjectA, context);
        }
    }

    public static void a(Context context) {
        synchronized (a) {
            com.applovin.impl.sdk.c.e.a((com.applovin.impl.sdk.c.d) com.applovin.impl.sdk.c.d.q, context);
        }
    }

    private static void a(JSONObject jSONObject, Context context) {
        com.applovin.impl.sdk.c.e.a(com.applovin.impl.sdk.c.d.q, jSONObject.toString(), context);
    }

    public static JSONObject b(Context context) {
        JSONObject jSONObject;
        synchronized (a) {
            try {
                try {
                    jSONObject = new JSONObject((String) com.applovin.impl.sdk.c.e.b(com.applovin.impl.sdk.c.d.q, JsonUtils.EMPTY_JSON, context));
                } catch (JSONException unused) {
                    return new JSONObject();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }
}
