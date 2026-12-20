package com.bytedance.sdk.openadsdk.d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebviewTimeTrack.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class q {
    private String a;
    private com.bytedance.sdk.openadsdk.core.e.i b;
    private Boolean c;
    private Boolean d;
    private Boolean e;
    private JSONObject f;
    private JSONArray g;
    private JSONArray h;
    private final Object i;

    public q(int i, String str, com.bytedance.sdk.openadsdk.core.e.i iVar) {
        this.a = "embeded_ad";
        this.c = false;
        this.d = false;
        this.e = false;
        this.i = new Object();
        this.a = str;
        this.b = iVar;
        this.f = new JSONObject();
        this.g = new JSONArray();
        this.h = new JSONArray();
        a(this.f, "webview_source", Integer.valueOf(i));
    }

    protected q() {
        this.a = "embeded_ad";
        this.c = false;
        this.d = false;
        this.e = false;
        this.i = new Object();
    }

    public void a() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onRenderStart") { // from class: com.bytedance.sdk.openadsdk.d.q.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "render_start", jSONObject);
                }
            }
        });
    }

    public void b() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onRenderSuc") { // from class: com.bytedance.sdk.openadsdk.d.q.12
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "render_success", jSONObject);
                }
            }
        });
    }

    public void a(final int i) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onRenderError") { // from class: com.bytedance.sdk.openadsdk.d.q.14
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    q.this.a(i, (String) null);
                }
            }
        });
    }

    public void a(final int i, final String str) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onRenderError") { // from class: com.bytedance.sdk.openadsdk.d.q.15
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(jSONObject, "code", Integer.valueOf(i));
                    if (str != null) {
                        q.this.a(jSONObject, NotificationCompat.CATEGORY_MESSAGE, str);
                    }
                    q.this.a(q.this.f, "render_error", jSONObject);
                }
            }
        });
    }

    public void c() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onNativeRenderStart") { // from class: com.bytedance.sdk.openadsdk.d.q.16
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "native_render_start", jSONObject);
                }
            }
        });
    }

    public void d() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onNativeRenderEnd") { // from class: com.bytedance.sdk.openadsdk.d.q.17
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "native_render_end", jSONObject);
                }
            }
        });
    }

    public void e() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onWebviewLoadStart") { // from class: com.bytedance.sdk.openadsdk.d.q.18
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "webview_load_start", (Object) jSONObject, false);
                }
            }
        });
    }

    public void f() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onWebviewLoadSuc") { // from class: com.bytedance.sdk.openadsdk.d.q.19
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "webview_load_success", jSONObject);
                }
            }
        });
    }

    public void g() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onWebviewLoadError") { // from class: com.bytedance.sdk.openadsdk.d.q.20
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    q.this.a((JSONObject) null);
                }
            }
        });
    }

    public void a(final JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onWebviewLoadError") { // from class: com.bytedance.sdk.openadsdk.d.q.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    q.this.a(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                    q.this.a(q.this.f, "webview_load_error", jSONObject2);
                }
            }
        });
    }

    public void h() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onNativeEndCardShow") { // from class: com.bytedance.sdk.openadsdk.d.q.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "native_endcard_show", jSONObject);
                }
            }
        });
    }

    public void i() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onNativeEndCardClose") { // from class: com.bytedance.sdk.openadsdk.d.q.4
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(q.this.f, "native_endcard_close", jSONObject);
                }
            }
        });
    }

    public void j() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onNativeEnterBackground") { // from class: com.bytedance.sdk.openadsdk.d.q.5
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(jSONObject, "type", "native_enterBackground");
                    q.this.a(q.this.g, jSONObject);
                }
            }
        });
    }

    public void k() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onNativeEnterForeground") { // from class: com.bytedance.sdk.openadsdk.d.q.6
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(jSONObject, "type", "native_enterForeground");
                    q.this.a(q.this.g, jSONObject);
                }
            }
        });
    }

    public void a(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onInterceptHtml") { // from class: com.bytedance.sdk.openadsdk.d.q.7
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    if (!TextUtils.isEmpty(str) && j2 >= j) {
                        JSONObject jSONObject = new JSONObject();
                        q.this.a(jSONObject, "start_ts", Long.valueOf(j));
                        q.this.a(jSONObject, "end_ts", Long.valueOf(j2));
                        q.this.a(jSONObject, "intercept_type", Integer.valueOf(i));
                        q.this.a(jSONObject, "type", "intercept_html");
                        q.this.a(jSONObject, "url", str);
                        q.this.a(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2 - j));
                        q.this.a(q.this.h, jSONObject);
                    }
                }
            }
        });
    }

    public void b(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onInterceptJs") { // from class: com.bytedance.sdk.openadsdk.d.q.8
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    if (!TextUtils.isEmpty(str) && j2 >= j) {
                        JSONObject jSONObject = new JSONObject();
                        q.this.a(jSONObject, "start_ts", Long.valueOf(j));
                        q.this.a(jSONObject, "end_ts", Long.valueOf(j2));
                        q.this.a(jSONObject, "intercept_type", Integer.valueOf(i));
                        q.this.a(jSONObject, "type", "intercept_js");
                        q.this.a(jSONObject, "url", str);
                        q.this.a(jSONObject, IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2 - j));
                        q.this.a(q.this.h, jSONObject);
                    }
                }
            }
        });
    }

    public void a(final String str) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onWebviewJsbStart") { // from class: com.bytedance.sdk.openadsdk.d.q.9
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(jSONObject, "jsb", str);
                    q.this.a(q.this.f, "webview_jsb_start", jSONObject);
                }
            }
        });
    }

    public void b(final String str) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_onWebviewJsbEnd") { // from class: com.bytedance.sdk.openadsdk.d.q.10
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    q.this.a(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    q.this.a(jSONObject, "jsb", str);
                    q.this.a(q.this.f, "webview_jsb_end", jSONObject);
                }
            }
        });
    }

    public void b(final JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_addExtraH5JsonObject") { // from class: com.bytedance.sdk.openadsdk.d.q.11
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    if (q.this.f != null && jSONObject != null) {
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            q.this.a(q.this.f, next, jSONObject.opt(next));
                        }
                        q.this.d = true;
                        q.this.m();
                    }
                }
            }
        });
    }

    public void l() {
        this.c = true;
    }

    public void a(boolean z) {
        this.e = Boolean.valueOf(z);
    }

    public void m() {
        com.bytedance.sdk.openadsdk.l.e.a().execute(new com.bytedance.sdk.openadsdk.l.g("_trySendTrackInfo") { // from class: com.bytedance.sdk.openadsdk.d.q.13
            @Override // java.lang.Runnable
            public void run() {
                synchronized (q.this.i) {
                    if (q.this.n()) {
                        if (q.this.g != null && q.this.g.length() != 0) {
                            try {
                                q.this.f.put("native_switchBackgroundAndForeground", q.this.g);
                            } catch (Exception unused) {
                            }
                        }
                        if (q.this.h != null && q.this.h.length() != 0) {
                            try {
                                q.this.f.put("intercept_source", q.this.h);
                            } catch (Exception unused2) {
                            }
                        }
                        HashMap map = new HashMap();
                        map.put("webview_time_track", q.this.f);
                        if (com.bytedance.sdk.openadsdk.core.g.b().s() && q.this.f != null) {
                            com.bytedance.sdk.openadsdk.utils.q.b("WebviewTimeTrack", q.this.f.toString());
                        }
                        e.e(com.bytedance.sdk.openadsdk.core.n.a(), q.this.b, q.this.a, "webview_time_track", map);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return this.e.booleanValue() || (this.d.booleanValue() && this.c.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str, Object obj) {
        a(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }
}
