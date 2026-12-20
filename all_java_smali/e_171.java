package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.d.k;
import com.bytedance.sdk.openadsdk.d.q;
import com.bytedance.sdk.openadsdk.h.h;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.n;
import com.bytedance.sdk.openadsdk.utils.y;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardFullWebViewManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class e {
    w a;
    w b;
    protected String d;
    k e;
    protected q i;
    private Activity l;
    private i m;
    private String n;
    private int o;
    private boolean p;
    private int q;
    private int r;
    private SSWebView s;
    private SSWebView t;
    protected boolean c = true;
    private boolean u = false;
    AtomicBoolean f = new AtomicBoolean(true);
    int g = 0;
    String h = "";
    boolean j = false;
    protected com.bytedance.sdk.openadsdk.h.a k = new com.bytedance.sdk.openadsdk.h.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.e.2
        @Override // com.bytedance.sdk.openadsdk.h.a
        public int a() {
            int measuredHeight = e.this.s != null ? e.this.s.getMeasuredHeight() : -1;
            com.bytedance.sdk.openadsdk.utils.q.c("TTAndroidObject", "mWebView>>>>height=" + measuredHeight);
            return measuredHeight <= 0 ? ah.d(e.this.l) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.h.a
        public int b() {
            int measuredWidth = e.this.s != null ? e.this.s.getMeasuredWidth() : -1;
            com.bytedance.sdk.openadsdk.utils.q.c("TTAndroidObject", "mWebView>>>>width=" + measuredWidth);
            return measuredWidth <= 0 ? ah.c((Context) e.this.l) : measuredWidth;
        }
    };
    private boolean v = false;

    /* JADX INFO: compiled from: RewardFullWebViewManager.java */
    public interface a {
        void a(WebView webView, int i);

        void a(WebView webView, String str);

        void a(WebView webView, String str, Bitmap bitmap);
    }

    public void q() {
    }

    public e(Activity activity) {
        this.l = activity;
    }

    public void a(i iVar, String str, int i, boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        this.m = iVar;
        this.n = str;
        this.o = i;
        this.p = z;
        a();
    }

    void a() {
        Activity activity = this.l;
        this.s = (SSWebView) activity.findViewById(y.e(activity, "tt_reward_browser_webview"));
        Activity activity2 = this.l;
        this.t = (SSWebView) activity2.findViewById(y.e(activity2, "tt_browser_webview_loading"));
        SSWebView sSWebView = this.s;
        if (sSWebView != null) {
            sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.e.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (Build.VERSION.SDK_INT >= 16) {
                        e.this.s.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        e.this.s.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    int measuredWidth = e.this.s.getMeasuredWidth();
                    int measuredHeight = e.this.s.getMeasuredHeight();
                    if (e.this.s.getVisibility() == 0) {
                        e.this.a(measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    public void a(Boolean bool, String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("rit_scene", str);
        }
        this.i = z();
        w wVar = new w(this.l);
        this.a = wVar;
        wVar.b(this.s).a(this.m).a(this.m.P()).b(this.m.S()).b(bool.booleanValue() ? 7 : 5).a(this.k).c(ag.f(this.m)).a(this.s).a(map).a(this.i);
        w wVar2 = new w(this.l);
        this.b = wVar2;
        wVar2.b(this.t).a(this.m).a(this.m.P()).b(this.m.S()).b(bool.booleanValue() ? 7 : 5).a(this.t).c(ag.f(this.m)).a(this.i);
        this.a.a(new h() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.e.3
            @Override // com.bytedance.sdk.openadsdk.h.h
            public void a() {
                SSWebView sSWebView = e.this.s;
                if (sSWebView == null) {
                    com.bytedance.sdk.openadsdk.utils.q.b("RewardFullWebViewManage", "webView has destroy when onPauseWebView");
                } else {
                    sSWebView.onPause();
                    com.bytedance.sdk.openadsdk.utils.q.b("RewardFullWebViewManage", "js make webView onPause OK");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.h.h
            public void b() {
                SSWebView sSWebView = e.this.s;
                if (sSWebView == null) {
                    com.bytedance.sdk.openadsdk.utils.q.b("RewardFullWebViewManage", "webView has destroy when onPauseWebViewTimers");
                } else {
                    sSWebView.pauseTimers();
                    com.bytedance.sdk.openadsdk.utils.q.b("RewardFullWebViewManage", "js make webView pauseTimers OK");
                }
            }
        });
    }

    public void a(int i, int i2) {
        if (this.a == null || this.l.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.a.a("resize", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(boolean z) {
        this.c = z;
    }

    public void b() {
        if (!TextUtils.isEmpty(this.d) && this.d.contains("play.google.com/store")) {
            this.j = true;
            return;
        }
        SSWebView sSWebView = this.s;
        if (sSWebView == null || !this.c) {
            return;
        }
        sSWebView.loadUrl(this.d);
    }

    public void b(int i, int i2) {
        this.q = i;
        this.r = i2;
    }

    public SSWebView c() {
        return this.s;
    }

    public SSWebView d() {
        return this.t;
    }

    public w e() {
        return this.a;
    }

    public w f() {
        return this.b;
    }

    public k g() {
        return this.e;
    }

    public void h() {
        this.d = this.m.B() != null ? this.m.B().i() : null;
        float fAe = this.m.ae();
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        if (this.o == 1) {
            if (this.d.contains("?")) {
                this.d += "&orientation=portrait";
            } else {
                this.d += "?orientation=portrait";
            }
        }
        if (this.d.contains("?")) {
            this.d += "&height=" + this.r + "&width=" + this.q + "&aspect_ratio=" + fAe;
            return;
        }
        this.d += "?height=" + this.r + "&width=" + this.q + "&aspect_ratio=" + fAe;
    }

    public void i() {
        this.s = null;
        q qVar = this.i;
        if (qVar != null) {
            qVar.a(true);
            this.i.m();
        }
        w wVar = this.a;
        if (wVar != null) {
            wVar.j();
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.e();
        }
    }

    public void a(int i) {
        ah.a((View) this.s, i);
    }

    public void a(float f) {
        ah.a(this.s, f);
    }

    public void b(boolean z) {
        if (this.a == null || this.l.isFinishing()) {
            return;
        }
        try {
            this.a.b(z);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(String str, final a aVar) {
        k kVarA = new k(this.l, this.m, this.s).a(true);
        this.e = kVarA;
        kVarA.a(true);
        k kVar = this.e;
        if (y()) {
            str = "landingpage_endcard";
        }
        kVar.a(str);
        this.s.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.l, this.a, this.m.P(), this.e) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.e.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                if (e.this.m.w()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse webResourceResponseA = com.bytedance.sdk.openadsdk.core.video.b.a.a().a(e.this.m.B().j(), e.this.m.B().i(), str2);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (e.this.i != null) {
                        com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a aVarA = com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a(str2);
                        int i = webResourceResponseA != null ? 1 : 2;
                        if (aVarA == com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.HTML) {
                            e.this.i.a(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i);
                        } else if (aVarA == com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.JS) {
                            e.this.i.b(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i);
                        }
                    }
                    return webResourceResponseA;
                }
                return super.shouldInterceptRequest(webView, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.c("RewardFullWebViewManage", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                Log.i("RewardFullWebViewManage", "onReceivedError: description=" + str2 + "  url =" + str3);
                if (e.this.a(str3)) {
                    return;
                }
                e.this.f.set(false);
                e.this.g = i;
                e.this.h = str2;
                if (e.this.i != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i);
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
                        }
                        e.this.i.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    Log.i("RewardFullWebViewManage", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !e.this.a(webResourceRequest.getUrl().toString())) {
                    e.this.f.set(false);
                    if (e.this.i != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                            }
                            e.this.i.a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    e.this.g = webResourceError.getErrorCode();
                    e.this.h = String.valueOf(webResourceError.getDescription());
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    Log.i("RewardFullWebViewManage", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest != null && e.this.d.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    e.this.f.set(false);
                    if (webResourceResponse != null) {
                        e.this.g = webResourceResponse.getStatusCode();
                        e.this.h = "onReceivedHttpError";
                    }
                }
                if (e.this.i != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 21 && webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                        }
                        e.this.i.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                if (e.this.i != null) {
                    e.this.i.f();
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                if (e.this.i != null) {
                    e.this.i.e();
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(webView, str2, bitmap);
                }
            }
        });
        if (this.m.t()) {
            this.s.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.e.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1 || e.this.u) {
                        return false;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("down_x", motionEvent.getX());
                        jSONObject.put("down_y", motionEvent.getY());
                        jSONObject.put("width", view.getWidth());
                        jSONObject.put("height", view.getHeight());
                        jSONObject.put("down_time", System.currentTimeMillis());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("click_area", jSONObject.toString());
                        if (e.this.p) {
                            com.bytedance.sdk.openadsdk.d.e.a(e.this.l, e.this.m, "rewarded_video", TJAdUnitConstants.String.CLICK, jSONObject2);
                        } else {
                            com.bytedance.sdk.openadsdk.d.e.a(e.this.l, e.this.m, "fullscreen_interstitial_ad", TJAdUnitConstants.String.CLICK, jSONObject2);
                        }
                        e.this.u = true;
                        return false;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return false;
                    }
                }
            });
        }
        this.s.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.a, this.e) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.e.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(webView, i);
                }
            }
        });
        a(this.s);
        b();
        if (Build.VERSION.SDK_INT >= 24) {
            this.s.setLayerType(1, null);
        }
        this.s.setBackgroundColor(-1);
        this.s.getSettings().setDisplayZoomControls(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        i iVar = this.m;
        return iVar != null && iVar.t() && str.endsWith(".mp4");
    }

    private boolean y() {
        String str = this.d;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(DownloadListener downloadListener) {
        SSWebView sSWebView = this.s;
        if (sSWebView == null || downloadListener == null) {
            return;
        }
        sSWebView.setDownloadListener(downloadListener);
    }

    public boolean j() {
        return this.f.get();
    }

    public void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.l).a(false).b(false).a(sSWebView);
        sSWebView.getSettings().setUserAgentString(n.a(sSWebView, 3604));
        if (Build.VERSION.SDK_INT >= 21) {
            sSWebView.getSettings().setMixedContentMode(0);
        }
    }

    public void k() {
        q qVar = this.i;
        if (qVar != null) {
            qVar.j();
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.d();
        }
    }

    public void l() {
        SSWebView sSWebView = this.s;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        w wVar = this.a;
        if (wVar != null) {
            wVar.i();
            this.a.b(false);
            c(false);
            a(true, false);
        }
    }

    public void c(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.a.a(Constants.JSMethods.VIEWABLE_CHANGE, jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.a.a("endcard_control_event", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(boolean z) {
        if (this.a == null || this.l.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.a.a("volumeChange", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void m() {
        SSWebView sSWebView = this.s;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        w wVar = this.a;
        if (wVar != null) {
            wVar.h();
            SSWebView sSWebView2 = this.s;
            if (sSWebView2 != null) {
                if (sSWebView2.getVisibility() == 0) {
                    this.a.b(true);
                    c(true);
                    a(false, true);
                } else {
                    this.a.b(false);
                    c(false);
                    a(true, false);
                }
            }
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.c();
        }
    }

    public int n() {
        return this.g;
    }

    public String o() {
        return this.h;
    }

    public String p() {
        return this.d;
    }

    public void r() {
        q qVar = this.i;
        if (qVar != null) {
            qVar.i();
        }
    }

    public void a(boolean z, int i, String str) {
        q qVar = this.i;
        if (qVar == null) {
            return;
        }
        if (z) {
            qVar.b();
        } else {
            qVar.a(i, str);
        }
    }

    public void s() {
        q qVar = this.i;
        if (qVar != null) {
            qVar.h();
        }
    }

    public void t() {
        k kVar = this.e;
        if (kVar != null) {
            kVar.a(System.currentTimeMillis());
        }
    }

    public boolean u() {
        return this.j;
    }

    public void v() {
        q qVar = this.i;
        if (qVar != null) {
            qVar.c();
            this.i.d();
        }
    }

    public void w() {
        q qVar = this.i;
        if (qVar != null) {
            qVar.k();
        }
    }

    private q z() {
        return new q(i.a(this.m) ? 3 : 2, this.p ? "rewarded_video" : "fullscreen_interstitial_ad", this.m);
    }

    public boolean x() {
        w wVar = this.a;
        if (wVar == null) {
            return false;
        }
        return wVar.f();
    }
}
