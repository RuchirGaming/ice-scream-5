package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Events;
import com.tapjoy.TapjoyConstants;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class e extends WebViewClient {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.r b;
    private final b c;

    public e(b bVar, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.z();
        this.c = bVar;
    }

    private void a() {
        this.c.l();
    }

    private void a(PointF pointF) {
        this.c.a(pointF);
    }

    private void a(Uri uri, d dVar) {
        com.applovin.impl.sdk.r rVar;
        String str;
        final String queryParameter = uri.getQueryParameter(Events.ORIGIN_NATIVE);
        if (StringUtils.isValidString(queryParameter)) {
            String queryParameter2 = uri.getQueryParameter("load_type");
            if ("external".equalsIgnoreCase(queryParameter2)) {
                this.b.b("AdWebView", "Loading new page externally: " + queryParameter);
                Utils.openUri(dVar.getContext(), Uri.parse(queryParameter), this.a);
                com.applovin.impl.sdk.utils.i.c(this.c.g(), this.c.p(), this.c.r());
                return;
            }
            if (TapjoyConstants.LOG_LEVEL_INTERNAL.equalsIgnoreCase(queryParameter2)) {
                this.b.b("AdWebView", "Loading new page in WebView: " + queryParameter);
                dVar.loadUrl(queryParameter);
                String queryParameter3 = uri.getQueryParameter("bg_color");
                if (StringUtils.isValidString(queryParameter3)) {
                    dVar.setBackgroundColor(Color.parseColor(queryParameter3));
                    return;
                }
                return;
            }
            if ("in_app".equalsIgnoreCase(queryParameter2)) {
                this.b.b("AdWebView", "Loading new page in slide-up webview: " + queryParameter);
                this.a.ad().a(new com.applovin.impl.sdk.utils.a() { // from class: com.applovin.impl.adview.e.1
                    @Override // com.applovin.impl.sdk.utils.a, android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                        if (activity instanceof AppLovinWebViewActivity) {
                            ((AppLovinWebViewActivity) activity).loadUrl(queryParameter, null);
                            com.applovin.impl.sdk.utils.i.a(e.this.c.g(), e.this.c.p(), e.this.c.r());
                        }
                    }

                    @Override // com.applovin.impl.sdk.utils.a, android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                        if (activity instanceof AppLovinWebViewActivity) {
                            com.applovin.impl.sdk.utils.i.b(e.this.c.g(), e.this.c.p(), e.this.c.r());
                            e.this.a.ad().b(this);
                        }
                    }
                });
                Intent intent = new Intent(this.a.J(), (Class<?>) AppLovinWebViewActivity.class);
                intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.x());
                intent.setFlags(268435456);
                this.a.J().startActivity(intent);
                return;
            }
            rVar = this.b;
            str = "Could not find load type in original uri";
        } else {
            rVar = this.b;
            str = "Could not find url to load from query in original uri";
        }
        rVar.e("AdWebView", str);
    }

    private void a(com.applovin.impl.a.a aVar, d dVar) {
        com.applovin.impl.a.b bVarN = aVar.n();
        if (bVarN != null) {
            com.applovin.impl.a.i.a(bVarN.c(), this.c.q());
            a(dVar, bVarN.a());
        }
    }

    private void a(d dVar, Uri uri) {
        com.applovin.impl.sdk.a.g currentAd = dVar.getCurrentAd();
        AppLovinAdView appLovinAdViewR = this.c.r();
        if (appLovinAdViewR != null && currentAd != null) {
            com.applovin.impl.sdk.d.d statsManagerHelper = dVar.getStatsManagerHelper();
            if (statsManagerHelper != null) {
                statsManagerHelper.b();
            }
            this.c.a(currentAd, appLovinAdViewR, uri, dVar.getAndClearLastClickLocation());
            return;
        }
        this.b.e("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
    }

    private boolean a(WebView webView, String str, boolean z) {
        com.applovin.impl.a.a aVar;
        this.b.c("AdWebView", "Processing click on ad URL \"" + str + "\"");
        if (str != null && (webView instanceof d)) {
            Uri uri = Uri.parse(str);
            d dVar = (d) webView;
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            com.applovin.impl.sdk.a.g gVarP = this.c.p();
            if (gVarP == null) {
                this.b.e("AdWebView", "Unable to process click, ad not found!");
                return true;
            }
            if ("applovin".equals(scheme) && AppLovinMediationAdapter.APPLOVIN_SDK_ERROR_DOMAIN.equals(host)) {
                if ("/adservice/close_ad".equals(path)) {
                    a();
                } else if ("/adservice/expand_ad".equals(path)) {
                    a(dVar.getAndClearLastClickLocation());
                } else if ("/adservice/contract_ad".equals(path)) {
                    b();
                } else {
                    if ("/adservice/no_op".equals(path)) {
                        return true;
                    }
                    if ("/adservice/load_url".equals(path)) {
                        a(uri, dVar);
                    } else if ("/adservice/track_click_now".equals(path)) {
                        if (gVarP instanceof com.applovin.impl.a.a) {
                            aVar = (com.applovin.impl.a.a) gVarP;
                            a(aVar, dVar);
                        } else {
                            a(dVar, Uri.parse("/adservice/track_click_now"));
                        }
                    } else if (this.c.h() == null) {
                        this.b.d("AdWebView", "Unknown URL: " + str);
                        this.b.d("AdWebView", "Path: " + path);
                    } else if ("/video_began".equals(path)) {
                        this.c.h().a(Utils.tryParseDouble(uri.getQueryParameter(IronSourceConstants.EVENTS_DURATION), 0.0d));
                    } else if ("/video_completed".equals(path)) {
                        this.c.h().a_();
                    } else if ("/video_progress".equals(path)) {
                        this.c.h().b(Utils.tryParseDouble(uri.getQueryParameter("percent_viewed"), 0.0d));
                    } else if ("/video_waiting".equals(path)) {
                        this.c.h().b_();
                    } else if ("/video_resumed".equals(path)) {
                        this.c.h().c();
                    }
                }
            } else {
                if (!z) {
                    return false;
                }
                List<String> listAA = gVarP.aA();
                List<String> listAB = gVarP.aB();
                if ((listAA.isEmpty() || listAA.contains(scheme)) && (listAB.isEmpty() || listAB.contains(host))) {
                    if (gVarP instanceof com.applovin.impl.a.a) {
                        aVar = (com.applovin.impl.a.a) gVarP;
                        if (aVar.o()) {
                            a(aVar, dVar);
                        }
                    }
                    a(dVar, uri);
                } else {
                    this.b.e("AdWebView", "URL is not whitelisted - bypassing click");
                }
            }
        }
        return true;
    }

    private void b() {
        this.c.k();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        this.b.c("AdWebView", "Loaded resource: " + str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.c.a(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        com.applovin.impl.sdk.a.g gVarP = this.c.p();
        String str3 = "Received error with error code: " + i + " with description \\'" + str + "\\' for URL: " + str2;
        if (gVarP != null) {
            this.a.aa().a(gVarP).a(com.applovin.impl.sdk.d.b.z, str3).a();
        }
        this.b.e("AdWebView", str3 + " for ad: " + gVarP);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        com.applovin.impl.sdk.a.g gVarP = this.c.p();
        this.a.aa().a(gVarP).a(com.applovin.impl.sdk.d.b.A).a();
        this.b.e("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + gVarP);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        com.applovin.impl.sdk.a.g gVarP = this.c.p();
        String str = "Received SSL error: " + sslError;
        this.a.aa().a(gVarP).a(com.applovin.impl.sdk.d.b.C, str).a();
        this.b.e("AdWebView", str + " for ad: " + gVarP);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.applovin.impl.sdk.r.i("AdWebView", "Render process gone for ad: " + this.c.p() + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        com.applovin.impl.sdk.a.g gVarP = this.c.p();
        if (gVarP != null) {
            this.a.aa().a(gVarP).a(com.applovin.impl.sdk.d.b.B).a();
        }
        if (!((Boolean) this.a.a(com.applovin.impl.sdk.c.b.eD)).booleanValue()) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        if (renderProcessGoneDetail.didCrash() && ((Boolean) this.a.a(com.applovin.impl.sdk.c.b.eG)).booleanValue()) {
            throw new RuntimeException("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: " + (gVarP != null ? String.valueOf(gVarP.getAdIdNumber()) : "null"));
        }
        if (webView == null || !webView.equals(this.c.s())) {
            return true;
        }
        this.c.f();
        AppLovinAdSize appLovinAdSizeB = this.c.b();
        if (!Utils.isBML(appLovinAdSizeB)) {
            return true;
        }
        this.c.a(appLovinAdSizeB);
        this.c.e();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean zHasGesture = ((Boolean) this.a.a(com.applovin.impl.sdk.c.b.by)).booleanValue() ? webResourceRequest.hasGesture() : true;
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return a(webView, url.toString(), zHasGesture);
        }
        this.b.e("AdWebView", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str, true);
    }
}
