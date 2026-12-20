package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d extends i {
    private static WebView c;
    private final com.applovin.impl.sdk.r a;
    private final com.applovin.impl.sdk.k b;
    private com.applovin.impl.sdk.d.d d;
    private com.applovin.impl.sdk.a.g e;
    private boolean f;
    private boolean g;

    d(e eVar, com.applovin.impl.sdk.k kVar, Context context) {
        this(eVar, kVar, context, false);
    }

    d(e eVar, com.applovin.impl.sdk.k kVar, Context context, boolean z) {
        super(context);
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.b = kVar;
        this.a = kVar.z();
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setWebViewClient(eVar);
        setWebChromeClient(new c(kVar));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (com.applovin.impl.sdk.utils.f.h() && ((Boolean) kVar.a(com.applovin.impl.sdk.c.b.eJ)).booleanValue()) {
            setWebViewRenderProcessClient(new f(kVar).a());
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.adview.d.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.applovin.impl.adview.d.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                d.this.a.b("AdWebView", "Received a LongClick event.");
                return true;
            }
        });
    }

    private String a(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return Utils.replaceCommonMacros(this.g, str).replace("{SOURCE}", str2);
        }
        return null;
    }

    public static void a(final com.applovin.impl.sdk.network.h hVar, final com.applovin.impl.sdk.k kVar, final AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.d.3
            @Override // java.lang.Runnable
            public void run() {
                String strA = hVar.a();
                d.c();
                if (d.c == null) {
                    appLovinPostbackListener.onPostbackFailure(strA, -1);
                    return;
                }
                if (hVar.c() != null) {
                    strA = StringUtils.appendQueryParameters(strA, hVar.c(), ((Boolean) kVar.a(com.applovin.impl.sdk.c.b.dh)).booleanValue());
                }
                String str = "al_firePostback('" + strA + "');";
                if (com.applovin.impl.sdk.utils.f.c()) {
                    d.c.evaluateJavascript(str, null);
                } else {
                    d.c.loadUrl("javascript:" + str);
                }
                appLovinPostbackListener.onPostbackSuccess(strA);
            }
        });
    }

    private void a(String str, String str2, String str3, com.applovin.impl.sdk.k kVar) {
        String strA = a(str3, str);
        if (StringUtils.isValidString(strA)) {
            this.a.b("AdWebView", "Rendering webview for VAST ad with resourceContents : " + strA);
            loadDataWithBaseURL(str2, strA, "text/html", null, "");
            return;
        }
        String strA2 = a((String) kVar.a(com.applovin.impl.sdk.c.b.ec), str);
        if (StringUtils.isValidString(strA2)) {
            this.a.b("AdWebView", "Rendering webview for VAST ad with resourceContents : " + strA2);
            loadDataWithBaseURL(str2, strA2, "text/html", null, "");
            return;
        }
        this.a.b("AdWebView", "Rendering webview for VAST ad with resourceURL : " + str);
        loadUrl(str);
    }

    private void b(com.applovin.impl.sdk.a.g gVar) {
        Boolean boolN;
        Integer numA;
        loadUrl("about:blank");
        int iAz = this.e.az();
        if (iAz >= 0) {
            setLayerType(iAz, null);
        }
        if (com.applovin.impl.sdk.utils.f.b()) {
            getSettings().setMediaPlaybackRequiresUserGesture(gVar.av());
        }
        if (com.applovin.impl.sdk.utils.f.c() && gVar.ax()) {
            setWebContentsDebuggingEnabled(true);
        }
        x xVarAy = gVar.ay();
        if (xVarAy != null) {
            WebSettings settings = getSettings();
            WebSettings.PluginState pluginStateB = xVarAy.b();
            if (pluginStateB != null) {
                settings.setPluginState(pluginStateB);
            }
            Boolean boolC = xVarAy.c();
            if (boolC != null) {
                settings.setAllowFileAccess(boolC.booleanValue());
            }
            Boolean boolD = xVarAy.d();
            if (boolD != null) {
                settings.setLoadWithOverviewMode(boolD.booleanValue());
            }
            Boolean boolE = xVarAy.e();
            if (boolE != null) {
                settings.setUseWideViewPort(boolE.booleanValue());
            }
            Boolean boolF = xVarAy.f();
            if (boolF != null) {
                settings.setAllowContentAccess(boolF.booleanValue());
            }
            Boolean boolG = xVarAy.g();
            if (boolG != null) {
                settings.setBuiltInZoomControls(boolG.booleanValue());
            }
            Boolean boolH = xVarAy.h();
            if (boolH != null) {
                settings.setDisplayZoomControls(boolH.booleanValue());
            }
            Boolean boolI = xVarAy.i();
            if (boolI != null) {
                settings.setSaveFormData(boolI.booleanValue());
            }
            Boolean boolJ = xVarAy.j();
            if (boolJ != null) {
                settings.setGeolocationEnabled(boolJ.booleanValue());
            }
            Boolean boolK = xVarAy.k();
            if (boolK != null) {
                settings.setNeedInitialFocus(boolK.booleanValue());
            }
            Boolean boolL = xVarAy.l();
            if (boolL != null) {
                settings.setAllowFileAccessFromFileURLs(boolL.booleanValue());
            }
            Boolean boolM = xVarAy.m();
            if (boolM != null) {
                settings.setAllowUniversalAccessFromFileURLs(boolM.booleanValue());
            }
            if (com.applovin.impl.sdk.utils.f.d() && (numA = xVarAy.a()) != null) {
                settings.setMixedContentMode(numA.intValue());
            }
            if (!com.applovin.impl.sdk.utils.f.e() || (boolN = xVarAy.n()) == null) {
                return;
            }
            settings.setOffscreenPreRaster(boolN.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        if (c != null) {
            return;
        }
        try {
            WebView webView = new WebView(com.applovin.impl.sdk.k.K());
            c = webView;
            webView.getSettings().setJavaScriptEnabled(true);
            c.loadData("<html><head>\n<script type=\"text/javascript\">\n    window.al_firePostback = function(postback) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = postback;\n    }, 100);\n};\n</script></head>\n<body></body></html>", "text/html", C.UTF8_NAME);
            c.setWebViewClient(new WebViewClient() { // from class: com.applovin.impl.adview.d.4
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                    if (webView2 != d.c) {
                        return true;
                    }
                    d.c.destroy();
                    WebView unused = d.c = null;
                    AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.d.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            d.c();
                        }
                    });
                    return true;
                }
            });
        } catch (Throwable th) {
            com.applovin.impl.sdk.r.c("AdWebView", "Failed to initialize WebView for postbacks.", th);
        }
    }

    public void a(com.applovin.impl.sdk.a.g gVar) {
        com.applovin.impl.sdk.r rVar;
        String str;
        com.applovin.impl.sdk.r rVar2;
        String str2;
        String str3;
        String strAw;
        String str4;
        String str5;
        String str6;
        String strAw2;
        com.applovin.impl.sdk.k kVar;
        if (this.f) {
            com.applovin.impl.sdk.r.i("AdWebView", "Ad can not be loaded in a destroyed webview");
            return;
        }
        this.e = gVar;
        try {
            b(gVar);
            if (Utils.isBML(gVar.getSize())) {
                setVisibility(0);
            }
            if (gVar instanceof com.applovin.impl.sdk.a.a) {
                loadDataWithBaseURL(gVar.aw(), Utils.replaceCommonMacros(this.g, ((com.applovin.impl.sdk.a.a) gVar).c()), "text/html", null, "");
                rVar = this.a;
                str = "AppLovinAd rendered";
            } else {
                if (!(gVar instanceof com.applovin.impl.a.a)) {
                    return;
                }
                com.applovin.impl.a.a aVar = (com.applovin.impl.a.a) gVar;
                com.applovin.impl.a.b bVarN = aVar.n();
                if (bVarN != null) {
                    com.applovin.impl.a.e eVarB = bVarN.b();
                    Uri uriB = eVarB.b();
                    String string = uriB != null ? uriB.toString() : "";
                    String strC = eVarB.c();
                    String strAO = aVar.aO();
                    if (!StringUtils.isValidString(string) && !StringUtils.isValidString(strC)) {
                        rVar2 = this.a;
                        str2 = "Unable to load companion ad. No resources provided.";
                    } else {
                        if (eVarB.a() == com.applovin.impl.a.e.a.STATIC) {
                            this.a.b("AdWebView", "Rendering WebView for static VAST ad");
                            loadDataWithBaseURL(gVar.aw(), a((String) this.b.a(com.applovin.impl.sdk.c.b.eb), string), "text/html", null, "");
                            return;
                        }
                        if (eVarB.a() == com.applovin.impl.a.e.a.HTML) {
                            if (!StringUtils.isValidString(strC)) {
                                if (StringUtils.isValidString(string)) {
                                    this.a.b("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                                    strAw2 = gVar.aw();
                                    kVar = this.b;
                                    a(string, strAw2, strAO, kVar);
                                    return;
                                }
                                return;
                            }
                            String strA = a(strAO, strC);
                            str3 = StringUtils.isValidString(strA) ? strA : strC;
                            this.a.b("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + str3);
                            strAw = gVar.aw();
                            str4 = "text/html";
                            str5 = null;
                            str6 = "";
                            loadDataWithBaseURL(strAw, str3, str4, str5, str6);
                            return;
                        }
                        if (eVarB.a() == com.applovin.impl.a.e.a.IFRAME) {
                            if (StringUtils.isValidString(string)) {
                                this.a.b("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                                strAw2 = gVar.aw();
                                kVar = this.b;
                                a(string, strAw2, strAO, kVar);
                                return;
                            }
                            if (StringUtils.isValidString(strC)) {
                                String strA2 = a(strAO, strC);
                                str3 = StringUtils.isValidString(strA2) ? strA2 : strC;
                                this.a.b("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + str3);
                                strAw = gVar.aw();
                                str4 = "text/html";
                                str5 = null;
                                str6 = "";
                                loadDataWithBaseURL(strAw, str3, str4, str5, str6);
                                return;
                            }
                            return;
                        }
                        rVar2 = this.a;
                        str2 = "Failed to render VAST companion ad of invalid type";
                    }
                    rVar2.e("AdWebView", str2);
                    return;
                }
                rVar = this.a;
                str = "No companion ad provided.";
            }
            rVar.b("AdWebView", str);
        } catch (Throwable th) {
            throw new RuntimeException("Unable to render AppLovin ad (" + (gVar != null ? String.valueOf(gVar.getAdIdNumber()) : "null") + ") - " + th);
        }
    }

    public void a(String str) {
        a(str, (Runnable) null);
    }

    public void a(String str, Runnable runnable) {
        try {
            this.a.b("AdWebView", "Forwarding \"" + str + "\" to ad template");
            loadUrl(str);
        } catch (Throwable th) {
            this.a.b("AdWebView", "Unable to forward to template", th);
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f = true;
        super.destroy();
    }

    com.applovin.impl.sdk.a.g getCurrentAd() {
        return this.e;
    }

    public com.applovin.impl.sdk.d.d getStatsManagerHelper() {
        return this.d;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
    }

    public void setIsShownOutOfContext(boolean z) {
        this.g = z;
    }

    public void setStatsManagerHelper(com.applovin.impl.sdk.d.d dVar) {
        this.d = dVar;
    }
}
