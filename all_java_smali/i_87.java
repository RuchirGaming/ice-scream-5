package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.q;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MaterialMeta.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class i {
    private o A;
    private boolean B;
    private boolean C;
    private int D;
    private Map<String, Object> E;
    private a F;
    private boolean G;
    private int H;
    private String I;
    private AdSlot N;
    private int O;
    private String Q;
    private JSONObject U;
    private int W;
    private String X;
    private String Y;
    private f Z;
    private int a;
    private h b;
    private h c;
    private String d;
    private String f;
    private String j;
    private String k;
    private String l;
    private b n;
    private e o;
    private int p;
    private String q;
    private String r;
    private long x;
    private int y;
    private int z;
    private List<h> e = new ArrayList();
    private List<String> g = new ArrayList();
    private List<String> h = new ArrayList();
    private List<String> i = new ArrayList();
    private String m = "0";
    private String s = "";
    private int t = 0;
    private int u = 2;
    private List<FilterWord> v = new ArrayList();
    private int w = 0;
    private String J = "";
    private c K = new c();
    private int L = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private int M = 0;
    private int P = 1;
    private int R = 0;
    private int S = 0;
    private int T = 0;
    private int V = 1;
    private int aa = 1;
    private float ab = 100.0f;

    public void a(String str) {
        this.s = str;
    }

    public String a() {
        return this.s;
    }

    public void a(int i) {
        this.t = i;
    }

    public int b() {
        return this.t;
    }

    public void b(int i) {
        this.u = i;
    }

    public int c() {
        return this.u;
    }

    public int d() {
        return this.R;
    }

    public void c(int i) {
        this.R = i;
    }

    public boolean e() {
        return this.R == 1;
    }

    public int f() {
        return this.H;
    }

    public void d(int i) {
        this.H = i;
    }

    public String g() {
        return this.I;
    }

    public void b(String str) {
        this.I = str;
    }

    public int h() {
        return this.T;
    }

    public void e(int i) {
        this.T = i;
    }

    public String i() {
        return this.X;
    }

    public void c(String str) {
        this.X = str;
    }

    public int j() {
        return this.S;
    }

    public void f(int i) {
        this.S = i;
    }

    public int k() {
        return this.P;
    }

    public void g(int i) {
        this.P = i;
    }

    public int l() {
        if (ae() != 100.0f || c() == 2) {
            return 0;
        }
        return this.M;
    }

    public void h(int i) {
        this.M = i;
    }

    public c m() {
        return this.K;
    }

    public void a(c cVar) {
        this.K = cVar;
    }

    public AdSlot n() {
        return this.N;
    }

    public void a(AdSlot adSlot) {
        this.N = adSlot;
    }

    public int o() {
        return this.O;
    }

    public void i(int i) {
        this.O = i;
    }

    public int p() {
        return this.L;
    }

    public void j(int i) {
        this.L = i;
    }

    public int q() {
        return this.V;
    }

    public void k(int i) {
        this.V = i;
    }

    public int r() {
        return this.W;
    }

    public void l(int i) {
        this.W = i;
    }

    public int s() {
        return this.z;
    }

    public boolean t() {
        return s() == 100;
    }

    public void m(int i) {
        this.z = i;
    }

    public boolean u() {
        o oVar = this.A;
        return oVar == null || oVar.m() != 1;
    }

    public boolean v() {
        o oVar = this.A;
        return oVar != null && oVar.n() == 1;
    }

    public boolean w() {
        return this.G;
    }

    public static boolean a(i iVar) {
        return iVar != null && iVar.w();
    }

    public boolean x() {
        return w() && f() == 1;
    }

    public void a(boolean z) {
        this.G = z;
    }

    public int y() {
        return this.D;
    }

    public void n(int i) {
        this.D = i;
    }

    public a z() {
        return this.F;
    }

    public void a(a aVar) {
        this.F = aVar;
        com.bytedance.sdk.openadsdk.core.widget.webview.d.a().b();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(this);
    }

    public int A() {
        f fVar = this.Z;
        if (fVar == null) {
            return 0;
        }
        return fVar.a();
    }

    public o B() {
        return this.A;
    }

    public void a(o oVar) {
        this.A = oVar;
    }

    public void a(f fVar) {
        this.Z = fVar;
    }

    public void d(String str) {
        this.q = str;
    }

    public String C() {
        return this.q;
    }

    public int D() {
        return this.a;
    }

    public void o(int i) {
        this.a = i;
    }

    public h E() {
        return this.b;
    }

    public void a(h hVar) {
        this.b = hVar;
    }

    public h F() {
        return this.c;
    }

    public void b(h hVar) {
        this.c = hVar;
    }

    public String G() {
        return this.d;
    }

    public void e(String str) {
        this.d = str;
    }

    public List<h> H() {
        return this.e;
    }

    public void c(h hVar) {
        this.e.add(hVar);
    }

    public String I() {
        return this.f;
    }

    public void f(String str) {
        this.f = str;
    }

    public List<String> J() {
        return this.g;
    }

    public List<String> K() {
        return this.h;
    }

    public List<String> L() {
        return this.i;
    }

    public String M() {
        return this.j;
    }

    public void g(String str) {
        this.j = str;
    }

    public String N() {
        return this.k;
    }

    public void h(String str) {
        this.k = str;
    }

    public String O() {
        return this.l;
    }

    public void i(String str) {
        this.l = str;
    }

    public String P() {
        return this.m;
    }

    public void j(String str) {
        this.m = str;
    }

    public b Q() {
        return this.n;
    }

    public void a(b bVar) {
        this.n = bVar;
    }

    public e R() {
        return this.o;
    }

    public void a(e eVar) {
        this.o = eVar;
    }

    public String S() {
        return this.r;
    }

    public void k(String str) {
        this.r = str;
    }

    public int T() {
        return this.p;
    }

    public void p(int i) {
        this.p = i;
    }

    public List<FilterWord> U() {
        return this.v;
    }

    public void a(FilterWord filterWord) {
        this.v.add(filterWord);
    }

    public String V() {
        return this.Y;
    }

    public void l(String str) {
        this.Y = str;
    }

    public long W() {
        return this.x;
    }

    public void a(long j) {
        this.x = j;
    }

    public int X() {
        return this.y;
    }

    public void q(int i) {
        this.y = i;
    }

    public boolean Y() {
        return this.B;
    }

    public void b(boolean z) {
        this.B = z;
    }

    public boolean Z() {
        return this.C;
    }

    public Map<String, Object> aa() {
        return this.E;
    }

    public void a(Map<String, Object> map) {
        this.E = map;
    }

    public JSONObject ab() {
        return this.U;
    }

    public void a(JSONObject jSONObject) {
        this.U = jSONObject;
    }

    public String ac() {
        return this.Q;
    }

    public void m(String str) {
        this.Q = str;
    }

    public int ad() {
        if (this.aa != 2) {
            this.aa = 1;
        }
        return this.aa;
    }

    public void r(int i) {
        this.aa = i;
    }

    public float ae() {
        if (this.ab <= 0.0f) {
            this.ab = 100.0f;
        }
        return (this.ab * 1000.0f) / 1000.0f;
    }

    public void a(float f) {
        this.ab = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.m.equals(iVar.m) && this.r.equals(iVar.r);
    }

    public int hashCode() {
        return (this.m.hashCode() * 31) + this.r.hashCode();
    }

    public boolean af() {
        if (this.e.isEmpty()) {
            return false;
        }
        if (this.p == 4 && this.e.size() < 3) {
            return false;
        }
        Iterator<h> it = this.e.iterator();
        while (it.hasNext()) {
            if (!it.next().d()) {
                return false;
            }
        }
        return true;
    }

    public boolean ag() {
        return ah() == 1;
    }

    public int ah() {
        return this.w;
    }

    public void s(int i) {
        this.w = i;
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a = 4;
        this.m = jSONObject.optString("id");
        this.q = jSONObject.optString("source");
        b bVar = new b();
        this.n = bVar;
        bVar.c(jSONObject.optString("pkg_name"));
        this.n.b(jSONObject.optString("name"));
        this.n.a(jSONObject.optString("download_url"));
    }

    public JSONObject ai() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", D());
            jSONObject.put("target_url", G());
            jSONObject.put("gecko_id", V());
            jSONObject.put("ad_id", P());
            jSONObject.put("source", C());
            jSONObject.put("screenshot", Y());
            jSONObject.put("dislike_control", ah());
            jSONObject.put("play_bar_show_time", p());
            jSONObject.put("is_playable", w());
            jSONObject.put("playable_type", f());
            jSONObject.put("playable_style", g());
            jSONObject.put("play_bar_style", l());
            jSONObject.put("if_block_lp", d());
            jSONObject.put("cache_sort", q());
            jSONObject.put("if_sp_cache", r());
            jSONObject.put("render_control", c());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("reward_name", a());
            jSONObject2.put("reward_amount", b());
            jSONObject.put("reward_data", jSONObject2);
            h hVarE = E();
            if (hVarE != null && !TextUtils.isEmpty(hVarE.a())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", hVarE.a());
                jSONObject3.put("height", hVarE.c());
                jSONObject3.put("width", hVarE.b());
                jSONObject.put(InMobiNetworkValues.ICON, jSONObject3);
            }
            h hVarF = F();
            if (hVarF != null && !TextUtils.isEmpty(hVarF.a())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", hVarF.a());
                jSONObject4.put("height", hVarF.c());
                jSONObject4.put("width", hVarF.b());
                jSONObject.put("cover_image", jSONObject4);
            }
            Object objAb = ab();
            if (objAb != null) {
                jSONObject.put("session_params", objAb);
            }
            c cVarM = m();
            if (cVarM != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("click_upper_content_area", cVarM.a);
                jSONObject5.put("click_upper_non_content_area", cVarM.b);
                jSONObject5.put("click_lower_content_area", cVarM.c);
                jSONObject5.put("click_lower_non_content_area", cVarM.d);
                jSONObject5.put("click_button_area", cVarM.e);
                jSONObject5.put("click_video_area", cVarM.f);
                jSONObject.put("click_area", jSONObject5);
            }
            AdSlot adSlotN = n();
            if (adSlotN != null) {
                jSONObject.put("adslot", adSlotN.toJsonObj());
            }
            List<h> listH = H();
            if (listH != null) {
                JSONArray jSONArray = new JSONArray();
                for (h hVar : listH) {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("url", hVar.a());
                    jSONObject6.put("height", hVar.c());
                    jSONObject6.put("width", hVar.b());
                    jSONArray.put(jSONObject6);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> listJ = J();
            if (listJ != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = listJ.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> listK = K();
            if (listK != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = listK.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray3);
            }
            List<String> listL = L();
            if (listL != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<String> it3 = listL.iterator();
                while (it3.hasNext()) {
                    jSONArray4.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", I());
            jSONObject.put("title", M());
            jSONObject.put(InMobiNetworkValues.DESCRIPTION, N());
            jSONObject.put("ext", S());
            jSONObject.put("image_mode", T());
            jSONObject.put("cover_click_area", s());
            jSONObject.put("is_playable", w());
            jSONObject.put("intercept_flag", o());
            jSONObject.put("button_text", O());
            jSONObject.put("ad_logo", k());
            jSONObject.put("video_adaptation", j());
            jSONObject.put("feed_video_opentype", h());
            jSONObject.put("orientation", ad());
            jSONObject.put("aspect_ratio", ae());
            b bVarQ = Q();
            if (bVarQ != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("app_name", bVarQ.b());
                jSONObject7.put("package_name", bVarQ.c());
                jSONObject7.put("download_url", bVarQ.a());
                jSONObject7.put("score", bVarQ.d());
                jSONObject7.put("comment_num", bVarQ.e());
                jSONObject7.put("app_size", bVarQ.f());
                jSONObject.put(TapjoyConstants.TJC_APP_PLACEMENT, jSONObject7);
            }
            e eVarR = R();
            if (eVarR != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("deeplink_url", eVarR.a());
                jSONObject8.put("fallback_url", eVarR.b());
                jSONObject8.put("fallback_type", eVarR.c());
                jSONObject.put("deep_link", jSONObject8);
            }
            List<FilterWord> listU = U();
            if (listU != null) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator<FilterWord> it4 = listU.iterator();
                while (it4.hasNext()) {
                    JSONObject jSONObjectB = b(it4.next());
                    if (jSONObjectB != null) {
                        jSONArray5.put(jSONObjectB);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            jSONObject.put("count_down", X());
            jSONObject.put("expiration_time", W());
            o oVarB = B();
            if (oVarB != null) {
                jSONObject.put("video", oVarB.l());
            }
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("if_send_click", A());
            jSONObject.put("download_conf", jSONObject9);
            if (aa() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = aa().entrySet();
                if (setEntrySet != null && !setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            a aVarZ = z();
            if (aVarZ != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", aVarZ.b());
                jSONObject11.put(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5, aVarZ.c());
                jSONObject11.put("url", aVarZ.d());
                jSONObject11.put("data", aVarZ.e());
                jSONObject11.put("diff_data", aVarZ.f());
                jSONObject11.put(MediationMetaData.KEY_VERSION, aVarZ.a());
                jSONObject11.put("dynamic_creative", aVarZ.g());
                jSONObject.put("tpl_info", jSONObject11);
            }
            jSONObject.put("market_url", ac());
            jSONObject.put("auction_price", i());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject b(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(b(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean b(i iVar) {
        return iVar != null && iVar.w() && iVar.f() == 1;
    }

    public static boolean c(i iVar) {
        return iVar != null && iVar.w() && iVar.f() == 0;
    }

    public static boolean a(i iVar, boolean z, boolean z2, boolean z3) {
        o oVar;
        o oVar2;
        if (z3 || iVar == null || (oVar = iVar.A) == null || TextUtils.isEmpty(oVar.i())) {
            return false;
        }
        if (iVar != null && (oVar2 = iVar.A) != null && oVar2.a() == 1) {
            q.b("MaterialMeta", "can show end card follow js");
            return z2;
        }
        q.b("MaterialMeta", "can show end card follow js WebViewClient");
        return z;
    }

    public static boolean d(i iVar) {
        o oVar;
        return (iVar == null || (oVar = iVar.A) == null || oVar.a() != 1) ? false : true;
    }

    /* JADX INFO: compiled from: MaterialMeta.java */
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;

        public String a() {
            return this.f;
        }

        public void a(String str) {
            this.f = str;
        }

        public String b() {
            return this.a;
        }

        public void b(String str) {
            this.a = str;
        }

        public String c() {
            return this.b;
        }

        public void c(String str) {
            this.b = str;
        }

        public String d() {
            return this.c;
        }

        public void d(String str) {
            this.c = str;
        }

        public String e() {
            return this.d;
        }

        public void e(String str) {
            this.d = str;
        }

        public String f() {
            return this.e;
        }

        public void f(String str) {
            this.e = str;
        }

        public String g() {
            return this.g;
        }

        public void g(String str) {
            this.g = str;
        }
    }

    public static boolean e(i iVar) {
        if (iVar == null) {
            return false;
        }
        return iVar.T() == 5 || iVar.T() == 15 || iVar.T() == 50;
    }
}
