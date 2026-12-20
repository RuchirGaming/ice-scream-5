package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.exoplayer2.C;
import com.iab.omid.library.adcolony.ScriptInjector;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class u0 extends WebView implements f0 {
    static boolean O = false;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private JSONArray H;
    private JSONObject I;
    private JSONObject J;
    private com.adcolony.sdk.c K;
    private c0 L;
    private ImageView M;
    private final Object N;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private boolean y;
    private boolean z;

    class a extends k {
        a() {
            super(u0.this, null);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            u0.this.a(webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest.getUrl().toString().endsWith("mraid.js")) {
                try {
                    return new WebResourceResponse("text/javascript", C.UTF8_NAME, new ByteArrayInputStream(u0.this.f.getBytes(C.UTF8_NAME)));
                } catch (UnsupportedEncodingException unused) {
                    new z.a().a("UTF-8 not supported.").a(z.j);
                }
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (!u0.this.B || !webResourceRequest.isForMainFrame()) {
                return false;
            }
            String strK = u0.this.k();
            Uri url = strK == null ? webResourceRequest.getUrl() : Uri.parse(strK);
            s0.a(new Intent("android.intent.action.VIEW", url));
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "url", url.toString());
            x.a(jSONObjectB, "ad_session_id", u0.this.e);
            new c0("WebView.redirect_detected", u0.this.K.k(), jSONObjectB).d();
            q0 q0VarZ = com.adcolony.sdk.a.c().z();
            q0VarZ.a(u0.this.e);
            q0VarZ.c(u0.this.e);
            return true;
        }
    }

    class b extends k {
        b() {
            super(u0.this, null);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest.getUrl().toString().endsWith("mraid.js")) {
                try {
                    return new WebResourceResponse("text/javascript", C.UTF8_NAME, new ByteArrayInputStream(u0.this.f.getBytes(C.UTF8_NAME)));
                } catch (UnsupportedEncodingException unused) {
                    new z.a().a("UTF-8 not supported.").a(z.j);
                }
            }
            return null;
        }
    }

    class c implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u0.this.b(this.a);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (u0.this.c(c0Var)) {
                s0.a(new a(c0Var));
            }
        }
    }

    class d implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u0.this.a(this.a);
            }
        }

        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (u0.this.c(c0Var)) {
                s0.a(new a(c0Var));
            }
        }
    }

    class e implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u0.this.b(x.i(this.a.b(), "custom_js"));
            }
        }

        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (u0.this.c(c0Var)) {
                s0.a(new a(c0Var));
            }
        }
    }

    class f implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u0.this.b(x.c(this.a.b(), "transparent"));
            }
        }

        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (u0.this.c(c0Var)) {
                s0.a(new a(c0Var));
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0.a(new Intent("android.intent.action.VIEW", Uri.parse(u0.this.i)));
            com.adcolony.sdk.a.c().z().c(u0.this.e);
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            synchronized (u0.this.N) {
                string = "";
                if (u0.this.H.length() > 0) {
                    string = u0.this.y ? u0.this.H.toString() : "";
                    u0.this.H = x.a();
                }
            }
            if (u0.this.y) {
                u0.this.b("NativeLayer.dispatch_messages(ADC3_update(" + string + "), '" + u0.this.k + "');");
            }
        }
    }

    private class i {
        private i() {
        }

        @JavascriptInterface
        public void dispatch_messages(String str, String str2) {
            if (str2.equals(u0.this.k)) {
                u0.this.a(str);
            }
        }

        @JavascriptInterface
        public void enable_reverse_messaging(String str) {
            if (str.equals(u0.this.k)) {
                u0.this.D = true;
            }
        }

        @JavascriptInterface
        public String pull_messages(String str) {
            if (!str.equals(u0.this.k)) {
                return "[]";
            }
            String string = "[]";
            synchronized (u0.this.N) {
                if (u0.this.H.length() > 0) {
                    string = u0.this.y ? u0.this.H.toString() : "[]";
                    u0.this.H = x.a();
                }
            }
            return string;
        }

        @JavascriptInterface
        public void push_messages(String str, String str2) {
            if (str2.equals(u0.this.k)) {
                u0.this.a(str);
            }
        }

        /* synthetic */ i(u0 u0Var, a aVar) {
            this();
        }
    }

    private class j extends WebChromeClient {
        private j() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
            com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
            String strMessage = consoleMessage.message();
            boolean z = strMessage.contains("Viewport target-densitydpi is not supported.") || strMessage.contains("Viewport argument key \"shrink-to-fit\" not recognized and ignored");
            boolean z2 = messageLevel == ConsoleMessage.MessageLevel.ERROR;
            boolean z3 = messageLevel == ConsoleMessage.MessageLevel.WARNING;
            if (strMessage.contains("ADC3_update is not defined") || strMessage.contains("NativeLayer.dispatch_messages is not a function")) {
                u0 u0Var = u0.this;
                u0Var.a(u0Var.L.b(), "Unable to communicate with AdColony. Please ensure that you have added an exception for our Javascript interface in your ProGuard configuration and that you do not have a faulty proxy enabled on your device.");
            }
            if (!z && (z3 || z2)) {
                AdColonyInterstitial adColonyInterstitial = u0.this.e == null ? null : dVarB.a().get(u0.this.e);
                String strA = adColonyInterstitial == null ? "unknown" : adColonyInterstitial.a();
                new z.a().a("onConsoleMessage: " + strMessage + " with ad id: " + strA).a(z2 ? z.j : z.h);
            }
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        /* synthetic */ j(u0 u0Var, a aVar) {
            this();
        }
    }

    private class k extends WebViewClient {
        private k() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, "id", u0.this.l);
            x.a(jSONObjectB, "url", str);
            if (u0.this.K == null) {
                new c0("WebView.on_load", u0.this.u, jSONObjectB).d();
            } else {
                x.a(jSONObjectB, "ad_session_id", u0.this.e);
                x.b(jSONObjectB, "container_id", u0.this.K.c());
                new c0("WebView.on_load", u0.this.K.k(), jSONObjectB).d();
            }
            if ((u0.this.y || u0.this.z) && !u0.this.B) {
                int i = u0.this.v > 0 ? u0.this.v : u0.this.u;
                if (u0.this.v > 0) {
                    float fN = com.adcolony.sdk.a.c().j().n();
                    x.b(u0.this.I, "app_orientation", s0.d(s0.e()));
                    x.b(u0.this.I, "x", s0.a(u0.this));
                    x.b(u0.this.I, "y", s0.b(u0.this));
                    x.b(u0.this.I, "width", (int) (u0.this.q / fN));
                    x.b(u0.this.I, "height", (int) (u0.this.s / fN));
                    x.a(u0.this.I, "ad_session_id", u0.this.e);
                }
                u0.this.k = s0.a();
                JSONObject jSONObjectA = x.a(x.b(), u0.this.I);
                x.a(jSONObjectA, "message_key", u0.this.k);
                u0.this.b("ADC3_init(" + i + "," + jSONObjectA.toString() + ");");
                u0.this.B = true;
            }
            if (u0.this.z) {
                if (u0.this.u != 1 || u0.this.v > 0) {
                    JSONObject jSONObjectB2 = x.b();
                    x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
                    x.b(jSONObjectB2, "id", u0.this.u);
                    u0.this.L.a(jSONObjectB2).d();
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            u0.this.B = false;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            if (Build.VERSION.SDK_INT >= 23) {
                return;
            }
            u0.this.a(i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (!renderProcessGoneDetail.didCrash()) {
                return true;
            }
            u0.this.a(x.b(), "An error occurred while rendering the ad. Ad closing.");
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (Build.VERSION.SDK_INT < 21 && str.endsWith("mraid.js")) {
                try {
                    return new WebResourceResponse("text/javascript", C.UTF8_NAME, new ByteArrayInputStream(u0.this.f.getBytes(C.UTF8_NAME)));
                } catch (UnsupportedEncodingException unused) {
                    new z.a().a("UTF-8 not supported.").a(z.j);
                }
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!u0.this.B) {
                return false;
            }
            String strK = u0.this.k();
            if (strK != null) {
                str = strK;
            }
            s0.a(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            q0 q0VarZ = com.adcolony.sdk.a.c().z();
            q0VarZ.a(u0.this.e);
            q0VarZ.c(u0.this.e);
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "url", str);
            x.a(jSONObjectB, "ad_session_id", u0.this.e);
            new c0("WebView.redirect_detected", u0.this.K.k(), jSONObjectB).d();
            return true;
        }

        /* synthetic */ k(u0 u0Var, a aVar) {
            this();
        }
    }

    private u0(Context context) {
        super(context);
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.H = x.a();
        this.I = x.b();
        this.J = x.b();
        this.N = new Object();
    }

    private boolean A() {
        return t() != null;
    }

    private AdColonyInterstitial t() {
        if (this.e == null) {
            return null;
        }
        return com.adcolony.sdk.a.c().b().a().get(this.e);
    }

    private boolean w() {
        return j() != null;
    }

    void B() {
        String strReplaceFirst;
        if (!this.A) {
            if (!this.a.startsWith("http") && !this.a.startsWith(Constants.ParametersKeys.FILE)) {
                loadDataWithBaseURL(this.d, this.a, "text/html", null, null);
                return;
            }
            if (this.a.contains(".html") || !this.a.startsWith(Constants.ParametersKeys.FILE)) {
                loadUrl(this.a);
                return;
            }
            loadDataWithBaseURL(this.a, "<html><script src=\"" + this.a + "\"></script></html>", "text/html", null, null);
            return;
        }
        try {
            if (this.j.equals("")) {
                FileInputStream fileInputStream = new FileInputStream(this.b);
                StringBuilder sb = new StringBuilder(fileInputStream.available());
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = fileInputStream.read(bArr, 0, 1024);
                    if (i2 < 0) {
                        break;
                    } else {
                        sb.append(new String(bArr, 0, i2));
                    }
                }
                if (this.b.contains(".html")) {
                    strReplaceFirst = sb.toString();
                } else {
                    strReplaceFirst = "<html><script>" + sb.toString() + "</script></html>";
                }
            } else {
                strReplaceFirst = this.j.replaceFirst("script\\s*src\\s*=\\s*\"mraid.js\"", "script src=\"file://" + this.g + "\"");
            }
            String strI = x.i(x.g(this.L.b(), TJAdUnitConstants.String.VIDEO_INFO), "metadata");
            loadDataWithBaseURL(this.a.equals("") ? this.d : this.a, a(strReplaceFirst, x.i(x.b(strI), "iab_filepath")).replaceFirst("var\\s*ADC_DEVICE_INFO\\s*=\\s*null\\s*;", Matcher.quoteReplacement("var ADC_DEVICE_INFO = " + strI + ";")), "text/html", null, null);
        } catch (IOException e2) {
            a(e2);
        } catch (IllegalArgumentException e3) {
            a(e3);
        } catch (IndexOutOfBoundsException e4) {
            a(e4);
        }
    }

    void C() {
        if (this.M != null) {
            int iS = com.adcolony.sdk.a.c().j().s();
            int iR = com.adcolony.sdk.a.c().j().r();
            boolean z = this.G;
            if (z) {
                iS = this.m + this.q;
            }
            if (z) {
                iR = this.o + this.s;
            }
            float fN = com.adcolony.sdk.a.c().j().n();
            int i2 = (int) (this.w * fN);
            int i3 = (int) (this.x * fN);
            this.M.setLayoutParams(new AbsoluteLayout.LayoutParams(i2, i3, iS - i2, iR - i3));
        }
    }

    void D() {
        s0.a(new h());
    }

    @Override // com.adcolony.sdk.f0
    public void b() {
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AdColonyAdView adColonyAdViewJ;
        if (motionEvent.getAction() == 1 && (adColonyAdViewJ = j()) != null && !adColonyAdViewJ.getUserInteraction()) {
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "ad_session_id", this.e);
            new c0("WebView.on_first_click", 1, jSONObjectB).d();
            adColonyAdViewJ.setUserInteraction(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    int r() {
        return this.n;
    }

    int s() {
        return this.p;
    }

    void u() {
        a(false, (c0) null);
    }

    void v() {
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.q, this.s);
        layoutParams.setMargins(this.m, this.o, 0, 0);
        layoutParams.gravity = 0;
        this.K.addView(this, layoutParams);
        if (this.h.equals("") || this.i.equals("")) {
            return;
        }
        g();
    }

    boolean x() {
        return this.C;
    }

    boolean y() {
        return this.A;
    }

    boolean z() {
        return this.E;
    }

    private void g() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null || this.K == null || this.F) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        ImageView imageView = new ImageView(contextB);
        this.M = imageView;
        imageView.setImageURI(Uri.fromFile(new File(this.h)));
        this.M.setBackground(gradientDrawable);
        this.M.setOnClickListener(new g());
        C();
        addView(this.M);
    }

    private AdColonyAdView j() {
        if (this.e == null) {
            return null;
        }
        return com.adcolony.sdk.a.c().b().b().get(this.e);
    }

    @Override // com.adcolony.sdk.f0
    public int d() {
        return this.u;
    }

    void e() {
        ImageView imageView = this.M;
        if (imageView != null) {
            this.K.a(imageView, FriendlyObstructionPurpose.OTHER);
        }
    }

    void f() {
        this.K.i().add(com.adcolony.sdk.a.a("WebView.set_visible", (e0) new c(), true));
        this.K.i().add(com.adcolony.sdk.a.a("WebView.set_bounds", (e0) new d(), true));
        this.K.i().add(com.adcolony.sdk.a.a("WebView.execute_js", (e0) new e(), true));
        this.K.i().add(com.adcolony.sdk.a.a("WebView.set_transparent", (e0) new f(), true));
        this.K.j().add("WebView.set_visible");
        this.K.j().add("WebView.set_bounds");
        this.K.j().add("WebView.execute_js");
        this.K.j().add("WebView.set_transparent");
    }

    void h() {
        com.adcolony.sdk.a.c().b().a(this, this.e, this.K);
    }

    k i() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return new a();
        }
        return i2 >= 21 ? new b() : new k(this, null);
    }

    String k() {
        return c((String) null);
    }

    int l() {
        return this.s;
    }

    int m() {
        return this.q;
    }

    int n() {
        return this.m;
    }

    int o() {
        return this.o;
    }

    int p() {
        return this.t;
    }

    int q() {
        return this.r;
    }

    boolean c(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        return x.e(jSONObjectB, "id") == this.l && x.e(jSONObjectB, "container_id") == this.K.c() && x.i(jSONObjectB, "ad_session_id").equals(this.K.a());
    }

    void b(String str) {
        if (this.C) {
            new z.a().a("Ignoring call to execute_js as WebView has been destroyed.").a(z.d);
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                evaluateJavascript(str, null);
                return;
            } catch (IllegalStateException unused) {
                new z.a().a("Device reporting incorrect OS version, evaluateJavascript ").a("is not available. Disabling AdColony.").a(z.i);
                AdColony.disable();
                return;
            }
        }
        loadUrl("javascript:" + str);
    }

    void a(boolean z, c0 c0Var) {
        String str;
        this.z = z;
        c0 c0Var2 = this.L;
        if (c0Var2 != null) {
            c0Var = c0Var2;
        }
        this.L = c0Var;
        JSONObject jSONObjectB = c0Var.b();
        this.A = x.c(jSONObjectB, "is_display_module");
        setFocusable(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            WebView.setWebContentsDebuggingEnabled(false);
        }
        if (z) {
            this.y = true;
            String strI = x.i(jSONObjectB, "filepath");
            this.j = x.i(jSONObjectB, "interstitial_html");
            this.g = x.i(jSONObjectB, "mraid_filepath");
            this.d = x.i(jSONObjectB, "base_url");
            this.J = x.g(jSONObjectB, "iab");
            this.I = x.g(jSONObjectB, TJAdUnitConstants.String.VIDEO_INFO);
            this.e = x.i(jSONObjectB, "ad_session_id");
            this.b = strI;
            if (O && this.u == 1) {
                this.b = "android_asset/ADCController.js";
            }
            if (this.j.equals("")) {
                str = "file:///" + this.b;
            } else {
                str = "";
            }
            this.a = str;
        }
        a aVar = null;
        setWebChromeClient(new j(this, aVar));
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setGeolocationEnabled(true);
        settings.setUseWideViewPort(true);
        if (i2 >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (i2 >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
            settings.setAllowFileAccess(true);
        }
        addJavascriptInterface(new i(this, aVar), "NativeLayer");
        setWebViewClient(i());
        B();
        if (!z) {
            f();
            v();
        }
        if (z || this.y) {
            com.adcolony.sdk.a.c().p().a(this);
        }
        if (this.c.equals("")) {
            return;
        }
        b(this.c);
    }

    @Override // com.adcolony.sdk.f0
    public int c() {
        return this.v;
    }

    String c(String str) {
        String strC = (!A() || t() == null) ? str : t().c();
        return ((strC == null || strC.equals(str)) && w() && j() != null) ? j().getClickOverride() : strC;
    }

    private void b(Exception exc) {
        new z.a().a(exc.getClass().toString()).a(" during metadata injection w/ metadata = ").a(x.i(this.I, "metadata")).a(z.j);
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", this.e);
        new c0("AdSession.on_error", this.K.k(), jSONObjectB).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        setBackgroundColor(z ? 0 : -1);
    }

    void b(c0 c0Var) {
        if (x.c(c0Var.b(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
        if (this.z) {
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
            x.b(jSONObjectB, "id", this.u);
            c0Var.a(jSONObjectB).d();
        }
    }

    u0(Context context, c0 c0Var, int i2, int i3, com.adcolony.sdk.c cVar) {
        super(context);
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.H = x.a();
        this.I = x.b();
        this.J = x.b();
        this.N = new Object();
        this.L = c0Var;
        a(c0Var, i2, i3, cVar);
        u();
    }

    private String a(String str, String str2) {
        com.adcolony.sdk.d dVarB = com.adcolony.sdk.a.c().b();
        AdColonyInterstitial adColonyInterstitialT = t();
        AdColonyAdViewListener adColonyAdViewListener = dVarB.c().get(this.e);
        if (adColonyInterstitialT != null && this.J.length() > 0 && !x.i(this.J, "ad_type").equals("video")) {
            adColonyInterstitialT.a(this.J);
        } else if (adColonyAdViewListener != null && this.J.length() > 0) {
            adColonyAdViewListener.a(new j0(this.J, this.e));
        }
        j0 j0VarF = adColonyInterstitialT == null ? null : adColonyInterstitialT.f();
        if (j0VarF == null && adColonyAdViewListener != null) {
            j0VarF = adColonyAdViewListener.b();
        }
        if (j0VarF != null && j0VarF.d() == 2) {
            this.E = true;
            if (!str2.equals("")) {
                try {
                    return ScriptInjector.injectScriptContentIntoHtml(com.adcolony.sdk.a.c().m().a(str2, false).toString(), str);
                } catch (IOException e2) {
                    a(e2);
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        JSONArray jSONArrayA = x.a(str);
        for (int i2 = 0; i2 < jSONArrayA.length(); i2++) {
            com.adcolony.sdk.a.c().p().a(x.b(jSONArrayA, i2));
        }
    }

    u0(Context context, int i2, boolean z) {
        super(context);
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.H = x.a();
        this.I = x.b();
        this.J = x.b();
        this.N = new Object();
        this.u = i2;
        this.A = z;
    }

    private boolean a(Exception exc) {
        AdColonyInterstitialListener listener;
        new z.a().a(exc.getClass().toString()).a(" during metadata injection w/ metadata = ").a(x.i(this.I, "metadata")).a(z.j);
        AdColonyInterstitial adColonyInterstitialRemove = com.adcolony.sdk.a.c().b().a().remove(x.i(this.I, "ad_session_id"));
        if (adColonyInterstitialRemove == null || (listener = adColonyInterstitialRemove.getListener()) == null) {
            return false;
        }
        listener.onExpiring(adColonyInterstitialRemove);
        adColonyInterstitialRemove.a(true);
        return true;
    }

    void a(c0 c0Var, int i2, com.adcolony.sdk.c cVar) {
        a(c0Var, i2, -1, cVar);
        v();
    }

    void a(c0 c0Var, int i2, int i3, com.adcolony.sdk.c cVar) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, "url");
        this.a = strI;
        if (strI.equals("")) {
            this.a = x.i(jSONObjectB, "data");
        }
        this.d = x.i(jSONObjectB, "base_url");
        this.c = x.i(jSONObjectB, "custom_js");
        this.e = x.i(jSONObjectB, "ad_session_id");
        this.I = x.g(jSONObjectB, TJAdUnitConstants.String.VIDEO_INFO);
        this.g = x.i(jSONObjectB, "mraid_filepath");
        this.v = x.c(jSONObjectB, "use_mraid_module") ? com.adcolony.sdk.a.c().p().d() : this.v;
        this.h = x.i(jSONObjectB, "ad_choices_filepath");
        this.i = x.i(jSONObjectB, "ad_choices_url");
        this.F = x.c(jSONObjectB, "disable_ad_choices");
        this.G = x.c(jSONObjectB, "ad_choices_snap_to_webview");
        this.w = x.e(jSONObjectB, "ad_choices_width");
        this.x = x.e(jSONObjectB, "ad_choices_height");
        if (this.J.length() == 0) {
            this.J = x.g(jSONObjectB, "iab");
        }
        if (!this.A && !this.g.equals("")) {
            if (this.v > 0) {
                this.a = a(this.a.replaceFirst("script\\s*src\\s*=\\s*\"mraid.js\"", "script src=\"file://" + this.g + "\""), x.i(x.g(this.I, "device_info"), "iab_filepath"));
            } else {
                try {
                    this.f = com.adcolony.sdk.a.c().m().a(this.g, false).toString();
                    this.f = this.f.replaceFirst("bridge.os_name\\s*=\\s*\"\"\\s*;", "bridge.os_name = \"\";\nvar ADC_DEVICE_INFO = " + this.I.toString() + ";\n");
                } catch (IOException e2) {
                    b(e2);
                } catch (IllegalArgumentException e3) {
                    b(e3);
                } catch (IndexOutOfBoundsException e4) {
                    b(e4);
                }
            }
        }
        this.l = i2;
        this.K = cVar;
        if (i3 >= 0) {
            this.u = i3;
        } else {
            f();
        }
        this.q = x.e(jSONObjectB, "width");
        this.s = x.e(jSONObjectB, "height");
        this.m = x.e(jSONObjectB, "x");
        int iE = x.e(jSONObjectB, "y");
        this.o = iE;
        this.r = this.q;
        this.t = this.s;
        this.p = iE;
        this.n = this.m;
        this.y = x.c(jSONObjectB, "enable_messages") || this.z;
        h();
    }

    @Override // com.adcolony.sdk.f0
    public void a(JSONObject jSONObject) {
        synchronized (this.N) {
            this.H.put(jSONObject);
        }
    }

    @Override // com.adcolony.sdk.f0
    public void a() {
        if (com.adcolony.sdk.a.d() && this.B && !this.D) {
            D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, String str) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB != null && (contextB instanceof com.adcolony.sdk.b)) {
            com.adcolony.sdk.a.c().b().a(contextB, jSONObject, str);
            return;
        }
        if (this.u == 1) {
            new z.a().a("Unable to communicate with controller, disabling AdColony.").a(z.i);
            AdColony.disable();
        } else if (this.v > 0) {
            this.y = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, String str2) {
        if (this.K != null) {
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, "id", this.l);
            x.a(jSONObjectB, "ad_session_id", this.e);
            x.b(jSONObjectB, "container_id", this.K.c());
            x.b(jSONObjectB, "code", i2);
            x.a(jSONObjectB, "error", str);
            x.a(jSONObjectB, "url", str2);
            new c0("WebView.on_error", this.K.k(), jSONObjectB).d();
        }
        new z.a().a("onReceivedError: ").a(str).a(z.j);
    }

    void a(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        this.m = x.e(jSONObjectB, "x");
        this.o = x.e(jSONObjectB, "y");
        this.q = x.e(jSONObjectB, "width");
        this.s = x.e(jSONObjectB, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.m, this.o, 0, 0);
        layoutParams.width = this.q;
        layoutParams.height = this.s;
        setLayoutParams(layoutParams);
        if (this.z) {
            JSONObject jSONObjectB2 = x.b();
            x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
            x.b(jSONObjectB2, "id", this.u);
            c0Var.a(jSONObjectB2).d();
        }
        C();
    }

    void a(boolean z) {
        this.C = z;
    }
}
