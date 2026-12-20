package com.bytedance.sdk.openadsdk.i.a;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.i.a.b;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.h;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TapjoyConstants;
import com.yodo1.mas.mediation.pangle.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: LogStatsBase.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b<T extends b> implements a {
    private String a;
    private String b;
    private String c;
    private String e;
    private String h;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String d = BuildConfig.SDK_VERSION_NAME;
    private long f = System.currentTimeMillis() / 1000;
    private int g = 0;
    private int i = 0;

    private T r() {
        return this;
    }

    public static b<b> b() {
        return new b<>();
    }

    @Override // com.bytedance.sdk.openadsdk.i.a.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(c())) {
                jSONObject.put("type", c());
            }
            if (!TextUtils.isEmpty(e())) {
                jSONObject.put("rit", e());
            }
            if (!TextUtils.isEmpty(f())) {
                jSONObject.put("creative_id", f());
            }
            if (!TextUtils.isEmpty(g())) {
                jSONObject.put("ad_sdk_version", g());
            }
            if (!TextUtils.isEmpty(h())) {
                jSONObject.put(TapjoyConstants.TJC_APP_VERSION_NAME, h());
            } else {
                jSONObject.put(TapjoyConstants.TJC_APP_VERSION_NAME, ag.f());
            }
            if (i() > 0) {
                jSONObject.put("timestamp", i());
            }
            if (j() > 0) {
                jSONObject.put("adtype", j());
            }
            if (!TextUtils.isEmpty(k())) {
                jSONObject.put("req_id", k());
            }
            jSONObject.put("error_code", l());
            if (!TextUtils.isEmpty(m())) {
                jSONObject.put("error_msg", m());
            }
            if (!TextUtils.isEmpty(n())) {
                jSONObject.put("extra", n());
            }
            if (!TextUtils.isEmpty(o())) {
                jSONObject.put("image_url", o());
            }
            if (!TextUtils.isEmpty(d())) {
                jSONObject.put("event_extra", d());
            }
            if (!TextUtils.isEmpty(p())) {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, p());
            }
            if (!TextUtils.isEmpty(g.b().d())) {
                jSONObject.put("appid", g.b().d());
            }
            jSONObject.put("conn_type", t.b(n.a()));
            jSONObject.put("device_info", q());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject q() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", ag.d());
            jSONObject.put("ua", ag.b());
            jSONObject.put("ip", h.a(true));
            jSONObject.put("gaid", com.a.a.a.a.b.a.a().b());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String c() {
        return this.a;
    }

    public T a(String str) {
        this.a = str;
        return (T) r();
    }

    public String d() {
        return this.m;
    }

    public T b(String str) {
        this.m = str;
        return (T) r();
    }

    public String e() {
        return this.b;
    }

    public T c(String str) {
        this.b = str;
        return (T) r();
    }

    public String f() {
        return this.c;
    }

    public T d(String str) {
        this.c = str;
        return (T) r();
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.e;
    }

    public long i() {
        return this.f;
    }

    public T a(long j) {
        this.f = j;
        return (T) r();
    }

    public int j() {
        return this.g;
    }

    public T a(int i) {
        this.g = i;
        return (T) r();
    }

    public String k() {
        return this.h;
    }

    public T e(String str) {
        this.h = str;
        return (T) r();
    }

    public int l() {
        return this.i;
    }

    public T b(int i) {
        this.i = i;
        return (T) r();
    }

    public String m() {
        return this.j;
    }

    public T f(String str) {
        this.j = str;
        return (T) r();
    }

    public String n() {
        return this.k;
    }

    public T g(String str) {
        this.k = str;
        return (T) r();
    }

    public String o() {
        return this.l;
    }

    public String p() {
        return this.n;
    }

    public T h(String str) {
        this.n = str;
        return (T) r();
    }
}
