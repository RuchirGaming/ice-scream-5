package com.applovin.impl.sdk.e;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinSdk;
import com.tapjoy.TapjoyConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class b extends a {
    b(com.applovin.impl.sdk.k kVar) {
        super("TaskApiSubmitData", kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectA = com.applovin.impl.sdk.utils.g.a(jSONObject);
            this.b.I().a(com.applovin.impl.sdk.c.b.V, jSONObjectA.getString("device_id"));
            this.b.I().a(com.applovin.impl.sdk.c.b.X, jSONObjectA.getString("device_token"));
            this.b.I().a(com.applovin.impl.sdk.c.b.Y, Long.valueOf(jSONObjectA.getLong("publisher_id")));
            this.b.I().a();
            com.applovin.impl.sdk.utils.g.d(jSONObjectA, this.b);
            com.applovin.impl.sdk.utils.g.e(jSONObjectA, this.b);
            com.applovin.impl.sdk.utils.g.g(jSONObjectA, this.b);
            String string = JsonUtils.getString(jSONObjectA, "latest_version", "");
            if (!TextUtils.isEmpty(string) && !AppLovinSdk.VERSION.equals(string)) {
                String string2 = "Current SDK version (" + AppLovinSdk.VERSION + ") is outdated. Please integrate the latest version of the AppLovin SDK (" + string + "). Doing so will improve your CPMs and ensure you have access to the latest revenue earning features.";
                if (JsonUtils.valueExists(jSONObjectA, "sdk_update_message")) {
                    string2 = JsonUtils.getString(jSONObjectA, "sdk_update_message", string2);
                }
                com.applovin.impl.sdk.r.h("AppLovinSdk", string2);
            }
            this.b.R().b();
        } catch (Throwable th) {
            a("Unable to parse API response", th);
        }
    }

    private void b(JSONObject jSONObject) throws JSONException {
        com.applovin.impl.sdk.m mVarT = this.b.T();
        Map<String, Object> mapD = mVarT.d();
        Utils.renameKeyInObjectMap(TapjoyConstants.TJC_PLATFORM, "type", mapD);
        Utils.renameKeyInObjectMap("api_level", "sdk_version", mapD);
        jSONObject.put("device_info", new JSONObject(mapD));
        Map<String, Object> mapG = mVarT.g();
        Utils.renameKeyInObjectMap("sdk_version", "applovin_sdk_version", mapG);
        Utils.renameKeyInObjectMap("ia", "installed_at", mapG);
        jSONObject.put("app_info", new JSONObject(mapG));
    }

    private void c(JSONObject jSONObject) throws JSONException {
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.dV)).booleanValue()) {
            jSONObject.put("stats", this.b.R().c());
        }
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.af)).booleanValue()) {
            JSONObject jSONObjectB = com.applovin.impl.sdk.network.e.b(f());
            if (jSONObjectB.length() > 0) {
                jSONObject.put("network_response_codes", jSONObjectB);
            }
            if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.ag)).booleanValue()) {
                com.applovin.impl.sdk.network.e.a(f());
            }
        }
    }

    private void d(JSONObject jSONObject) {
        t<JSONObject> tVar = new t<JSONObject>(com.applovin.impl.sdk.network.c.a(this.b).a(com.applovin.impl.sdk.utils.g.a("2.0/device", this.b)).c(com.applovin.impl.sdk.utils.g.b("2.0/device", this.b)).a(com.applovin.impl.sdk.utils.g.e(this.b)).b("POST").a(jSONObject).d(((Boolean) this.b.a(com.applovin.impl.sdk.c.b.et)).booleanValue()).a(new JSONObject()).a(((Integer) this.b.a(com.applovin.impl.sdk.c.b.cX)).intValue()).a(), this.b) { // from class: com.applovin.impl.sdk.e.b.1
            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(int i, String str) {
                com.applovin.impl.sdk.utils.g.a(i, this.b);
            }

            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(JSONObject jSONObject2, int i) {
                b.this.a(jSONObject2);
            }
        };
        tVar.a(com.applovin.impl.sdk.c.b.aP);
        tVar.b(com.applovin.impl.sdk.c.b.aQ);
        this.b.Q().a(tVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            b("Submitting user data...");
            JSONObject jSONObject = new JSONObject();
            b(jSONObject);
            c(jSONObject);
            d(jSONObject);
        } catch (JSONException e) {
            a("Unable to build JSON message with collected data", e);
        }
    }
}
