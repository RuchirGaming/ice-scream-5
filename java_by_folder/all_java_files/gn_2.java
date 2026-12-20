package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.google.android.exoplayer2.C;
import com.ironsource.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class gn extends af implements aax.a, am.b, gi {
    private static boolean a = false;
    private final aax b;
    protected gj e;
    private final afy f;
    private final am g;
    private final kj h;
    private boolean i;
    private boolean j;

    protected abstract void a();

    public gn(Context context) {
        super(context.getApplicationContext());
        this.b = new aax();
        this.f = new afy();
        this.h = new kj();
        this.g = am.a();
        a_(context);
        if (a) {
            return;
        }
        Context context2 = getContext();
        if (Build.VERSION.SDK_INT == 19) {
            WebView webView = new WebView(context2.getApplicationContext());
            webView.setBackgroundColor(0);
            webView.loadDataWithBaseURL(null, "", "text/html", C.UTF8_NAME, null);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = 1;
            layoutParams.height = 1;
            layoutParams.type = IronSourceConstants.IS_INSTANCE_OPENED;
            layoutParams.flags = 16777240;
            layoutParams.format = -2;
            layoutParams.gravity = 8388659;
            try {
                ((WindowManager) context2.getSystemService("window")).addView(webView, layoutParams);
            } catch (Exception unused) {
            }
        }
        a = true;
    }

    @Override // com.yandex.mobile.ads.impl.af
    protected void a_(Context context) {
        super.a_(context);
        setBackgroundColor(0);
        setVisibility(4);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setScrollBarStyle(0);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setMinimumFontSize(1);
        settings.setMinimumLogicalFontSize(1);
        if (kk.a(21)) {
            settings.setMixedContentMode(0);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        WebSettings settings2 = getSettings();
        ht htVarA = hs.a().a(context);
        if (htVarA != null && htVarA.i()) {
            settings2.setUserAgentString(kj.a(context));
        }
        setWebViewClient(new gh(this));
        setWebChromeClient(new gg());
    }

    public void d() {
        this.f.a(new Runnable() { // from class: com.yandex.mobile.ads.impl.gn.1
            @Override // java.lang.Runnable
            public final void run() {
                gn.this.a();
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.gi
    public final void a(Context context, String str) {
        gj gjVar = this.e;
        if (gjVar != null) {
            gjVar.a(str);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        a(aax.a(this));
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        a(aax.a(this));
    }

    @Override // com.yandex.mobile.ads.impl.af
    protected String b() {
        return super.b() + "<style type='text/css'> \n  * { \n      -webkit-tap-highlight-color: rgba(0, 0, 0, 0) !important; \n      -webkit-focus-ring-color: rgba(0, 0, 0, 0) !important; \n      outline: none !important; \n    } \n</style> \n" + go.d;
    }

    public void setHtmlWebViewListener(gj gjVar) {
        this.e = gjVar;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = true;
        this.g.a(this, getContext());
        a(aax.a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.j = false;
        a(aax.a(this));
        this.g.b(this, getContext());
        super.onDetachedFromWindow();
    }

    @Override // com.yandex.mobile.ads.impl.aax.a
    public final boolean h() {
        return this.j;
    }

    @Override // com.yandex.mobile.ads.impl.am.b
    public final void a(Intent intent) {
        a(!"android.intent.action.SCREEN_OFF".equals(intent.getAction()) && aax.a(this) && this.g.a(getContext()));
    }

    private void a(boolean z) {
        if (this.i != z) {
            this.i = z;
            gj gjVar = this.e;
            if (gjVar != null) {
                gjVar.b(z);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.af
    public void g() {
        this.e = null;
        super.g();
    }
}
