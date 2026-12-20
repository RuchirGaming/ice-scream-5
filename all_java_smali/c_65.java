package com.bytedance.sdk.openadsdk.core.c;

import android.content.Context;
import com.bytedance.sdk.adnet.b.h;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.yodo1.mas.mediation.pangle.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FrequentCallEventHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c {
    public static void a(Context context, String str, long j) {
        new h(1, ag.i("/api/ad/union/sdk/stats/"), a(str, j), null).setRetryPolicy(e.b().a(10000)).build(e.c().e());
    }

    private static JSONObject a(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.SDK_VERSION_NAME);
            jSONObject.put("timestamp", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
