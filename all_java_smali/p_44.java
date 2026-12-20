package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.adnet.err.VAdError;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.yodo1.mas.mediation.pangle.BuildConfig;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetApiImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class p implements o<com.bytedance.sdk.openadsdk.d.a> {
    private static volatile boolean g = false;
    private static boolean h = true;
    private final Context a;
    private long e;
    private int f;
    private final ExecutorService c = Executors.newFixedThreadPool(1);
    private final boolean b = f();
    private final String d = i();

    private int a(int i) {
        return 10000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, String str, int i, a aVar, int i2, String str2) {
    }

    private static String b(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i != 480) {
            return i != 640 ? "mdpi" : "xxxhdpi";
        }
        return "xxhdpi";
    }

    p(Context context) {
        this.a = context;
    }

    private void c(JSONObject jSONObject) throws JSONException {
        int iG = g.b().g();
        if ((n.h().s() == -1 && ag.p()) || n.h().s() == 1) {
            if (iG == 1 || iG == -1 || g.b().h() == 1) {
                return;
            }
            jSONObject.put("ip", d());
            return;
        }
        if (n.h().s() == 1 && iG == 0) {
            jSONObject.put("ip", d());
            return;
        }
        boolean z = false;
        boolean z2 = n.h().s() == 1 && (iG == 1 || iG == -1);
        if (n.h().s() == -1 && iG == 1) {
            z = true;
        }
        if (z2 || z || g.b().h() == 1) {
            return;
        }
        jSONObject.put("ip", d());
    }

    private JSONObject a(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.j jVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strC = (jVar == null || TextUtils.isEmpty(jVar.a)) ? ag.c() : jVar.a;
            if (i == 7) {
                if (jVar != null && jVar.b > 0) {
                    jSONObject2.put("req_type", jVar.b);
                }
            } else if (i == 8 && jVar != null && jVar.c > 0) {
                jSONObject2.put("req_type", jVar.c);
            }
            try {
                String strE = n.h().e();
                String strF = n.h().f();
                if (strE != null && strF != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(MediationMetaData.KEY_VERSION, strE);
                    jSONObject3.put("param", strF);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put("request_id", strC);
            jSONObject2.put("ad_sdk_version", BuildConfig.SDK_VERSION_NAME);
            jSONObject2.put("source_type", TapjoyConstants.TJC_APP_PLACEMENT);
            jSONObject2.put(TapjoyConstants.TJC_APP_PLACEMENT, c());
            JSONObject jSONObjectE = com.bytedance.sdk.openadsdk.utils.h.e(this.a);
            if (jSONObjectE != null && adSlot != null && adSlot.getOrientation() > 0) {
                jSONObjectE.put("orientation", adSlot.getOrientation());
            }
            c(jSONObject2);
            jSONObject2.put("device", jSONObjectE);
            jSONObject2.put("user", b());
            jSONObject2.put("ua", ag.b());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(a(adSlot, i, jVar));
            jSONObject2.put("adslots", jSONArray);
            a(jSONObject2, jVar);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strC != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strC);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.openadsdk.utils.i.a(strConcat));
            jSONObject = com.bytedance.sdk.openadsdk.utils.a.a(jSONObject2);
            jSONObject.put("ad_sdk_version", BuildConfig.SDK_VERSION_NAME);
            jSONObject.put("oversea_version_type", 1);
            return jSONObject;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void a(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.e.j jVar) {
        if (jVar == null || jVar.d == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jVar.d);
        } catch (Exception unused) {
        }
    }

    private boolean a(String str) {
        if (com.bytedance.sdk.openadsdk.core.c.b.a()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.c.b.a(str)) {
            return false;
        }
        String strB = com.bytedance.sdk.openadsdk.core.c.b.b();
        if (!TextUtils.isEmpty(strB)) {
            com.bytedance.sdk.openadsdk.d.e.a(this.a, strB, System.currentTimeMillis());
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.e.j jVar, final int i, final o.a aVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            k.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.p.1
                @Override // java.lang.Runnable
                public void run() {
                    p.this.b(adSlot, jVar, i, aVar);
                }
            });
        } else {
            b(adSlot, jVar, i, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.e.j jVar, final int i, final o.a aVar) {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            if (aVar != null) {
                aVar.a(1000, "The ad request switch is turned off, please contact the pangolin administrator.");
                return;
            }
            return;
        }
        if (!n.h().u()) {
            if (aVar != null) {
                aVar.a(-16, f.a(-16));
                return;
            }
            return;
        }
        if (!q.a().c()) {
            if (aVar != null) {
                aVar.a(4001, f.a(4001));
                return;
            }
            return;
        }
        if (b(aVar)) {
            com.bytedance.sdk.openadsdk.core.h.c.a((com.bytedance.sdk.openadsdk.core.h.b) null).a(false);
            if (aVar == null) {
                return;
            }
            if (a(adSlot.getCodeId())) {
                aVar.a(-8, f.a(-8));
                return;
            }
            if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                com.bytedance.sdk.openadsdk.utils.q.b("bidding", "getAd bidAdm is valid，it will directly parse the returned advertisement: BidAdm->MD5->" + com.bytedance.sdk.openadsdk.k.g.b.a(adSlot.getBidAdm()));
                try {
                    JSONObject jSONObjectA = a(new JSONObject(adSlot.getBidAdm()));
                    if (jSONObjectA == null) {
                        a(aVar);
                        return;
                    }
                    a aVarA = a.a(jSONObjectA, adSlot, jVar);
                    i.a(this.a, aVarA.i);
                    if (aVarA.d != 20000) {
                        aVar.a(aVarA.d, aVarA.e);
                        return;
                    } else if (aVarA.h == null) {
                        a(aVar);
                        return;
                    } else {
                        aVarA.h.c(jSONObjectA.toString());
                        aVar.a(aVarA.h);
                        return;
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.c("NetApiImpl", "get ad error: ", th);
                    a(aVar);
                    return;
                }
            }
            final JSONObject jSONObjectA2 = a(adSlot, jVar, i);
            if (jSONObjectA2 == null) {
                aVar.a(-9, f.a(-9));
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final AtomicLong atomicLong = new AtomicLong(jCurrentTimeMillis);
            final AtomicLong atomicLong2 = new AtomicLong(jCurrentTimeMillis);
            new com.bytedance.sdk.adnet.b.f(1, ag.i("/api/ad/union/sdk/get_ads/"), jSONObjectA2, new com.bytedance.sdk.adnet.core.m.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.2
                @Override // com.bytedance.sdk.adnet.core.m.a
                public void a(com.bytedance.sdk.adnet.core.m<JSONObject> mVar) {
                    atomicLong.set(System.currentTimeMillis());
                    JSONObject jSONObjectA3 = p.this.a(mVar.a);
                    if (jSONObjectA3 == null) {
                        p.this.a(aVar);
                        p.this.a(mVar.e, adSlot.getCodeId(), i, null, -1, "mate parse_fail");
                        return;
                    }
                    try {
                        a aVarA2 = a.a(jSONObjectA3, adSlot, jVar);
                        i.a(p.this.a, aVarA2.i);
                        if (aVarA2.d != 20000) {
                            if (!n.h().l() && aVarA2.d == 40029) {
                                aVar.a(-100, f.a(-100));
                            } else {
                                aVar.a(aVarA2.d, aVarA2.e);
                            }
                            p.this.a(mVar.e, adSlot.getCodeId(), i, aVarA2, aVarA2.d, String.valueOf(aVarA2.f));
                            return;
                        }
                        if (aVarA2.h == null) {
                            p.this.a(aVar);
                            p.this.a(mVar.e, adSlot.getCodeId(), i, aVarA2, -1, "parse_fail");
                            return;
                        }
                        aVarA2.h.c(jSONObjectA3.toString());
                        atomicLong2.set(System.currentTimeMillis());
                        aVar.a(aVarA2.h);
                        Map<String, com.bytedance.sdk.openadsdk.core.e.i> mapA = com.bytedance.sdk.openadsdk.core.e.a.a(aVarA2.h);
                        if (mapA != null) {
                            com.bytedance.sdk.openadsdk.e.a.a().a(mapA);
                        }
                        if (aVarA2.h.b() == null || aVarA2.h.b().isEmpty()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.e.i iVar = aVarA2.h.b().get(0);
                        String strB = ag.b(i);
                        HashMap map = new HashMap();
                        if (jVar != null && jVar.f > 0) {
                            map.put("client_start_time", Long.valueOf(jCurrentTimeMillis - jVar.f));
                            map.put("load_ts", Long.valueOf(jVar.f));
                            map.put("total_time", Long.valueOf(atomicLong2.get() - jVar.f));
                        }
                        map.put("request_ts", Long.valueOf(jCurrentTimeMillis));
                        map.put("s_revice_ts", Long.valueOf(aVarA2.b));
                        map.put("s_send_ts", Long.valueOf(aVarA2.c));
                        map.put("c_revice_ts", Long.valueOf(atomicLong.get()));
                        map.put("c_end_ts", Long.valueOf(atomicLong2.get()));
                        map.put("network_time", Long.valueOf(mVar.f));
                        map.put("go_time", Long.valueOf(aVarA2.b - jCurrentTimeMillis));
                        map.put("sever_time", Integer.valueOf(aVarA2.a));
                        map.put("back_time", Long.valueOf(atomicLong.get() - aVarA2.c));
                        map.put("client_end_time", Long.valueOf(atomicLong2.get() - atomicLong.get()));
                        com.bytedance.sdk.openadsdk.d.e.a(iVar, strB, map);
                    } catch (Throwable th2) {
                        com.bytedance.sdk.openadsdk.utils.q.c("NetApiImpl", "get ad error: ", th2);
                        p.this.a(aVar);
                        p.this.a(mVar.e, adSlot.getCodeId(), i, null, -1, "parse_fail");
                    }
                }

                @Override // com.bytedance.sdk.adnet.core.m.a
                public void b(com.bytedance.sdk.adnet.core.m<JSONObject> mVar) {
                    int i2;
                    VAdError vAdError = mVar.c;
                    if (vAdError instanceof com.bytedance.sdk.adnet.err.e) {
                        p.this.a(aVar);
                        p.this.a(mVar.e, adSlot.getCodeId(), i, null, -1, f.a(-1));
                        return;
                    }
                    String strA = f.a(-2);
                    if (vAdError == null || mVar == null) {
                        i2 = -2;
                    } else {
                        int i3 = (int) mVar.h;
                        strA = vAdError.getMessage();
                        i2 = i3;
                    }
                    aVar.a(i2, strA);
                    p.this.a(mVar.e, adSlot.getCodeId(), i, null, i2, vAdError instanceof com.bytedance.sdk.adnet.err.g ? "SocketTimeout" : strA);
                }
            }) { // from class: com.bytedance.sdk.openadsdk.core.p.3
                @Override // com.bytedance.sdk.adnet.core.Request
                public Map<String, String> getHeaders() throws com.bytedance.sdk.adnet.err.a {
                    HashMap map = new HashMap();
                    String strC = s.c(jSONObjectA2.toString());
                    if (strC != null) {
                        map.put("ss-sign", strC);
                    }
                    return map;
                }
            }.setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(a(i)).b(0)).setUserAgent(ag.b()).setShouldCache(false).build(com.bytedance.sdk.openadsdk.j.e.c().f());
        }
    }

    private boolean d(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.d.i a(List<com.bytedance.sdk.openadsdk.d.a> list) {
        String message;
        com.bytedance.sdk.adnet.core.m mVar = null;
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        try {
            a(list.get(0));
            jSONObject.put("header", e());
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.d.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().b);
            }
            jSONObject.put("event", jSONArray);
            jSONObject.put("_gen_time", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectA = com.bytedance.sdk.openadsdk.utils.a.a(jSONObject);
        JSONObject jSONObject2 = !d(jSONObjectA) ? jSONObject : jSONObjectA;
        com.bytedance.sdk.openadsdk.utils.q.b("adevent", "adevent is :" + jSONObject.toString());
        final Map<String, String> mapF = f(jSONObject2);
        com.bytedance.sdk.adnet.b.i iVarA = com.bytedance.sdk.adnet.b.i.a();
        new com.bytedance.sdk.adnet.b.f(1, af.b(ag.k()), jSONObject2, iVarA) { // from class: com.bytedance.sdk.openadsdk.core.p.4
            @Override // com.bytedance.sdk.adnet.core.Request
            public Map<String, String> getHeaders() throws com.bytedance.sdk.adnet.err.a {
                return mapF;
            }
        }.setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).setUserAgent(ag.b()).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        try {
            mVar = iVarA.get();
        } catch (Throwable unused2) {
        }
        boolean z2 = mVar != null && g((JSONObject) mVar.a);
        int i = mVar != null ? (int) mVar.h : 0;
        if (z2 || i != 200) {
            message = (mVar == null || mVar.c == null) ? "error unknown" : mVar.c.getMessage();
        } else {
            message = "server say not success";
            z = true;
        }
        e(jSONObject);
        return new com.bytedance.sdk.openadsdk.d.i(z2, i, message, z);
    }

    private void e(JSONObject jSONObject) {
        if (g.b().s()) {
            try {
                jSONObject.getJSONObject("header").put("aid", "4562");
            } catch (Exception e) {
                e.printStackTrace();
            }
            JSONObject jSONObjectA = com.bytedance.sdk.openadsdk.utils.a.a(jSONObject);
            JSONObject jSONObject2 = !d(jSONObjectA) ? jSONObject : jSONObjectA;
            final Map<String, String> mapF = f(jSONObject2);
            new com.bytedance.sdk.adnet.b.f(1, ag.l(), jSONObject2, com.bytedance.sdk.adnet.b.i.a()) { // from class: com.bytedance.sdk.openadsdk.core.p.5
                @Override // com.bytedance.sdk.adnet.core.Request
                public Map<String, String> getHeaders() throws com.bytedance.sdk.adnet.err.a {
                    return mapF;
                }
            }.setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).setUserAgent(ag.b()).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(com.bytedance.sdk.openadsdk.core.e.i iVar, List<FilterWord> list) {
        JSONObject jSONObjectB;
        if (com.bytedance.sdk.openadsdk.core.h.d.a() && (jSONObjectB = b(iVar, list)) != null) {
            new com.bytedance.sdk.adnet.b.h(1, ag.i("/api/ad/union/dislike_event/"), com.bytedance.sdk.openadsdk.utils.a.a(jSONObjectB), null).setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        }
    }

    private JSONObject b(com.bytedance.sdk.openadsdk.core.e.i iVar, List<FilterWord> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Constants.ParametersKeys.ACTION, "dislike");
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", BuildConfig.SDK_VERSION_NAME);
            jSONObject2.put("extra", iVar.S());
            jSONObject2.put("filter_words", b(list));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONArray b(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private Map<String, String> f(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (d(jSONObject)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    private boolean g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString(TJAdUnitConstants.String.MESSAGE).equalsIgnoreCase(BannerJSAdapter.SUCCESS);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(o.a aVar) {
        aVar.a(-1, f.a(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(o.b bVar) {
        bVar.a(-1, f.a(-1));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006c A[Catch: JSONException -> 0x007b, TRY_LEAVE, TryCatch #0 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:9:0x004a, B:11:0x006c, B:8:0x0030, B:5:0x002a), top: B:14:0x0005, inners: #1 }] */
    private JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", g.b().d());
            jSONObject.put("name", g.b().e());
            h(jSONObject);
            Context contextA = n.a();
            String packageResourcePath = "";
            if (contextA != null) {
                try {
                    packageResourcePath = contextA.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.e("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
                jSONObject.put("package_install_path", packageResourcePath);
                ag.a(jSONObject, false);
                jSONObject.put("is_paid_app", g.b().i());
                if (s.b(i.a(this.a)) != null) {
                    jSONObject.put("apk_sign", s.b(i.a(this.a)));
                }
            } else {
                jSONObject.put("package_install_path", packageResourcePath);
                ag.a(jSONObject, false);
                jSONObject.put("is_paid_app", g.b().i());
                if (s.b(i.a(this.a)) != null) {
                    jSONObject.put("apk_sign", s.b(i.a(this.a)));
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", n.h().v());
            jSONObject.put("lmt", com.bytedance.sdk.openadsdk.utils.h.b());
            jSONObject.put("coppa", g.b().h());
            jSONObject.put("gdpr", g.b().g());
            jSONObject.put("is_gdpr_user", n.h().s());
            jSONObject.put("ccpa", g.b().v());
            a(jSONObject, "keywords", g.b().j());
            a(jSONObject, "data", g.b().k());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private void h(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", ag.d());
            jSONObject.put("version_code", ag.e());
            jSONObject.put(MediationMetaData.KEY_VERSION, ag.f());
        } catch (Exception unused) {
        }
    }

    private String d() {
        return com.bytedance.sdk.openadsdk.utils.h.a(true);
    }

    private JSONObject a(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.e.j jVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put("creative_id", adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            int adCount = 1;
            if (jVar != null) {
                jSONObject.put("render_method", jVar.e);
                if (jVar.e == 1) {
                    a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (jVar.e == 2) {
                    a(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", n.h().h(adSlot.getCodeId()));
            jSONObject.put("pos", AdSlot.getPosition(i));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i == 9 || i == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            int adCount2 = adSlot.getAdCount();
            if (adCount2 < 1) {
                adCount2 = 1;
            }
            if (adCount2 > 3) {
                adCount2 = 3;
            }
            if (i != 7 && i != 8) {
                adCount = adCount2;
            }
            if (jVar != null && jVar.d != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void a(JSONObject jSONObject, String str, float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void a(com.bytedance.sdk.openadsdk.d.a aVar) {
        if (aVar == null || aVar.b == null) {
            return;
        }
        String strOptString = aVar.b.optString("log_extra", "");
        long jE = ag.e(strOptString);
        int iF = ag.f(strOptString);
        if (jE == 0) {
            jE = this.e;
        }
        this.e = jE;
        if (iF == 0) {
            iF = this.f;
        }
        this.f = iF;
    }

    private JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ua", ag.b());
            jSONObject.put("ad_sdk_version", BuildConfig.SDK_VERSION_NAME);
            jSONObject.put("sim_op", a(this.a));
            jSONObject.put(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, this.b ? 1 : 0);
            jSONObject.put(TapjoyConstants.TJC_DEVICE_TIMEZONE, h());
            jSONObject.put("access", com.bytedance.sdk.openadsdk.utils.t.g(this.a));
            jSONObject.put("os", Constants.JAVASCRIPT_INTERFACE_NAME);
            jSONObject.put(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(TapjoyConstants.TJC_DEVICE_TYPE_NAME, this.d);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put(TapjoyConstants.TJC_DEVICE_MANUFACTURER, Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", ah.d(this.a) + "x" + ah.c(this.a));
            jSONObject.put("display_density", b(ah.g(this.a)));
            jSONObject.put("density_dpi", ah.g(this.a));
            jSONObject.put("device_id", i.a(this.a));
            jSONObject.put("aid", "1371");
            jSONObject.put("rom", g());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.f);
            jSONObject.put("uid", this.e);
            jSONObject.put("google_aid", com.a.a.a.a.b.a.a().b());
            jSONObject.put("locale_language", com.bytedance.sdk.openadsdk.utils.h.c());
            jSONObject.put("screen_bright", Math.ceil(com.bytedance.sdk.openadsdk.utils.h.d() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", com.bytedance.sdk.openadsdk.utils.h.a() ? 0 : 1);
            com.bytedance.sdk.openadsdk.core.h.e eVarH = n.h();
            if (eVarH.s("mnc")) {
                jSONObject.put("mnc", ab.c());
            }
            if (eVarH.s("mcc")) {
                jSONObject.put("mcc", ab.b());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean f() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    private static String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager == null ? "" : telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String g() {
        StringBuilder sb = new StringBuilder();
        try {
            if (com.bytedance.sdk.openadsdk.utils.z.e()) {
                sb.append("MIUI-");
            } else if (com.bytedance.sdk.openadsdk.utils.z.b()) {
                sb.append("FLYME-");
            } else {
                String strN = com.bytedance.sdk.openadsdk.utils.z.n();
                if (com.bytedance.sdk.openadsdk.utils.z.a(strN)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strN)) {
                    sb.append(strN);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private static int h() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String i() {
        if (com.bytedance.sdk.openadsdk.utils.h.c(this.a)) {
            return "tv";
        }
        return com.bytedance.sdk.openadsdk.utils.h.b(this.a) ? "android_pad" : TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
    }

    /* JADX INFO: compiled from: NetApiImpl.java */
    public static class a {
        final int a;
        final long b;
        final long c;
        final int d;
        final String e;
        final int f;
        final String g;
        public final com.bytedance.sdk.openadsdk.core.e.a h;
        final String i;

        private a(String str, int i, int i2, String str2, int i3, String str3, com.bytedance.sdk.openadsdk.core.e.a aVar, long j, long j2) {
            this.a = i;
            this.d = i2;
            this.e = str2;
            this.g = str3;
            this.h = aVar;
            this.i = str;
            this.f = i3;
            this.b = j;
            this.c = j2;
        }

        public static a a(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.j jVar) {
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt(IronSourceConstants.EVENTS_ERROR_REASON);
            com.bytedance.sdk.openadsdk.core.e.a aVarA = com.bytedance.sdk.openadsdk.core.b.a(jSONObject, adSlot, jVar);
            if (aVarA != null) {
                aVarA.a(jSONObject.optLong("request_after"));
            }
            return new a(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, aVarA, jOptLong, jOptLong2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(JSONObject jSONObject, final o.b bVar) {
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            if (bVar != null) {
                bVar.a(1000, "The ad request switch is turned off, please contact the pangolin administrator.");
            }
        } else {
            if (jSONObject == null || bVar == null) {
                return;
            }
            new com.bytedance.sdk.adnet.b.f(1, ag.i("/api/ad/union/sdk/reward_video/reward/"), com.bytedance.sdk.openadsdk.utils.a.a(jSONObject), new com.bytedance.sdk.adnet.core.m.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.6
                @Override // com.bytedance.sdk.adnet.core.m.a
                public void a(com.bytedance.sdk.adnet.core.m<JSONObject> mVar) {
                    if (mVar == null || mVar.a == null) {
                        p.this.a(bVar);
                        return;
                    }
                    int iOptInt = mVar.a.optInt("cypher", -1);
                    String strOptString = mVar.a.optString(TJAdUnitConstants.String.MESSAGE);
                    JSONObject jSONObject2 = mVar.a;
                    String strB = iOptInt == 3 ? com.bytedance.sdk.openadsdk.utils.a.b(strOptString) : null;
                    if (!TextUtils.isEmpty(strB)) {
                        try {
                            jSONObject2 = new JSONObject(strB);
                        } catch (Throwable unused) {
                        }
                    }
                    b bVarA = b.a(jSONObject2);
                    if (bVarA.a != 20000) {
                        bVar.a(bVarA.a, f.a(bVarA.a));
                    } else if (bVarA.c == null) {
                        p.this.a(bVar);
                    } else {
                        bVar.a(bVarA);
                    }
                }

                @Override // com.bytedance.sdk.adnet.core.m.a
                public void b(com.bytedance.sdk.adnet.core.m<JSONObject> mVar) {
                    String strA = f.a(-2);
                    int i = mVar != null ? (int) mVar.h : -2;
                    if (mVar != null && mVar.c != null) {
                        strA = mVar.c.getMessage();
                    }
                    bVar.a(i, strA);
                }
            }).setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        }
    }

    /* JADX INFO: compiled from: NetApiImpl.java */
    public static class b {
        public final int a;
        public final boolean b;
        public final com.bytedance.sdk.openadsdk.core.e.n c;

        private b(int i, boolean z, com.bytedance.sdk.openadsdk.core.e.n nVar) {
            this.a = i;
            this.b = z;
            this.c = nVar;
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.e.n nVar = new com.bytedance.sdk.openadsdk.core.e.n();
            if (jSONObjectOptJSONObject != null) {
                try {
                    nVar.a(jSONObjectOptJSONObject.optInt(IronSourceConstants.EVENTS_ERROR_REASON));
                    nVar.b(jSONObjectOptJSONObject.optInt("corp_type"));
                    nVar.c(jSONObjectOptJSONObject.optInt("reward_amount"));
                    nVar.a(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return new b(iOptInt, zOptBoolean, nVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            if (h) {
                int iOptInt = jSONObject.optInt("cypher", -1);
                String strOptString = jSONObject.optString(TJAdUnitConstants.String.MESSAGE);
                String strOptString2 = jSONObject.optString("auction_price", "");
                if (iOptInt == 3) {
                    strOptString = com.bytedance.sdk.openadsdk.utils.a.b(strOptString);
                }
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject2 = jSONObject;
                } else {
                    jSONObject2 = new JSONObject(strOptString);
                    try {
                        jSONObject2.put("auction_price", strOptString2);
                    } catch (Throwable unused) {
                    }
                }
            } else {
                jSONObject2 = jSONObject;
            }
        } catch (Throwable unused2) {
        }
        return h ? jSONObject2 : jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.d.i b(JSONObject jSONObject) {
        int i;
        boolean z;
        int i2;
        if (!com.bytedance.sdk.openadsdk.core.h.d.a() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.adnet.b.i iVarA = com.bytedance.sdk.adnet.b.i.a();
        boolean z2 = true;
        new com.bytedance.sdk.adnet.b.f(1, ag.i("/api/ad/union/sdk/stats/batch/"), com.bytedance.sdk.openadsdk.utils.a.a(jSONObject), iVarA).setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).setUserAgent(ag.b()).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        String message = "error unknown";
        boolean z3 = false;
        try {
            com.bytedance.sdk.adnet.core.m mVar = iVarA.get();
            if (mVar == null) {
                return new com.bytedance.sdk.openadsdk.d.i(false, 0, "error unknown", false);
            }
            if (mVar.a != 0) {
                int iOptInt = ((JSONObject) mVar.a).optInt("code", -1);
                message = ((JSONObject) mVar.a).optString("data", "");
                z = iOptInt == 20000;
                if (iOptInt != 60005) {
                    z2 = false;
                }
            } else {
                z2 = false;
                z = false;
            }
            try {
                i2 = (int) mVar.h;
                try {
                    if (mVar.c != null) {
                        message = mVar.c.getMessage();
                    }
                } catch (Throwable unused) {
                    i = i2;
                    z3 = z;
                    z = z3;
                    i2 = i;
                }
            } catch (Throwable unused2) {
                z3 = z;
                i = 0;
            }
            return new com.bytedance.sdk.openadsdk.d.i(z, i2, message, z2);
        } catch (Throwable unused3) {
            i = 0;
            z2 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.core.e.l a() {
        com.bytedance.sdk.adnet.core.m mVar;
        if (!com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return null;
        }
        com.bytedance.sdk.adnet.b.i iVarA = com.bytedance.sdk.adnet.b.i.a();
        new com.bytedance.sdk.adnet.b.j(0, af.b(n.h().q()), iVarA).setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).setShouldCache(false).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        try {
            mVar = iVarA.get();
        } catch (Exception unused) {
            mVar = null;
        }
        if (mVar == null || !mVar.a()) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.core.e.l.d((String) mVar.a);
    }

    private boolean b(o.a aVar) {
        if (!g) {
            if (com.bytedance.sdk.openadsdk.utils.m.a(n.a())) {
                g = true;
            } else if (aVar != null) {
                aVar.a(-15, f.a(-15));
                g = false;
            }
        }
        return g;
    }
}
