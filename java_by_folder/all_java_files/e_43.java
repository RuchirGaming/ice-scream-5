package com.bytedance.sdk.openadsdk.core.h;

import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.warren.model.AdvertisementDBAdapter;
import com.vungle.warren.ui.JavascriptBridge;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TTSdkSettings.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class e implements b {
    private String G;
    private String H;
    private int J;
    private String K;
    private String M;
    private String e;
    private String g;
    private String n;
    private String q;
    private String r;
    private String s;
    private String t;
    private static final String i = ag.m();
    private static final String k = null;
    private static final String l = null;
    private static final String m = null;
    public static String a = null;
    public static String b = "IABTCF_TCString";
    private Map<String, a> c = new HashMap();
    private Map<String, f> d = new HashMap();
    private Set<String> f = new HashSet();
    private Set<String> h = Collections.synchronizedSet(new HashSet());
    private Set<String> j = Collections.synchronizedSet(new HashSet());
    private int o = Integer.MAX_VALUE;
    private int p = Integer.MAX_VALUE;
    private int u = Integer.MAX_VALUE;
    private int v = Integer.MAX_VALUE;
    private int w = Integer.MAX_VALUE;
    private long x = 0;
    private Set<String> y = Collections.synchronizedSet(new HashSet());
    private Set<String> z = Collections.synchronizedSet(new HashSet());
    private int A = Integer.MAX_VALUE;
    private int B = Integer.MAX_VALUE;
    private long C = 2147483647L;
    private int D = Integer.MAX_VALUE;
    private int E = Integer.MAX_VALUE;
    private int F = Integer.MAX_VALUE;
    private int I = Integer.MAX_VALUE;
    private int L = Integer.MAX_VALUE;
    private String N = null;
    private String O = null;
    private boolean P = false;
    private int Q = Integer.MAX_VALUE;
    private int R = Integer.MAX_VALUE;
    private int S = Integer.MAX_VALUE;
    private int T = Integer.MAX_VALUE;
    private int U = Integer.MAX_VALUE;
    private int V = Integer.MAX_VALUE;
    private int W = Integer.MAX_VALUE;
    private final Set<String> X = Collections.synchronizedSet(new HashSet());
    private volatile boolean Y = false;
    private int aa = Integer.MAX_VALUE;
    private int ab = Integer.MAX_VALUE;
    private final aa Z = aa.a("tt_sdk_settings", n.a());

    private int a(boolean z) {
        return z ? 20 : 5;
    }

    private static boolean g(int i2) {
        return i2 == 1 || i2 == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.h.b
    public synchronized void a() {
        try {
            this.Y = true;
            int i2 = 0;
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.n = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "xpath", "");
                this.C = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", IronSourceConstants.EVENTS_DURATION, 10000L);
                this.D = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max", 50);
                this.o = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_network", 1);
                this.p = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_size", 30);
                this.E = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "vbtt", 5);
                this.F = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_template", 3600);
                this.g = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "template_ids", (String) null);
                this.q = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_version", (String) null);
                this.r = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_param", (String) null);
                this.s = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "pyload_h5", (String) null);
                this.t = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "playableLoadH5Url", (String) null);
                this.u = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_load_type", 1);
                this.v = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_check_type", 1);
                this.A = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "if_both_open", 0);
                this.B = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "support_tnc", 1);
                this.Q = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
                this.R = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max_tpl_cnts", 100);
                this.e = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "tpl_infos", (String) null);
                this.w = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "app_list_control", 0);
                this.x = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "hit_app_list_time", 0L);
                this.G = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ads_url", l);
                this.H = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "app_log_url", k);
                this.I = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "coppa", -99);
                this.J = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ccpa", -1);
                g.b().c(this.I);
                this.K = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "policy_url", m);
                this.M = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "consent_url", "https://lf-hs-sg.ibytedtos.com/obj/union-platform-i18n/union_platform_gdpr_607_en.html");
                this.L = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "isGdprUser", -1);
                this.N = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "dyn_draw_engine_url", i);
                this.O = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "dc", (String) null);
                this.S = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_ad_enable", Integer.MAX_VALUE);
                this.T = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_personalized_ad", Integer.MAX_VALUE);
                this.U = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_sladar_enable", Integer.MAX_VALUE);
                this.V = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_app_log_enable", Integer.MAX_VALUE);
                this.W = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_sec_enable", Integer.MAX_VALUE);
                String strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "privacy_fields_allowed", (String) null);
                if (this.j != null) {
                    this.j.clear();
                }
                Set<String> setB = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "gecko_hosts", (Set<String>) null);
                this.j = setB;
                this.j = a(setB);
                this.ab = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "global_rate", 1);
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        JSONArray jSONArray = new JSONArray(strB);
                        int length = jSONArray.length();
                        this.X.clear();
                        for (int i3 = 0; i3 < length; i3++) {
                            this.X.add(jSONArray.getString(i3));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                this.y.clear();
                Set<String> setB2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "hit_app_list_data", (Set<String>) null);
                if (setB2 != null && !setB2.isEmpty()) {
                    Iterator<String> it = setB2.iterator();
                    while (it.hasNext()) {
                        this.y.add(it.next());
                    }
                }
                this.z.clear();
                Set<String> setB3 = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "scheme_list_data", (Set<String>) null);
                if (setB3 != null && !setB3.isEmpty()) {
                    Iterator<String> it2 = setB3.iterator();
                    while (it2.hasNext()) {
                        this.z.add(it2.next());
                    }
                }
                String strB2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ad_slot_conf", (String) null);
                if (!TextUtils.isEmpty(strB2)) {
                    try {
                        JSONArray jSONArray2 = new JSONArray(strB2);
                        int length2 = jSONArray2.length();
                        if (length2 > 0) {
                            this.c.clear();
                            while (i2 < length2) {
                                a aVarB = b(jSONArray2.optJSONObject(i2));
                                if (aVarB != null) {
                                    this.c.put(aVarB.a, aVarB);
                                }
                                i2++;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.aa = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "read_video_from_cache", 1);
                return;
            }
            this.n = this.Z.b("xpath", "");
            this.C = this.Z.b(IronSourceConstants.EVENTS_DURATION, 10000L);
            this.D = this.Z.b("max", 50);
            this.o = this.Z.b("download_config_dl_network", 1);
            this.p = this.Z.b("download_config_dl_size", 30);
            this.F = this.Z.b("fetch_template", 3600);
            this.q = this.Z.a("ab_test_version");
            this.r = this.Z.a("ab_test_param");
            this.E = this.Z.b("vbtt", 5);
            this.g = this.Z.b("template_ids", (String) null);
            this.s = this.Z.b("pyload_h5", (String) null);
            this.t = this.Z.b("playableLoadH5Url", (String) null);
            this.u = this.Z.b("splash_load_type", 1);
            this.v = this.Z.b("splash_check_type", 1);
            this.A = this.Z.b("if_both_open", 0);
            this.B = this.Z.b("support_tnc", 1);
            this.e = this.Z.b("tpl_infos", (String) null);
            this.w = this.Z.b("app_list_control", 0);
            this.Q = this.Z.b("fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
            this.R = this.Z.b("max_tpl_cnts", 100);
            this.x = this.Z.b("hit_app_list_time", 0L);
            this.G = this.Z.a("ads_url");
            this.H = this.Z.a("app_log_url");
            this.I = this.Z.b("coppa", -99);
            this.J = this.Z.b("ccpa", -1);
            g.b().c(this.I);
            this.K = this.Z.b("policy_url", m);
            this.M = this.Z.b("consent_url", "https://lf-hs-sg.ibytedtos.com/obj/union-platform-i18n/union_platform_gdpr_607_en.html");
            this.N = this.Z.b("dyn_draw_engine_url", i);
            this.O = this.Z.a("dc");
            this.L = this.Z.b("isGdprUser", -1);
            this.S = this.Z.b("privacy_ad_enable", Integer.MAX_VALUE);
            this.T = this.Z.b("privacy_personalized_ad", Integer.MAX_VALUE);
            this.U = this.Z.b("privacy_sladar_enable", Integer.MAX_VALUE);
            this.V = this.Z.b("privacy_app_log_enable", Integer.MAX_VALUE);
            this.W = this.Z.b("privacy_sec_enable", Integer.MAX_VALUE);
            if (this.j != null) {
                this.j.clear();
            }
            Set<String> setB4 = this.Z.b("gecko_hosts", (Set<String>) null);
            this.j = setB4;
            this.j = a(setB4);
            this.ab = this.Z.b("global_rate", 1);
            String strB3 = this.Z.b("privacy_fields_allowed", (String) null);
            if (!TextUtils.isEmpty(strB3)) {
                try {
                    JSONArray jSONArray3 = new JSONArray(strB3);
                    int length3 = jSONArray3.length();
                    this.X.clear();
                    for (int i4 = 0; i4 < length3; i4++) {
                        this.X.add(jSONArray3.getString(i4));
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            this.y.clear();
            Set<String> setB5 = this.Z.b("hit_app_list_data", (Set<String>) null);
            if (setB5 != null && !setB5.isEmpty()) {
                Iterator<String> it3 = setB5.iterator();
                while (it3.hasNext()) {
                    this.y.add(it3.next());
                }
            }
            this.z.clear();
            Set<String> setB6 = this.Z.b("scheme_list_data", (Set<String>) null);
            if (setB6 != null && !setB6.isEmpty()) {
                Iterator<String> it4 = setB6.iterator();
                while (it4.hasNext()) {
                    this.z.add(it4.next());
                }
            }
            String strB4 = this.Z.b("ad_slot_conf", (String) null);
            if (!TextUtils.isEmpty(strB4)) {
                try {
                    JSONArray jSONArray4 = new JSONArray(strB4);
                    int length4 = jSONArray4.length();
                    if (length4 > 0) {
                        this.c.clear();
                        while (i2 < length4) {
                            a aVarB2 = b(jSONArray4.optJSONObject(i2));
                            if (aVarB2 != null) {
                                this.c.put(aVarB2.a, aVarB2);
                            }
                            i2++;
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            this.aa = this.Z.b("read_video_from_cache", 1);
            return;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    private static a b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("code_id");
        int iOptInt = jSONObject.optInt("auto_play", 1);
        int iOptInt2 = jSONObject.optInt("voice_control", 1);
        int iOptInt3 = jSONObject.optInt("rv_preload", 2);
        int iOptInt4 = jSONObject.optInt("nv_preload", 1);
        int iOptInt5 = jSONObject.optInt("proportion_watching", 100);
        int iOptInt6 = jSONObject.optInt("skip_time_displayed", 0);
        int iOptInt7 = jSONObject.optInt("video_skip_result", 2);
        int iOptInt8 = jSONObject.optInt("reg_creative_control", 1);
        int iOptInt9 = jSONObject.optInt("play_bar_show_time", 3);
        int iOptInt10 = jSONObject.optInt("rv_skip_time", -1);
        int iOptInt11 = jSONObject.optInt("endcard_close_time", -1);
        int iOptInt12 = jSONObject.optInt("playable_endcard_close_time", -1);
        int iOptInt13 = jSONObject.optInt("voice_control", 2);
        int iOptInt14 = jSONObject.optInt("if_show_win", 1);
        int iOptInt15 = jSONObject.optInt("sp_preload", 0);
        int iOptInt16 = jSONObject.optInt("stop_time", 1500);
        int iOptInt17 = jSONObject.optInt("native_playable_delay", 2);
        int iOptInt18 = jSONObject.optInt("time_out_control", -1);
        int iOptInt19 = jSONObject.optInt("playable_duration_time", 20);
        int iOptInt20 = jSONObject.optInt("playable_close_time", -1);
        int iOptInt21 = jSONObject.optInt("playable_reward_type", 0);
        int iOptInt22 = jSONObject.optInt("reward_is_callback", 0);
        int iOptInt23 = jSONObject.optInt("iv_skip_time", 5);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parent_tpl_ids");
        int iOptInt24 = jSONObject.optInt("slot_type", 2);
        boolean zOptBoolean = jSONObject.optBoolean("close_on_click", false);
        if (!g(iOptInt2)) {
            iOptInt2 = 1;
        }
        if (!g(iOptInt13)) {
            iOptInt13 = 1;
        }
        return a.a().a(strOptString).n(iOptInt).o(iOptInt2).p(iOptInt3).q(iOptInt4).r(iOptInt5).s(iOptInt6).t(iOptInt7).u(iOptInt8).m(iOptInt9).l(iOptInt10).j(iOptInt11).i(iOptInt13).k(iOptInt12).v(iOptInt14).f(iOptInt15).g(iOptInt16).h(iOptInt17).e(iOptInt18).a(iOptInt20).d(iOptInt19).b(iOptInt21).c(iOptInt22).w(iOptInt24).x(iOptInt23).a(jSONArrayOptJSONArray).a(zOptBoolean);
    }

    public int b() {
        if (this.R == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.R = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max_tpl_cnts", 100);
            } else {
                this.R = this.Z.b("max_tpl_cnts", 100);
            }
        }
        return this.R;
    }

    @Override // com.bytedance.sdk.openadsdk.core.h.b
    public void a(JSONObject jSONObject) {
        String string;
        this.n = jSONObject.optString("xpath");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feq_policy");
        if (jSONObjectOptJSONObject != null) {
            this.C = jSONObjectOptJSONObject.optLong(IronSourceConstants.EVENTS_DURATION) * 1000;
            this.D = jSONObjectOptJSONObject.optInt("max");
        }
        this.E = jSONObject.optInt("vbtt", 5);
        this.F = jSONObject.optInt("fetch_tpl_interval", 3600);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("abtest");
        if (jSONObjectOptJSONObject2 != null) {
            this.q = jSONObjectOptJSONObject2.optString(MediationMetaData.KEY_VERSION);
            this.r = jSONObjectOptJSONObject2.optString("param");
        } else {
            B();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("log_rate_conf");
        if (jSONObjectOptJSONObject3 != null) {
            this.ab = jSONObjectOptJSONObject3.optInt("global_rate", 1);
        }
        this.s = jSONObject.optString("pyload_h5");
        this.t = jSONObject.optString("pure_pyload_h5");
        this.G = jSONObject.optString("ads_url");
        this.H = jSONObject.optString("app_log_url");
        this.I = jSONObject.optInt("coppa", -99);
        this.J = jSONObject.optInt("ccpa", -1);
        g.b().c(this.I);
        this.K = jSONObject.optString("privacy_url", m);
        this.M = jSONObject.optString("consent_url", "https://lf-hs-sg.ibytedtos.com/obj/union-platform-i18n/union_platform_gdpr_607_en.html");
        this.O = jSONObject.optString("dc");
        c(jSONObject);
        d(jSONObject);
        this.u = e(jSONObject);
        q.e("splashLoad", "setting-》mSplashLoadType=" + this.u);
        this.v = f(jSONObject);
        q.e("splashLoad", "setting-》mSplashCheckType=" + this.v);
        this.A = jSONObject.optInt("if_both_open", 0);
        this.B = jSONObject.optInt("support_tnc", 1);
        this.w = jSONObject.optInt("al", 0);
        this.R = jSONObject.optInt("max_tpl_cnts", 100);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject4 != null) {
            this.Q = jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
            try {
                this.j.clear();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("gecko_hosts");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        this.j.add(jSONArrayOptJSONArray.getString(i2));
                    }
                }
                this.j = a(this.j);
            } catch (Throwable th) {
                q.b("GeckoLog: settings json error " + th);
            }
        }
        this.x = System.currentTimeMillis();
        this.y.clear();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("spam_app_list");
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length; i3++) {
                String strOptString = jSONArrayOptJSONArray2.optString(i3);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.y.add(strOptString);
                }
            }
        }
        this.z.clear();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("scheme_check_list");
        if (jSONArrayOptJSONArray3 != null) {
            int length2 = jSONArrayOptJSONArray3.length();
            for (int i4 = 0; i4 < length2; i4++) {
                String strOptString2 = jSONArrayOptJSONArray3.optString(i4);
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.z.add(strOptString2);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("download_config");
        if (jSONObjectOptJSONObject5 != null) {
            this.o = jSONObjectOptJSONObject5.optInt("dl_network", 1);
            this.p = jSONObjectOptJSONObject5.optInt("dl_size", 30);
        }
        this.aa = jSONObject.optInt("read_video_from_cache", 1);
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("ad_slot_conf_list");
        if (jSONArrayOptJSONArray4 != null) {
            string = jSONArrayOptJSONArray4.toString();
            int length3 = jSONArrayOptJSONArray4.length();
            if (length3 > 0) {
                this.c.clear();
                for (int i5 = 0; i5 < length3; i5++) {
                    a aVarB = b(jSONArrayOptJSONArray4.optJSONObject(i5));
                    if (aVarB != null) {
                        this.c.put(aVarB.a, aVarB);
                    }
                }
            }
        } else {
            string = null;
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(JavascriptBridge.MraidHandler.PRIVACY_ACTION);
        if (jSONObjectOptJSONObject6 != null) {
            this.S = jSONObjectOptJSONObject6.optInt("ad_enable", Integer.MAX_VALUE);
            this.T = jSONObjectOptJSONObject6.optInt("personalized_ad", Integer.MAX_VALUE);
            this.U = jSONObjectOptJSONObject6.optInt("sladar_enable", Integer.MAX_VALUE);
            this.V = jSONObjectOptJSONObject6.optInt("app_log_enable", Integer.MAX_VALUE);
            this.W = jSONObjectOptJSONObject6.optInt("sec_enable", Integer.MAX_VALUE);
            String strOptString3 = jSONObjectOptJSONObject6.optString("fields_allowed", "");
            if (!TextUtils.isEmpty(strOptString3)) {
                try {
                    JSONArray jSONArray = new JSONArray(strOptString3);
                    int length4 = jSONArray.length();
                    this.X.clear();
                    for (int i6 = 0; i6 < length4; i6++) {
                        this.X.add(jSONArray.getString(i6));
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } else {
                this.X.clear();
            }
        } else {
            this.S = Integer.MAX_VALUE;
            this.T = Integer.MAX_VALUE;
            this.U = Integer.MAX_VALUE;
            this.V = Integer.MAX_VALUE;
            this.W = Integer.MAX_VALUE;
            this.X.clear();
        }
        a(string, (String) null);
        this.P = true;
    }

    private void B() {
        this.r = null;
        this.q = null;
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_version");
            com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_param");
        } else {
            this.Z.b("ab_test_version");
            this.Z.b("ab_test_param");
        }
    }

    private void c(JSONObject jSONObject) {
        String strB;
        if (jSONObject == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "dyn_draw_engine_url", i);
        } else {
            strB = this.Z.b("dyn_draw_engine_url", i);
        }
        this.N = jSONObject.optString("dyn_draw_engine_url", i);
        q.e("TemplateManager", "settinng---TTDynamic.init().....oldDynDrawEngineUrl=" + strB);
        q.e("TemplateManager", "settinng---TTDynamic.init().....newmDynDrawEngineUrl=" + this.N);
        if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(this.N) || this.N.equals(strB)) {
            return;
        }
        q.b("TemplateManager", "Reinitialize the template TTDynamic.init().....");
        try {
            Thread.sleep(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.d.a().c();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.d.a().a(false);
        com.bytedance.sdk.openadsdk.core.widget.webview.a.b.a().g();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.b.a().b(false);
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.d.a().b();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.b.a().b();
    }

    public int a(String str) {
        if (str == null) {
            return 0;
        }
        return n.h().q(String.valueOf(str)).v;
    }

    private void d(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("is_gdpr_user", -1);
        this.L = iOptInt;
        if (iOptInt == -1 || iOptInt == 1 || iOptInt == 0) {
            return;
        }
        this.L = -1;
    }

    private int e(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("splash_load_type", 1);
        this.u = iOptInt;
        if (iOptInt == 0 || iOptInt == 1 || iOptInt == 2 || iOptInt == 3) {
            return this.u;
        }
        return 1;
    }

    private int f(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("splash_check_type", 1);
        this.v = iOptInt;
        if (iOptInt == 0 || iOptInt == 1) {
            return this.v;
        }
        return 1;
    }

    private void a(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "xpath", this.n);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.C));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max", Integer.valueOf(this.D));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_network", Integer.valueOf(this.o));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_size", Integer.valueOf(this.p));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "vbtt", Integer.valueOf(this.E));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_template", Integer.valueOf(this.F));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_load_type", Integer.valueOf(this.u));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_check_type", Integer.valueOf(this.v));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "if_both_open", Integer.valueOf(this.A));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "support_tnc", Integer.valueOf(this.B));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "pyload_h5", this.s);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "playableLoadH5Url", this.t);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "app_list_control", Integer.valueOf(this.w));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max_tpl_cnts", Integer.valueOf(this.R));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_tpl_timeout_ctrl", Integer.valueOf(this.Q));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "hit_app_list_time", Long.valueOf(this.x));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "hit_app_list_data", this.y);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "scheme_list_data", this.z);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ads_url", this.G);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "app_log_url", this.H);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "coppa", Integer.valueOf(this.I));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ccpa", Integer.valueOf(this.J));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "policy_url", this.K);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "consent_url", this.M);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "dyn_draw_engine_url", this.N);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "dc", this.O);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "isGdprUser", Integer.valueOf(this.L));
            String str3 = this.q;
            if (str3 != null) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ab_test_version", str3);
            }
            String str4 = this.r;
            if (str4 != null) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ab_test_param", str4);
            }
            if (!TextUtils.isEmpty(str)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ad_slot_conf", str);
            }
            if (!TextUtils.isEmpty(this.g)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "template_ids", this.g);
            }
            if (!TextUtils.isEmpty(this.e)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "tpl_infos", this.e);
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_ad_enable", Integer.valueOf(this.S));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_personalized_ad", Integer.valueOf(this.T));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_sladar_enable", Integer.valueOf(this.U));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_app_log_enable", Integer.valueOf(this.V));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_sec_enable", Integer.valueOf(this.W));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "gecko_hosts", this.j);
            if (this.X.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = this.X.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_fields_allowed", jSONArray.toString());
            } else {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_fields_allowed", "");
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "read_video_from_cache", Integer.valueOf(this.aa));
            return;
        }
        this.Z.a("xpath", this.n);
        this.Z.a(IronSourceConstants.EVENTS_DURATION, this.C);
        this.Z.a("max", this.D);
        this.Z.a("download_config_dl_network", this.o);
        this.Z.a("download_config_dl_size", this.p);
        this.Z.a("fetch_template", this.F);
        this.Z.a("pyload_h5", this.s);
        this.Z.a("playableLoadH5Url", this.t);
        this.Z.a("splash_load_type", this.u);
        this.Z.a("splash_check_type", this.v);
        this.Z.a("if_both_open", this.A);
        this.Z.a("support_tnc", this.B);
        this.Z.a("app_list_control", this.w);
        this.Z.a("max_tpl_cnts", this.R);
        this.Z.a("fetch_tpl_timeout_ctrl", this.Q);
        this.Z.a("hit_app_list_time", this.x);
        this.Z.a("hit_app_list_data", this.y);
        this.Z.a("scheme_list_data", this.z);
        this.Z.a("ads_url", this.G);
        this.Z.a("app_log_url", this.H);
        this.Z.a("coppa", this.I);
        this.Z.a("ccpa", this.J);
        this.Z.a("policy_url", this.K);
        this.Z.a("consent_url", this.M);
        this.Z.a("dyn_draw_engine_url", this.N);
        this.Z.a("dc", this.O);
        this.Z.a("isGdprUser", this.L);
        String str5 = this.q;
        if (str5 != null) {
            this.Z.a("ab_test_version", str5);
        }
        String str6 = this.r;
        if (str6 != null) {
            this.Z.a("ab_test_param", str6);
        }
        this.Z.a("vbtt", this.E);
        if (!TextUtils.isEmpty(str)) {
            this.Z.a("ad_slot_conf", str);
        }
        if (!TextUtils.isEmpty(this.g)) {
            this.Z.a("template_ids", this.g);
        }
        if (!TextUtils.isEmpty(this.e)) {
            this.Z.a("tpl_infos", this.e);
        }
        this.Z.a("privacy_ad_enable", this.S);
        this.Z.a("privacy_personalized_ad", this.T);
        this.Z.a("privacy_sladar_enable", this.U);
        this.Z.a("privacy_app_log_enable", this.V);
        this.Z.a("privacy_sec_enable", this.W);
        this.Z.a("gecko_hosts", this.j);
        if (this.X.size() > 0) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it2 = this.X.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            this.Z.a("privacy_fields_allowed", jSONArray2.toString());
        } else {
            this.Z.a("privacy_fields_allowed", "");
        }
        this.Z.a("read_video_from_cache", this.aa);
    }

    public boolean c() {
        if (this.A == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.A = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "if_both_open", 0);
            } else {
                this.A = this.Z.b("if_both_open", 0);
            }
        }
        return this.A == 1;
    }

    public boolean d() {
        if (this.B == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.B = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "support_tnc", 1);
            } else {
                this.B = this.Z.b("support_tnc", 1);
            }
        }
        return this.B == 1;
    }

    public String e() {
        if (TextUtils.isEmpty(this.q)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.q = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_version", (String) null);
            } else {
                this.q = this.Z.a("ab_test_version");
            }
        }
        return this.q;
    }

    public String f() {
        if (TextUtils.isEmpty(this.r)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.r = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_param", (String) null);
            } else {
                this.r = this.Z.a("ab_test_param");
            }
        }
        return this.r;
    }

    public long g() {
        if (this.C == 2147483647L) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.C = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", IronSourceConstants.EVENTS_DURATION, 10000L);
            } else {
                this.C = this.Z.b(IronSourceConstants.EVENTS_DURATION, 10000L);
            }
        }
        return this.C;
    }

    public int h() {
        if (this.D == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.D = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max", 50);
            } else {
                this.D = this.Z.b("max", 50);
            }
        }
        return this.D;
    }

    public String i() {
        if (TextUtils.isEmpty(this.s)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.s = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "pyload_h5", (String) null);
            } else {
                this.s = this.Z.b("pyload_h5", (String) null);
            }
        }
        return this.s;
    }

    public String j() {
        if (TextUtils.isEmpty(this.t)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.t = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "playableLoadH5Url", (String) null);
            } else {
                this.t = this.Z.b("playableLoadH5Url", (String) null);
            }
        }
        return this.t;
    }

    public int k() {
        if (this.Q == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.Q = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
            } else {
                this.Q = this.Z.b("fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
            }
        }
        if (this.Q <= 0) {
            this.Q = PathInterpolatorCompat.MAX_NUM_POINTS;
        }
        return this.Q;
    }

    public boolean a(int i2) {
        return q(String.valueOf(i2)).c == 1;
    }

    public boolean b(String str) {
        int i2 = n.h().q(String.valueOf(str)).e;
        if (i2 != 1) {
            return i2 == 2 && t.c(n.a()) != 0;
        }
        return t.d(n.a());
    }

    public boolean c(String str) {
        return q(String.valueOf(str)).g == 1;
    }

    public int d(String str) {
        return q(String.valueOf(str)).s;
    }

    public boolean e(String str) {
        return str == null || n.h().q(String.valueOf(str)).o == 1;
    }

    public int f(String str) {
        if (str == null) {
            return 1500;
        }
        return n.h().q(String.valueOf(str)).q;
    }

    public int g(String str) {
        return n.h().q(String.valueOf(str)).k;
    }

    public JSONArray h(String str) {
        try {
            Set<String> setB = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(str);
            if (setB != null && setB.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = setB.iterator();
                while (it.hasNext()) {
                    m mVarA = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(it.next());
                    if (mVarA != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", mVarA.b());
                        jSONObject.put(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5, mVarA.c());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public boolean i(String str) {
        try {
            a aVarQ = n.h().q(String.valueOf(str));
            return (aVarQ == null || aVarQ.z == null) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean j(String str) {
        try {
            a aVarQ = n.h().q(String.valueOf(str));
            return aVarQ != null && aVarQ.A == 8;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean l() {
        return this.P;
    }

    public int k(String str) {
        return q(String.valueOf(str)).h;
    }

    public int l(String str) {
        return q(str).j;
    }

    public int m(String str) {
        if (str == null) {
            return -1;
        }
        return n.h().q(String.valueOf(str)).l;
    }

    public int a(String str, boolean z) {
        if (str == null) {
            return a(z);
        }
        a aVarQ = n.h().q(String.valueOf(str));
        return aVarQ.u != -1 ? aVarQ.u : a(z);
    }

    public boolean n(String str) {
        return q(String.valueOf(str)).y == 0;
    }

    public int o(String str) {
        if (str == null) {
            return 20;
        }
        a aVarQ = n.h().q(String.valueOf(str));
        if (aVarQ.t > 0) {
            return aVarQ.t;
        }
        return 20;
    }

    public int p(String str) {
        if (str == null) {
            return -1;
        }
        return n.h().q(String.valueOf(str)).m;
    }

    public boolean b(int i2) {
        return i2 != 0 && n.h().q(String.valueOf(i2)).n == 1;
    }

    public String m() {
        if (TextUtils.isEmpty(this.G)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.G = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ads_url", l);
            } else {
                this.G = this.Z.b("ads_url", l);
            }
            if (TextUtils.isEmpty(this.G)) {
                this.G = l;
            }
        }
        return this.G;
    }

    public String n() {
        if (TextUtils.isEmpty(this.H)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.H = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "app_log_url", k);
            } else {
                this.H = this.Z.a("app_log_url");
            }
            if (TextUtils.isEmpty(this.H)) {
                this.H = k;
            }
        }
        return this.H;
    }

    public String o() {
        if (TextUtils.isEmpty(this.K)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.K = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "policy_url", m);
            } else {
                this.K = this.Z.b("policy_url", m);
            }
        }
        return this.K;
    }

    public String p() {
        if (TextUtils.isEmpty(this.M)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.M = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "consent_url", "https://lf-hs-sg.ibytedtos.com/obj/union-platform-i18n/union_platform_gdpr_607_en.html");
            } else {
                this.M = this.Z.b("consent_url", "https://lf-hs-sg.ibytedtos.com/obj/union-platform-i18n/union_platform_gdpr_607_en.html");
            }
        }
        return this.M;
    }

    public String q() {
        if (TextUtils.isEmpty(this.N)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.N = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "dyn_draw_engine_url", i);
            } else {
                this.N = this.Z.b("dyn_draw_engine_url", i);
            }
        }
        return this.N;
    }

    public String r() {
        if (TextUtils.isEmpty(this.O)) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.O = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "dc", (String) null);
            } else {
                this.O = this.Z.a("dc");
            }
        }
        return this.O;
    }

    public int s() {
        if (this.L == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.L = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "isGdprUser", -1);
            } else {
                this.L = this.Z.b("isGdprUser", -1);
            }
        }
        return this.L;
    }

    public int c(int i2) {
        return q(String.valueOf(i2)).b;
    }

    public int d(int i2) {
        return q(String.valueOf(i2)).i;
    }

    public int t() {
        if (this.E == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.E = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "vbtt", 5);
            } else {
                this.E = this.Z.b("vbtt", 5);
            }
        }
        return this.E;
    }

    public int e(int i2) {
        return q(String.valueOf(i2)).w;
    }

    public boolean f(int i2) {
        return q(String.valueOf(i2)).x;
    }

    public a q(String str) {
        a aVar = this.c.get(str);
        return aVar == null ? t(str) : aVar;
    }

    private a t(String str) {
        return a.a().a(str).n(1).o(!this.f.contains(str) ? 1 : 0).p(2).q(1).r(100).s(0).u(1).m(3).l(-1).j(-1).i(2).k(-1).v(1).e(-1).a(-1).d(20).w(2).x(5).a((JSONArray) null).a(false);
    }

    public void r(String str) {
        this.f.add(str);
    }

    public boolean u() {
        if (this.S == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.S = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_ad_enable", Integer.MAX_VALUE);
            } else {
                this.S = this.Z.b("privacy_ad_enable", Integer.MAX_VALUE);
            }
        }
        int i2 = this.S;
        if (i2 == 1) {
            return true;
        }
        if (i2 == 0) {
            return false;
        }
        int iO = ag.o();
        return iO == 1 || iO == 2 || iO == 3;
    }

    public int v() {
        if (this.T == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.T = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_personalized_ad", Integer.MAX_VALUE);
            } else {
                this.T = this.Z.b("privacy_personalized_ad", Integer.MAX_VALUE);
            }
        }
        int i2 = this.T;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int iO = ag.o();
        if (iO == 1 || iO == 2) {
            return 2;
        }
        return iO != 3 ? 0 : 1;
    }

    public boolean w() {
        if (this.W == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.W = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "privacy_sec_enable", Integer.MAX_VALUE);
            } else {
                this.W = this.Z.b("privacy_sec_enable", Integer.MAX_VALUE);
            }
        }
        if ("VA".equalsIgnoreCase(r()) || ag.o() == 3) {
            return false;
        }
        int i2 = this.W;
        if (i2 == 1) {
            return true;
        }
        if (i2 == 0) {
            return false;
        }
        int iO = ag.o();
        return iO == 1 || iO == 2 || iO == 3;
    }

    public boolean s(String str) {
        if (this.X.size() == 0) {
            int iO = ag.o();
            if (iO != 1) {
                if (iO != 2) {
                    if (iO != 3) {
                        return false;
                    }
                    return "mcc".equals(str) || "mnc".equals(str);
                }
                if (!"mcc".equals(str) && !"mnc".equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return this.X.contains(str);
    }

    public String[] x() {
        try {
            if (this.j == null || this.j.size() == 0) {
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    this.j = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "gecko_hosts", (Set<String>) null);
                } else {
                    this.j = this.Z.b("gecko_hosts", (Set<String>) null);
                }
                Set<String> setA = a(this.j);
                this.j = setA;
                if (setA != null) {
                    if (setA.size() == 0) {
                    }
                }
                return null;
            }
            return (String[]) this.j.toArray(new String[0]);
        } catch (Throwable unused) {
        }
    }

    public Set<String> a(Set<String> set) {
        try {
            if (set == null) {
                return new HashSet();
            }
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            return hashSet;
        } catch (Throwable unused) {
            return new HashSet();
        }
    }

    public boolean y() {
        return this.Y;
    }

    public boolean z() {
        if (this.ab == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.ab = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "global_rate", 1);
            } else {
                this.ab = this.Z.b("global_rate", 1);
            }
        }
        return this.ab == 1;
    }

    public boolean A() {
        if (this.aa == Integer.MAX_VALUE) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                this.aa = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "read_video_from_cache", 1);
            } else {
                this.aa = this.Z.b("read_video_from_cache", 1);
            }
        }
        return this.aa == 1;
    }
}
