package com.applovin.impl.mediation.c;

import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.g;
import com.ironsource.mediationsdk.AuctionDataUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends g {
    private static final String[] a = {"ads", AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS, "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters"};
    private static final String[] b = {"ads", AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS, "signal_providers"};

    public static String a(k kVar) {
        return g.a((String) kVar.a(com.applovin.impl.sdk.c.a.c), "1.0/mediate", kVar);
    }

    public static void a(JSONObject jSONObject, k kVar) {
        if (JsonUtils.valueExists(jSONObject, "signal_providers")) {
            JSONObject jSONObjectShallowCopy = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(jSONObjectShallowCopy, a);
            kVar.a(d.w, jSONObjectShallowCopy.toString());
        }
    }

    public static String b(k kVar) {
        return g.a((String) kVar.a(com.applovin.impl.sdk.c.a.d), "1.0/mediate", kVar);
    }

    public static void b(JSONObject jSONObject, k kVar) {
        if (jSONObject.length() == 0) {
            return;
        }
        if (!JsonUtils.valueExists(jSONObject, "auto_init_adapters") && !JsonUtils.valueExists(jSONObject, "test_mode_auto_init_adapters")) {
            kVar.b(d.x);
            return;
        }
        JSONObject jSONObjectShallowCopy = JsonUtils.shallowCopy(jSONObject);
        JsonUtils.removeObjectsForKeys(jSONObjectShallowCopy, b);
        kVar.a(d.x, jSONObjectShallowCopy.toString());
    }

    public static String c(k kVar) {
        return g.a((String) kVar.a(com.applovin.impl.sdk.c.a.c), "1.0/mediate_debug", kVar);
    }

    public static String d(k kVar) {
        return g.a((String) kVar.a(com.applovin.impl.sdk.c.a.d), "1.0/mediate_debug", kVar);
    }
}
