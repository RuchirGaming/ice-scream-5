package com.adcolony.sdk;

import com.tapjoy.TJAdUnitConstants;
import com.yodo1.mas.mediation.adcolony.BuildConfig;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class t extends a0 {
    static final w i = new w("adcolony_fatal_reports", BuildConfig.SDK_VERSION_NAME, "Production");
    static final String j = "sourceFile";
    static final String k = "lineNumber";
    static final String l = "methodName";
    static final String m = "stackTrace";
    static final String n = "isAdActive";
    static final String o = "activeAdId";
    static final String p = "active_creative_ad_id";
    static final String q = "listOfCachedAds";
    static final String r = "listOfCreativeAdIds";
    static final String s = "adCacheSize";
    private JSONObject h;

    private class a extends a0.a {
        a() {
            this.a = new t();
        }

        a a(JSONObject jSONObject) {
            ((t) this.a).h = jSONObject;
            return this;
        }

        @Override // com.adcolony.sdk.a0.a
        a0.a a(Date date) {
            x.a(((t) this.a).h, "timestamp", a0.e.format(date));
            return super.a(date);
        }
    }

    t() {
    }

    JSONObject f() {
        return this.h;
    }

    t a(JSONObject jSONObject) {
        a aVar = new a();
        aVar.a(jSONObject);
        aVar.a(x.i(jSONObject, TJAdUnitConstants.String.MESSAGE));
        try {
            aVar.a(new Date(Long.parseLong(x.i(jSONObject, "timestamp"))));
        } catch (NumberFormatException unused) {
        }
        aVar.a(i);
        aVar.a(-1);
        return (t) aVar.a();
    }
}
