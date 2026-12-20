package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TTAndroidObject.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class w implements com.bytedance.sdk.openadsdk.f.b, ai.a {
    private static final Map<String, Boolean> f;
    private com.bytedance.sdk.openadsdk.h.h A;
    private List<com.bytedance.sdk.openadsdk.core.e.i> C;
    private HashMap<String, h> D;
    private com.bytedance.sdk.openadsdk.d.q G;
    private com.bytedance.sdk.openadsdk.g.a.q H;
    private String I;
    protected Map<String, Object> a;
    boolean b;
    private WeakReference<SSWebView> d;
    private WeakReference<Context> g;
    private com.bytedance.sdk.openadsdk.f.c h;
    private String i;
    private WeakReference<View> j;
    private String k;
    private int l;
    private String m;
    private int n;
    private com.bytedance.sdk.openadsdk.core.e.i p;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.j q;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.g r;
    private JSONObject s;
    private com.bytedance.sdk.openadsdk.f.d t;
    private com.bytedance.sdk.openadsdk.h.a u;
    private com.bytedance.sdk.openadsdk.h.e v;
    private com.bytedance.sdk.openadsdk.h.d w;
    private JSONObject x;
    private com.bytedance.sdk.openadsdk.core.b.d y;
    private com.bytedance.sdk.openadsdk.h.b z;
    private boolean o = true;
    private boolean B = true;
    private boolean E = false;
    private boolean F = false;
    boolean c = false;
    private boolean J = false;
    private ai e = new ai(Looper.getMainLooper(), this);

    /* JADX INFO: compiled from: TTAndroidObject.java */
    public static class a {
        public String a;
        public String b;
        public String c;
        public JSONObject d;
        public int e;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f = concurrentHashMap;
        concurrentHashMap.put("log_event", Boolean.TRUE);
        f.put("private", Boolean.TRUE);
        f.put("dispatch_message", Boolean.TRUE);
        f.put("custom_event", Boolean.TRUE);
        f.put("log_event_v3", Boolean.TRUE);
    }

    public w(Context context) {
        this.g = new WeakReference<>(context);
    }

    public w a(SSWebView sSWebView) {
        com.bytedance.sdk.openadsdk.g.a.q qVarB = com.bytedance.sdk.openadsdk.g.a.q.a(sSWebView).a("ToutiaoJSBridge").a(new com.bytedance.sdk.openadsdk.g.a.l() { // from class: com.bytedance.sdk.openadsdk.core.w.1
            @Override // com.bytedance.sdk.openadsdk.g.a.l
            public <T> T a(String str, Type type) {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.l
            public <T> String a(T t) {
                return null;
            }
        }).a(g.b().s()).b(true).a().b();
        this.H = qVarB;
        com.bytedance.sdk.openadsdk.g.b.c.a(qVarB, this);
        com.bytedance.sdk.openadsdk.g.b.a.a(this.H, this);
        com.bytedance.sdk.openadsdk.g.b.b.a(this.H, this);
        return this;
    }

    private WebView k() {
        WeakReference<SSWebView> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public w b(SSWebView sSWebView) {
        this.d = new WeakReference<>(sSWebView);
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.d.q qVar) {
        this.G = qVar;
        return this;
    }

    public w a(boolean z) {
        this.b = z;
        return this;
    }

    public w b(boolean z) {
        this.F = z;
        return this;
    }

    public w a(String str) {
        this.i = str;
        return this;
    }

    public w a(View view) {
        this.j = new WeakReference<>(view);
        return this;
    }

    private JSONObject l() {
        try {
            View view = this.j.get();
            SSWebView sSWebView = this.d.get();
            if (view != null && sSWebView != null) {
                int[] iArrB = ah.b(view);
                int[] iArrB2 = ah.b(sSWebView);
                if (iArrB != null && iArrB2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", ah.c(n.a(), iArrB[0] - iArrB2[0]));
                    jSONObject.put("y", ah.c(n.a(), iArrB[1] - iArrB2[1]));
                    jSONObject.put("w", ah.c(n.a(), view.getWidth()));
                    jSONObject.put("h", ah.c(n.a(), view.getHeight()));
                    jSONObject.put("isExist", true);
                    return jSONObject;
                }
                com.bytedance.sdk.openadsdk.utils.q.e("TTAndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
                return null;
            }
            com.bytedance.sdk.openadsdk.utils.q.e("TTAndroidObject", "setCloseButtonInfo error closeButton is null");
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.utils.q.a("TTAndroidObject", "setCloseButtonInfo error", th);
            return null;
        }
    }

    public w a(int i) {
        this.n = i;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        this.p = iVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.h.b bVar) {
        this.z = bVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.h.h hVar) {
        this.A = hVar;
        return this;
    }

    public boolean a() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.p;
        return iVar != null && iVar.e();
    }

    public w b(String str) {
        this.k = str;
        return this;
    }

    public w b(int i) {
        this.l = i;
        return this;
    }

    public w c(String str) {
        this.m = str;
        return this;
    }

    private List<String> m() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    public w a(Map<String, Object> map) {
        this.a = map;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar) {
        this.q = jVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.nativeexpress.g gVar) {
        this.r = gVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.f.d dVar) {
        this.t = dVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.core.b.d dVar) {
        this.y = dVar;
        return this;
    }

    public w c(boolean z) {
        this.B = z;
        return this;
    }

    public w a(JSONObject jSONObject) {
        this.s = jSONObject;
        return this;
    }

    public w b(JSONObject jSONObject) {
        this.x = jSONObject;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.h.a aVar) {
        this.u = aVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.h.e eVar) {
        this.v = eVar;
        return this;
    }

    public w a(com.bytedance.sdk.openadsdk.h.d dVar) {
        this.w = dVar;
        return this;
    }

    public boolean b() {
        return this.c;
    }

    private void a(JSONObject jSONObject, int i) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = m().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.a.a.a());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.a.a.e());
        jSONObject.put("aid", com.bytedance.sdk.openadsdk.a.a.b());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.a.a.c());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.a.a.d());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.a.a.f());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.a.a.a(n.a()));
    }

    private void c(JSONObject jSONObject) throws Exception {
        if (!TextUtils.isEmpty(this.i)) {
            jSONObject.put("cid", this.i);
        }
        if (!TextUtils.isEmpty(this.k)) {
            jSONObject.put("log_extra", this.k);
        }
        if (!TextUtils.isEmpty(this.m)) {
            jSONObject.put("download_url", this.m);
        }
        jSONObject.put("dc", TextUtils.isEmpty(n.h().r()) ? n.h().r() : "SG");
        jSONObject.put("language", ag.k(n.a()));
    }

    private void d(JSONObject jSONObject) throws Exception {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.p;
        if (iVar == null || TextUtils.isEmpty(iVar.g())) {
            return;
        }
        jSONObject.put("playable_style", this.p.g());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:179:0x0321 A[PHI: r5
      0x0321: PHI (r5v80 org.json.JSONObject) = (r5v75 org.json.JSONObject), (r5v81 org.json.JSONObject) binds: [B:178:0x031f, B:171:0x02f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public JSONObject a(a aVar, int i) throws Exception {
        byte b;
        JSONObject jSONObject;
        JSONObject jSONObjectL;
        Context context;
        WeakReference<Context> weakReference;
        Context context2;
        Context context3;
        if (!NotificationCompat.CATEGORY_CALL.equals(aVar.a)) {
            return null;
        }
        if (g.b().s()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[JSB-REQ] version:");
            sb.append(i);
            sb.append(" method:");
            sb.append(aVar.c);
            sb.append(" params=");
            sb.append(aVar.d != null ? aVar.d.toString() : "");
            Log.d("TTAndroidObject", sb.toString());
        }
        JSONObject jSONObject2 = new JSONObject();
        String str = aVar.c;
        int streamVolume = -1;
        switch (str.hashCode()) {
            case -2036781162:
                if (!str.equals("subscribe_app_ad")) {
                    b = -1;
                } else {
                    b = Ascii.FF;
                }
                break;
            case -1423303823:
                if (!str.equals("adInfo")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1330994877:
                if (!str.equals("pauseWebView")) {
                    b = -1;
                } else {
                    b = Ascii.FS;
                }
                break;
            case -1169135450:
                if (!str.equals("changeVideoState")) {
                    b = -1;
                } else {
                    b = Ascii.SYN;
                }
                break;
            case -844321441:
                if (!str.equals("webview_time_track")) {
                    b = -1;
                } else {
                    b = Ascii.RS;
                }
                break;
            case -800853518:
                if (!str.equals("clickEvent")) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case -794273169:
                if (!str.equals("appInfo")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -715147645:
                if (!str.equals("getScreenSize")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -511324706:
                if (!str.equals("openPrivacy")) {
                    b = -1;
                } else {
                    b = Ascii.US;
                }
                break;
            case -489318846:
                if (!str.equals("getMaterialMeta")) {
                    b = -1;
                } else {
                    b = Ascii.EM;
                }
                break;
            case -278382602:
                if (!str.equals("send_temai_product_ids")) {
                    b = -1;
                } else {
                    b = Ascii.CAN;
                }
                break;
            case -173752734:
                if (!str.equals("getTeMaiAds")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 27837080:
                if (!str.equals("download_app_ad")) {
                    b = -1;
                } else {
                    b = Ascii.CR;
                }
                break;
            case 105049135:
                if (!str.equals("unsubscribe_app_ad")) {
                    b = -1;
                } else {
                    b = Ascii.SI;
                }
                break;
            case 399543522:
                if (!str.equals("getCloseButtonInfo")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 402955465:
                if (!str.equals(Constants.ParametersKeys.IS_VIEWABLE)) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 442647767:
                if (!str.equals("sendReward")) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            case 571273292:
                if (!str.equals("dynamicTrack")) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 650209982:
                if (!str.equals("getTemplateInfo")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 672928467:
                if (!str.equals("cancel_download_app_ad")) {
                    b = -1;
                } else {
                    b = Ascii.SO;
                }
                break;
            case 711635577:
                if (!str.equals("getCurrentVideoState")) {
                    b = -1;
                } else {
                    b = Ascii.ETB;
                }
                break;
            case 885131792:
                if (!str.equals("getVolume")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 1107374321:
                if (!str.equals("pauseWebViewTimers")) {
                    b = -1;
                } else {
                    b = Ascii.GS;
                }
                break;
            case 1151744482:
                if (!str.equals("muteVideo")) {
                    b = -1;
                } else {
                    b = Ascii.NAK;
                }
                break;
            case 1237100796:
                if (!str.equals("renderDidFinish")) {
                    b = -1;
                } else {
                    b = Ascii.DC2;
                }
                break;
            case 1532142616:
                if (!str.equals("removeLoading")) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case 1634511418:
                if (!str.equals("endcard_load")) {
                    b = -1;
                } else {
                    b = Ascii.ESC;
                }
                break;
            case 1713585602:
                if (!str.equals("getNetworkData")) {
                    b = -1;
                } else {
                    b = Ascii.SUB;
                }
                break;
            case 1731806400:
                if (!str.equals("playable_style")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 1979895452:
                if (!str.equals("sendLog")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 2086000188:
                if (!str.equals("skipVideo")) {
                    b = -1;
                } else {
                    b = Ascii.DC4;
                }
                break;
            case 2105008900:
                if (!str.equals("landscape_click")) {
                    b = -1;
                } else {
                    b = Ascii.DLE;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                a(jSONObject2, aVar.e);
                break;
            case 1:
                c(jSONObject2);
                break;
            case 2:
                JSONObject jSONObject3 = aVar.d;
                if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("extJson")) != null && jSONObject.has(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY) && jSONObject.has("tag") && jSONObject.has(Constants.CONVERT_LABEL)) {
                    String string = jSONObject.getString(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY);
                    jSONObject.getString("tag");
                    String string2 = jSONObject.getString(Constants.CONVERT_LABEL);
                    long j = jSONObject3.getLong("value");
                    long j2 = jSONObject3.getLong("extValue");
                    try {
                        jSONObject.putOpt("ua_policy", Integer.valueOf(this.n));
                        break;
                    } catch (Exception unused) {
                    }
                    if (TJAdUnitConstants.String.CLICK.equals(string2)) {
                        jSONObject = q(jSONObject);
                    }
                    com.bytedance.sdk.openadsdk.d.e.a(this.p, string, ag.a(this.l), string2, j, j2, jSONObject);
                }
                break;
            case 3:
                d(jSONObject2);
                break;
            case 4:
                JSONObject jSONObject4 = this.s;
                if (jSONObject4 != null) {
                    jSONObject4.put("setting", r());
                }
                jSONObject2 = this.s;
                break;
            case 5:
                jSONObjectL = this.x;
                if (jSONObjectL != null) {
                    jSONObject2 = jSONObjectL;
                }
                break;
            case 6:
                jSONObject2.put("viewStatus", this.F ? 1 : 0);
                break;
            case 7:
                com.bytedance.sdk.openadsdk.h.a aVar2 = this.u;
                if (aVar2 != null) {
                    int iB = aVar2.b();
                    int iA = this.u.a();
                    jSONObject2.put("width", iB);
                    jSONObject2.put("height", iA);
                }
                break;
            case 8:
                jSONObjectL = l();
                if (jSONObjectL != null) {
                    jSONObject2 = jSONObjectL;
                }
                break;
            case 9:
                AudioManager audioManager = (AudioManager) n.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                if (audioManager != null) {
                    streamVolume = audioManager.getStreamVolume(3);
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", "Music volume >>>> AudioManager-->currentVolume=" + streamVolume);
                }
                jSONObject2.put("endcard_mute", streamVolume <= 0);
                break;
            case 10:
                com.bytedance.sdk.openadsdk.h.d dVar = this.w;
                if (dVar != null) {
                    dVar.a();
                }
                break;
            case 11:
                this.c = true;
                com.bytedance.sdk.openadsdk.h.e eVar = this.v;
                if (eVar != null) {
                    eVar.a();
                }
                break;
            case 12:
                u();
                WeakReference<Context> weakReference2 = this.g;
                if (weakReference2 != null && (context = weakReference2.get()) != null) {
                    this.h.a(context, aVar.d, this.k, this.l, this.o);
                }
                break;
            case 13:
                this.J = true;
                com.bytedance.sdk.openadsdk.core.b.d dVar2 = this.y;
                if (dVar2 != null) {
                    dVar2.a(this.B);
                } else if (this.h != null && (weakReference = this.g) != null && (context2 = weakReference.get()) != null) {
                    this.h.a(context2, aVar.d, this.I);
                }
                break;
            case 14:
                com.bytedance.sdk.openadsdk.f.c cVar = this.h;
                if (cVar != null) {
                    cVar.b(aVar.d);
                }
                break;
            case 15:
                com.bytedance.sdk.openadsdk.f.c cVar2 = this.h;
                if (cVar2 != null) {
                    cVar2.a(aVar.d);
                }
                break;
            case 16:
                WeakReference<Context> weakReference3 = this.g;
                if (weakReference3 != null && (context3 = weakReference3.get()) != null && (context3 instanceof com.bytedance.sdk.openadsdk.core.video.c.b)) {
                    ((com.bytedance.sdk.openadsdk.core.video.c.b) context3).E();
                }
                break;
            case 17:
                j(aVar.d);
                break;
            case 18:
                k(aVar.d);
                break;
            case 19:
                m(aVar.d);
                break;
            case 20:
                p();
                break;
            case 21:
                g(aVar.d);
                break;
            case 22:
                h(aVar.d);
                break;
            case 23:
                i(jSONObject2);
                break;
            case 24:
                n(aVar.d);
                break;
            case 25:
                o(jSONObject2);
                break;
            case 26:
                a(aVar, jSONObject2);
                break;
            case 27:
                f(aVar.d);
                break;
            case 28:
                n();
                break;
            case 29:
                o();
                break;
            case 30:
                e(aVar.d);
                break;
            case 31:
                com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", "openPrivacy");
                q();
                break;
        }
        if (i == 1 && !TextUtils.isEmpty(aVar.b)) {
            b(aVar.b, jSONObject2);
            if (g.b().s()) {
                Log.d("TTAndroidObject", "[JSB-RSP] version:" + i + " data=" + jSONObject2);
            }
        }
        return jSONObject2;
    }

    private void e(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.d.q qVar;
        if (jSONObject == null || (qVar = this.G) == null) {
            return;
        }
        qVar.b(jSONObject);
    }

    private void a(String str, boolean z) {
        if (this.G == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.G.a(str);
        } else {
            this.G.b(str);
        }
    }

    private void n() {
        com.bytedance.sdk.openadsdk.h.h hVar = this.A;
        if (hVar == null) {
            return;
        }
        hVar.a();
    }

    private void o() {
        com.bytedance.sdk.openadsdk.h.h hVar = this.A;
        if (hVar == null) {
            return;
        }
        hVar.b();
    }

    private void f(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.h.b bVar = this.z;
        if (bVar == null || jSONObject == null) {
            return;
        }
        bVar.a(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE, ""));
    }

    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            c(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject, 0);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        a("getTemplateInfo", true);
        try {
            if (this.s != null) {
                this.s.put("setting", r());
            }
            a("getTemplateInfo", false);
            return this.s.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            k(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                g(jSONObject);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.w.2
                    @Override // java.lang.Runnable
                    public void run() {
                        w.this.g(jSONObject);
                    }
                });
            }
        } catch (Exception unused) {
            com.bytedance.sdk.openadsdk.utils.q.e("TTAndroidObject", "");
        }
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            m(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                h(jSONObject);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.w.3
                    @Override // java.lang.Runnable
                    public void run() {
                        w.this.h(jSONObject);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                j(jSONObject);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.w.4
                    @Override // java.lang.Runnable
                    public void run() {
                        w.this.j(jSONObject);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void skipVideo() {
        p();
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        i(jSONObject);
        return jSONObject.toString();
    }

    private void p() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.g gVar = this.r;
        if (gVar != null) {
            gVar.a();
        }
    }

    private void q() {
        WeakReference<Context> weakReference = this.g;
        if (weakReference == null || weakReference.get() == null || TextUtils.isEmpty(n.h().o())) {
            return;
        }
        TTWebsiteActivity.a(this.g.get(), this.p, this.I);
    }

    public void c() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.g gVar = this.r;
        if (gVar != null) {
            gVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(JSONObject jSONObject) {
        if (this.r == null || jSONObject == null) {
            return;
        }
        try {
            this.r.a(jSONObject.optBoolean("mute", false));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(JSONObject jSONObject) {
        if (this.r == null || jSONObject == null) {
            return;
        }
        try {
            this.r.a(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    private boolean i(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.g gVar = this.r;
        if (gVar != null && jSONObject != null) {
            double dC = gVar.c();
            int iD = this.r.d();
            Double.isNaN(dC);
            try {
                jSONObject.put(TJAdUnitConstants.String.VIDEO_CURRENT_TIME, dC / 1000.0d);
                jSONObject.put("state", iD);
                com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", "currentTime,state:" + iD);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private JSONObject r() {
        boolean zB;
        JSONObject jSONObject = new JSONObject();
        if (n.h() != null) {
            try {
                int iD = ag.d(this.k);
                int iC = ag.c(this.k);
                int iG = n.h().g(String.valueOf(iD));
                int iE = n.h().e(iD);
                boolean zC = n.h().c(String.valueOf(iD));
                if (iC == 7 || iC == 8) {
                    zB = n.h().b(iD);
                } else {
                    zB = n.h().a(iD);
                }
                jSONObject.put("voice_control", zB);
                jSONObject.put("rv_skip_time", iG);
                jSONObject.put("fv_skip_show", zC);
                jSONObject.put("iv_skip_time", iE);
                jSONObject.put("show_dislike", this.p != null && this.p.ag());
                jSONObject.put("video_adaptation", this.p != null ? this.p.j() : 0);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(JSONObject jSONObject) {
        double d;
        double d2;
        double d3;
        double dOptDouble;
        double dOptDouble2;
        double dOptDouble3;
        double d4;
        double d5;
        double dOptDouble4;
        int i;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", "TTAndroidObject handleClickEvent");
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
            double d6 = 0.0d;
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble5 = jSONObjectOptJSONObject.optDouble("down_x", 0.0d);
                dOptDouble = jSONObjectOptJSONObject.optDouble("down_y", 0.0d);
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("up_x", 0.0d);
                dOptDouble3 = jSONObjectOptJSONObject.optDouble("up_y", 0.0d);
                double dOptDouble6 = jSONObjectOptJSONObject.optDouble("down_time", 0.0d);
                double dOptDouble7 = jSONObjectOptJSONObject.optDouble("up_time", 0.0d);
                double dOptDouble8 = jSONObjectOptJSONObject.optDouble("button_x", 0.0d);
                double dOptDouble9 = jSONObjectOptJSONObject.optDouble("button_y", 0.0d);
                double dOptDouble10 = jSONObjectOptJSONObject.optDouble("button_width", 0.0d);
                dOptDouble4 = jSONObjectOptJSONObject.optDouble("button_height", 0.0d);
                d3 = dOptDouble6;
                d6 = dOptDouble5;
                d = dOptDouble7;
                d4 = dOptDouble9;
                d5 = dOptDouble10;
                d2 = dOptDouble8;
            } else {
                d = 0.0d;
                d2 = 0.0d;
                d3 = 0.0d;
                dOptDouble = 0.0d;
                dOptDouble2 = 0.0d;
                dOptDouble3 = 0.0d;
                d4 = 0.0d;
                d5 = 0.0d;
                dOptDouble4 = 0.0d;
            }
            com.bytedance.sdk.openadsdk.core.e.g gVarA = new com.bytedance.sdk.openadsdk.core.e.g.a().d((int) d6).c((int) dOptDouble).b((int) dOptDouble2).a((int) dOptDouble3).b((long) d3).a((long) d).e((int) d2).f((int) d4).g((int) d5).h((int) dOptDouble4).a(strOptString2).a();
            if (this.q != null) {
                i = iOptInt;
                this.q.a(i, gVarA);
            } else {
                i = iOptInt;
            }
            a(strOptString, i, gVarA);
        } catch (Exception unused) {
            com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar = this.q;
            if (jVar != null) {
                jVar.a(-1, null);
            }
        }
    }

    private void k(JSONObject jSONObject) {
        int i;
        double dOptDouble;
        w wVar = this;
        if (wVar.q == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.e.k kVar = new com.bytedance.sdk.openadsdk.core.e.k();
        kVar.a(1);
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            double dOptDouble2 = 0.0d;
            if (jSONObjectOptJSONObject != null) {
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("width");
                dOptDouble = jSONObjectOptJSONObject.optDouble("height");
            } else {
                dOptDouble = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TJAdUnitConstants.String.VIDEO_INFO_EVENT);
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("x");
                    double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                    double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                    double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                    if (wVar.l(jSONObjectOptJSONObject2)) {
                        kVar.a((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft"));
                        kVar.b((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight"));
                        kVar.c((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft"));
                        kVar.d((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight"));
                    }
                    kVar.c(dOptDouble3);
                    kVar.d(dOptDouble4);
                    kVar.e(dOptDouble5);
                    kVar.f(dOptDouble6);
                } catch (Exception unused) {
                    i = 101;
                    wVar = this;
                    kVar.b(i);
                    kVar.a(f.a(i));
                    wVar.q.a(kVar);
                }
            } else {
                dOptDouble = dOptDouble;
            }
            try {
                String strOptString = jSONObject.optString(TJAdUnitConstants.String.MESSAGE, f.a(101));
                int iOptInt = jSONObject.optInt("code", 101);
                kVar.a(zOptBoolean);
                kVar.a(dOptDouble2);
                kVar.b(dOptDouble);
                kVar.a(strOptString);
                kVar.b(iOptInt);
                wVar = this;
                wVar.q.a(kVar);
            } catch (Exception unused2) {
                wVar = this;
                i = 101;
                kVar.b(i);
                kVar.a(f.a(i));
                wVar.q.a(kVar);
            }
        } catch (Exception unused3) {
        }
    }

    private boolean l(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    private void m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", "TTAndroidObject handlerDynamicTrack");
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.n.a(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    private void n(JSONObject jSONObject) {
        if (jSONObject == null || this.t == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.t.a(true, jSONArrayOptJSONArray);
            } else {
                this.t.a(false, null);
            }
        } catch (Exception unused) {
            this.t.a(false, null);
        }
    }

    private boolean o(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", a(this.C));
        } catch (Exception unused) {
        }
        return true;
    }

    private void a(final a aVar, final JSONObject jSONObject) {
        if (aVar == null) {
            return;
        }
        try {
            a(aVar.d, new com.bytedance.sdk.openadsdk.h.c() { // from class: com.bytedance.sdk.openadsdk.core.w.5
                @Override // com.bytedance.sdk.openadsdk.h.c
                public void a(boolean z, List<com.bytedance.sdk.openadsdk.core.e.i> list) {
                    if (!z) {
                        w.this.b(aVar.b, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", w.a(list));
                        w.this.b(aVar.b, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public void d() {
        a((JSONObject) null, new com.bytedance.sdk.openadsdk.h.c() { // from class: com.bytedance.sdk.openadsdk.core.w.6
            @Override // com.bytedance.sdk.openadsdk.h.c
            public void a(boolean z, List<com.bytedance.sdk.openadsdk.core.e.i> list) {
                w.this.C = list;
                w.this.s();
                w.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        Context context;
        List<com.bytedance.sdk.openadsdk.core.e.i> list = this.C;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.D = new HashMap<>();
        WeakReference<SSWebView> weakReference = this.d;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        WeakReference<Context> weakReference2 = this.g;
        if (weakReference2 == null || (context = weakReference2.get()) == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.core.e.i iVar : this.C) {
            this.D.put(iVar.P(), new h(context, iVar, sSWebView));
        }
    }

    private boolean a(String str, int i, com.bytedance.sdk.openadsdk.core.e.g gVar) {
        HashMap<String, h> map;
        h hVar;
        if (TextUtils.isEmpty(str) || (map = this.D) == null || (hVar = map.get(str)) == null) {
            return false;
        }
        hVar.a(i, gVar);
        return true;
    }

    public void a(JSONObject jSONObject, final com.bytedance.sdk.openadsdk.h.c cVar) {
        if (cVar == null) {
            return;
        }
        try {
            if (this.p != null && !TextUtils.isEmpty(this.k)) {
                int iC = ag.c(this.k);
                AdSlot adSlotN = this.p.n();
                com.bytedance.sdk.openadsdk.core.e.j jVar = new com.bytedance.sdk.openadsdk.core.e.j();
                if (this.p.z() != null) {
                    jVar.e = 2;
                }
                JSONObject jSONObjectAb = this.p.ab();
                if (jSONObjectAb == null) {
                    jSONObjectAb = new JSONObject();
                }
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectAb.put(next, jSONObject.opt(next));
                    }
                }
                jVar.g = jSONObjectAb;
                n.f().a(adSlotN, jVar, iC, new o.a() { // from class: com.bytedance.sdk.openadsdk.core.w.7
                    @Override // com.bytedance.sdk.openadsdk.core.o.a
                    public void a(int i, String str) {
                        cVar.a(false, null);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.o.a
                    public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                        if (aVar.b() != null && !aVar.b().isEmpty()) {
                            cVar.a(true, aVar.b());
                        } else {
                            cVar.a(false, null);
                        }
                    }
                });
                return;
            }
            cVar.a(false, null);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.utils.q.c("TTAndroidObject", "get ads error", e);
        }
    }

    public void e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("material", a(this.C));
            a("materialMeta", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static JSONArray a(List<com.bytedance.sdk.openadsdk.core.e.i> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i).ai());
        }
        return jSONArray;
    }

    private boolean t() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.p;
        if (iVar == null || iVar.ab() == null || this.p.w() || this.E || this.p.ab().optInt("parent_type") != 2) {
            return false;
        }
        int iC = ag.c(this.k);
        if (iC != 8 && iC != 7) {
            return false;
        }
        this.E = true;
        return true;
    }

    public boolean f() {
        return this.J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            p(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void p(JSONObject jSONObject) {
        WebView webViewK;
        if (jSONObject == null || (webViewK = k()) == null) {
            return;
        }
        String str = "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject.toString() + ")";
        com.bytedance.sdk.openadsdk.utils.p.a(webViewK, str);
        if (com.bytedance.sdk.openadsdk.utils.q.a()) {
            com.bytedance.sdk.openadsdk.utils.q.a("TTAndroidObject", "js_msg " + str);
        }
    }

    private void c(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            p(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void d(String str) {
        try {
            String str2 = new String(Base64.decode(str, 2));
            com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", str2);
            JSONArray jSONArray = new JSONArray(str2);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                a aVar = new a();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        aVar.a = jSONObjectOptJSONObject.optString("__msg_type", null);
                        aVar.b = jSONObjectOptJSONObject.optString("__callback_id", null);
                        aVar.c = jSONObjectOptJSONObject.optString("func");
                        aVar.d = jSONObjectOptJSONObject.optJSONObject("params");
                        aVar.e = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(aVar.a) && !TextUtils.isEmpty(aVar.c)) {
                    Message messageObtainMessage = this.e.obtainMessage(11);
                    messageObtainMessage.obj = aVar;
                    this.e.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (com.bytedance.sdk.openadsdk.utils.q.a()) {
                com.bytedance.sdk.openadsdk.utils.q.d("TTAndroidObject", "failed to parse jsbridge msg queue " + str);
                return;
            }
            com.bytedance.sdk.openadsdk.utils.q.d("TTAndroidObject", "failed to parse jsbridge msg queue");
        }
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (f.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void b(Uri uri) {
        long j;
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if (!"private".equals(host) && !"dispatch_message".equals(host)) {
                    com.bytedance.sdk.openadsdk.utils.q.d("TTAndroidObject", "handlrUir: not match schema host");
                    return;
                }
                g(uri.toString());
                return;
            }
            String queryParameter = uri.getQueryParameter(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY);
            String queryParameter2 = uri.getQueryParameter("tag");
            this.I = queryParameter2;
            String queryParameter3 = uri.getQueryParameter(Constants.CONVERT_LABEL);
            if (e(queryParameter3)) {
                long j2 = 0;
                try {
                    j = Long.parseLong(uri.getQueryParameter("value"));
                } catch (Exception unused) {
                    j = 0;
                }
                try {
                    j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                } catch (Exception unused2) {
                }
                long j3 = j2;
                JSONObject jSONObject = null;
                String queryParameter4 = uri.getQueryParameter("extra");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(queryParameter4);
                        try {
                            jSONObject2.putOpt("ua_policy", Integer.valueOf(this.n));
                        } catch (Exception unused3) {
                        }
                        jSONObject = jSONObject2;
                    } catch (Exception unused4) {
                    }
                }
                com.bytedance.sdk.openadsdk.d.e.a(this.p, queryParameter, f(queryParameter2), queryParameter3, j, j3, TJAdUnitConstants.String.CLICK.equals(queryParameter3) ? q(jSONObject) : jSONObject);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.utils.q.b("TTAndroidObject", "handleUri exception: ", e);
        }
    }

    private boolean e(String str) {
        return TextUtils.isEmpty(str) || !"click_other".equals(str) || g();
    }

    boolean g() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.p;
        return iVar != null && iVar.A() == 1;
    }

    private JSONObject q(JSONObject jSONObject) {
        if (this.a != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.a.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.utils.q.b(e.toString());
            }
        }
        return jSONObject;
    }

    private String f(String str) {
        return this.q == null ? ag.a(this.l) : str;
    }

    private void g(String str) {
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewK = k();
                    if (webViewK != null) {
                        com.bytedance.sdk.openadsdk.utils.p.a(webViewK, "javascript:ToutiaoJSBridge._fetchQueue()");
                    }
                } else if (str.startsWith("bytedance://private/setresult/")) {
                    int iIndexOf = str.indexOf(38, 30);
                    if (iIndexOf <= 0) {
                        return;
                    }
                    String strSubstring = str.substring(30, iIndexOf);
                    String strSubstring2 = str.substring(iIndexOf + 1);
                    if (strSubstring.equals("SCENE_FETCHQUEUE") && strSubstring2.length() > 0) {
                        d(strSubstring2);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public void h() {
        com.bytedance.sdk.openadsdk.f.c cVar = this.h;
        if (cVar != null) {
            cVar.a();
        }
        if (t()) {
            d();
        }
    }

    public void i() {
        com.bytedance.sdk.openadsdk.f.c cVar = this.h;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void j() {
        com.bytedance.sdk.openadsdk.f.c cVar = this.h;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message != null && message.what == 11 && (message.obj instanceof a)) {
            try {
                a((a) message.obj, 1);
            } catch (Exception unused) {
            }
        }
    }

    private void u() {
        if (this.h == null) {
            this.h = com.bytedance.sdk.openadsdk.f.a.a(this, this.p);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.f.b
    public void a(String str, JSONObject jSONObject) {
        c(str, jSONObject);
    }
}
