package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.security.ProviderInstaller;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class h extends com.applovin.impl.sdk.e.a {
    private static final AtomicBoolean a = new AtomicBoolean();
    private final int c;
    private a d;

    public interface a {
        void a(JSONObject jSONObject);
    }

    private class b extends com.applovin.impl.sdk.e.a {
        public b(com.applovin.impl.sdk.k kVar) {
            super("TaskTimeoutFetchBasicSettings", kVar, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.d != null) {
                d("Timing out fetch basic settings...");
                h.this.a(new JSONObject());
            }
        }
    }

    public h(int i, com.applovin.impl.sdk.k kVar, a aVar) {
        super("TaskFetchBasicSettings", kVar, true);
        this.c = i;
        this.d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(jSONObject);
            this.d = null;
        }
    }

    private String c() {
        return com.applovin.impl.sdk.utils.g.a((String) this.b.a(com.applovin.impl.sdk.c.b.aL), "5.0/i", d());
    }

    private String h() {
        return com.applovin.impl.sdk.utils.g.a((String) this.b.a(com.applovin.impl.sdk.c.b.aM), "5.0/i", d());
    }

    protected Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("rid", UUID.randomUUID().toString());
        if (!((Boolean) this.b.a(com.applovin.impl.sdk.c.b.em)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.b.x());
        }
        Boolean boolA = com.applovin.impl.sdk.h.b().a(f());
        if (boolA != null) {
            map.put("huc", boolA.toString());
        }
        Boolean boolA2 = com.applovin.impl.sdk.h.a().a(f());
        if (boolA2 != null) {
            map.put("aru", boolA2.toString());
        }
        Boolean boolA3 = com.applovin.impl.sdk.h.c().a(f());
        if (boolA3 != null) {
            map.put("dns", boolA3.toString());
        }
        return map;
    }

    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", AppLovinSdk.VERSION);
            jSONObject.put("is_cross_promo", this.b.e());
            jSONObject.put("init_count", this.c);
            jSONObject.put("server_installed_at", this.b.a(com.applovin.impl.sdk.c.b.ad));
            String userEngagementSdkVersion = Utils.getUserEngagementSdkVersion();
            if (StringUtils.isValidString(userEngagementSdkVersion)) {
                jSONObject.put("ue_sdk_version", userEngagementSdkVersion);
            }
            if (this.b.N()) {
                jSONObject.put("first_install", true);
            }
            if (!this.b.O()) {
                jSONObject.put("first_install_v2", true);
            }
            String str = (String) this.b.a(com.applovin.impl.sdk.c.b.dy);
            if (StringUtils.isValidString(str)) {
                jSONObject.put("plugin_version", str);
            }
            String strS = this.b.s();
            if (StringUtils.isValidString(strS)) {
                jSONObject.put("mediation_provider", strS);
            }
            jSONObject.put("installed_mediation_adapters", com.applovin.impl.mediation.c.c.a(this.b));
            Map<String, Object> mapG = this.b.T().g();
            jSONObject.put("package_name", mapG.get("package_name"));
            jSONObject.put(TapjoyConstants.TJC_APP_VERSION_NAME, mapG.get(TapjoyConstants.TJC_APP_VERSION_NAME));
            jSONObject.put("test_ads", mapG.get("test_ads"));
            jSONObject.put("debug", mapG.get("debug"));
            jSONObject.put("tg", mapG.get("tg"));
            jSONObject.put("target_sdk", mapG.get("target_sdk"));
            if (this.b.p().getInitializationAdUnitIds().size() > 0) {
                List<String> listRemoveTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(this.b.p().getInitializationAdUnitIds());
                jSONObject.put("ad_unit_ids", CollectionUtils.implode(listRemoveTrimmedEmptyStrings, listRemoveTrimmedEmptyStrings.size()));
            }
            Map<String, Object> mapB = this.b.T().b();
            jSONObject.put(TapjoyConstants.TJC_PLATFORM, mapB.get(TapjoyConstants.TJC_PLATFORM));
            jSONObject.put("os", mapB.get("os"));
            jSONObject.put("locale", mapB.get("locale"));
            if (mapB.containsKey("gms_mb")) {
                jSONObject.put("gms_mb", mapB.get("gms_mb"));
            }
            com.applovin.impl.sdk.m.a aVarJ = this.b.T().j();
            jSONObject.put("dnt", aVarJ.a);
            if (StringUtils.isValidString(aVarJ.b)) {
                jSONObject.put("idfa", aVarJ.b);
            }
            String name = this.b.q().getName();
            if (StringUtils.isValidString(name)) {
                jSONObject.put("user_segment_name", StringUtils.encodeUrlString(name));
            }
            if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.dt)).booleanValue()) {
                jSONObject.put("compass_random_token", this.b.n());
            }
            if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.dv)).booleanValue()) {
                jSONObject.put("applovin_random_token", this.b.o());
            }
        } catch (JSONException e) {
            a("Failed to construct JSON body", e);
        }
        return jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(this.b.J());
            } catch (Throwable th) {
                a("Cannot update security provider", th);
            }
        }
        Map<String, String> mapA = a();
        com.applovin.impl.sdk.network.c cVarA = com.applovin.impl.sdk.network.c.a(this.b).a(c()).c(h()).a(mapA).a(b()).d(((Boolean) this.b.a(com.applovin.impl.sdk.c.b.es)).booleanValue()).b("POST").a(new JSONObject()).a(((Integer) this.b.a(com.applovin.impl.sdk.c.b.da)).intValue()).c(((Integer) this.b.a(com.applovin.impl.sdk.c.b.dd)).intValue()).b(((Integer) this.b.a(com.applovin.impl.sdk.c.b.cZ)).intValue()).e(true).a();
        this.b.Q().a(new b(this.b), o.a.TIMEOUT, ((long) ((Integer) this.b.a(com.applovin.impl.sdk.c.b.cZ)).intValue()) + 250);
        t<JSONObject> tVar = new t<JSONObject>(cVarA, this.b, g()) { // from class: com.applovin.impl.sdk.e.h.1
            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(int i, String str) {
                d("Unable to fetch basic SDK settings: server returned " + i);
                h.this.a(new JSONObject());
            }

            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(JSONObject jSONObject, int i) {
                h.this.a(jSONObject);
            }
        };
        tVar.a(com.applovin.impl.sdk.c.b.aL);
        tVar.b(com.applovin.impl.sdk.c.b.aM);
        this.b.Q().a(tVar);
    }
}
