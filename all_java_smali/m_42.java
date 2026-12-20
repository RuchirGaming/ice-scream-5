package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class m extends a {
    private final com.applovin.impl.sdk.a.f.b a;
    private final com.applovin.impl.sdk.a.f.b c;
    private final JSONArray d;
    private final MaxAdFormat e;

    public m(com.applovin.impl.sdk.a.f.b bVar, com.applovin.impl.sdk.a.f.b bVar2, JSONArray jSONArray, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        super("TaskFlushZones", kVar);
        this.a = bVar;
        this.c = bVar2;
        this.d = jSONArray;
        this.e = maxAdFormat;
    }

    private JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_s", TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
        if (this.a != com.applovin.impl.sdk.a.f.b.UNKNOWN_ZONE) {
            JsonUtils.putString(jSONObject, "format", this.e.getLabel());
            JsonUtils.putInt(jSONObject, "previous_trigger_code", this.c.a());
            JsonUtils.putString(jSONObject, "previous_trigger_reason", this.c.b());
        }
        JsonUtils.putInt(jSONObject, "trigger_code", this.a.a());
        JsonUtils.putString(jSONObject, "trigger_reason", this.a.b());
        JsonUtils.putJsonArray(jSONObject, "zones", this.d);
        return jSONObject;
    }

    public Map<String, String> a() {
        com.applovin.impl.sdk.m mVarT = this.b.T();
        Map<String, Object> mapD = mVarT.d();
        mapD.putAll(mVarT.g());
        mapD.putAll(mVarT.h());
        if (!((Boolean) this.b.a(com.applovin.impl.sdk.c.b.em)).booleanValue()) {
            mapD.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.b.x());
        }
        return Utils.stringifyObjectMap(mapD);
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> mapA = a();
        JSONObject jSONObjectB = b();
        String strA = com.applovin.impl.sdk.utils.g.a((String) this.b.a(com.applovin.impl.sdk.c.b.eS), "1.0/flush_zones", this.b);
        t<JSONObject> tVar = new t<JSONObject>(com.applovin.impl.sdk.network.c.a(this.b).a(strA).c(com.applovin.impl.sdk.utils.g.a((String) this.b.a(com.applovin.impl.sdk.c.b.eT), "1.0/flush_zones", this.b)).a(mapA).a(jSONObjectB).d(((Boolean) this.b.a(com.applovin.impl.sdk.c.b.ey)).booleanValue()).b("POST").a(new JSONObject()).b(((Integer) this.b.a(com.applovin.impl.sdk.c.b.eU)).intValue()).a(), this.b) { // from class: com.applovin.impl.sdk.e.m.1
            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(int i, String str) {
            }

            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(JSONObject jSONObject, int i) {
                com.applovin.impl.sdk.utils.g.d(jSONObject, this.b);
            }
        };
        tVar.a(com.applovin.impl.sdk.c.b.aT);
        tVar.b(com.applovin.impl.sdk.c.b.aU);
        this.b.Q().a(tVar);
    }
}
