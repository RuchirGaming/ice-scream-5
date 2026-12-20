package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.y;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardFullPlayableManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    private Activity i;
    private i j;
    private e k;
    private String l;
    private PlayableLoadingView n;
    private HomeWatcherReceiver p;
    private int m = 1;
    protected final AtomicBoolean a = new AtomicBoolean(false);
    protected final AtomicBoolean b = new AtomicBoolean(false);
    private boolean o = true;
    boolean c = false;
    boolean d = false;
    long e = 0;
    int f = 0;
    int g = 0;
    int h = 0;
    private boolean q = false;

    public b(Activity activity) {
        this.i = activity;
    }

    public void a(e eVar, i iVar, String str, int i) {
        if (this.q) {
            return;
        }
        this.q = true;
        this.k = eVar;
        this.j = iVar;
        this.l = str;
        this.m = i;
        l();
    }

    private void l() {
        Activity activity = this.i;
        this.n = (PlayableLoadingView) activity.findViewById(y.e(activity, "tt_reward_playable_loading"));
    }

    public boolean a() {
        if (this.n == null) {
            return false;
        }
        i iVar = this.j;
        if (iVar == null || !iVar.u() || !i.b(this.j)) {
            this.n.a();
            return false;
        }
        this.n.b();
        return true;
    }

    public void b() {
        if (this.a.getAndSet(true) || this.k.c() == null || this.k.d() == null) {
            return;
        }
        ah.a((View) this.k.c(), 0);
        ah.a((View) this.k.d(), 8);
    }

    public void a(DownloadListener downloadListener) {
        if (this.k.d() == null) {
            return;
        }
        String strM = m();
        if (TextUtils.isEmpty(strM)) {
            return;
        }
        this.k.d().setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.i, this.k.f(), this.j.P(), null) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.b.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (b.this.o) {
                    com.bytedance.sdk.openadsdk.d.e.b(this.d, b.this.j, b.this.l, "loading_h5_success", (JSONObject) null);
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                b.this.o = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                b.this.o = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                b.this.o = false;
            }
        });
        this.k.d().loadUrl(strM);
        this.k.d().getSettings().setDisplayZoomControls(false);
        this.k.d().setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.k.f(), this.k.g()));
        this.k.d().setDownloadListener(downloadListener);
    }

    private String m() {
        i iVar;
        String strJ = n.h().j();
        q.c("Playable", "getPlayableLoadH5Url->loadH5Url=" + strJ);
        if (TextUtils.isEmpty(strJ) || (iVar = this.j) == null || iVar.Q() == null) {
            return strJ;
        }
        String strB = this.j.Q().b();
        int iD = this.j.Q().d();
        int iE = this.j.Q().e();
        String strA = this.j.E().a();
        String strP = this.j.P();
        String strC = this.j.Q().c();
        String strA2 = this.j.Q().a();
        String strB2 = this.j.Q().b();
        String strM = this.j.M();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("appname=");
        stringBuffer.append(URLEncoder.encode(strB));
        stringBuffer.append("&stars=");
        stringBuffer.append(iD);
        stringBuffer.append("&comments=");
        stringBuffer.append(iE);
        stringBuffer.append("&icon=");
        stringBuffer.append(URLEncoder.encode(strA));
        stringBuffer.append("&downloading=");
        stringBuffer.append(true);
        stringBuffer.append("&id=");
        stringBuffer.append(URLEncoder.encode(strP));
        stringBuffer.append("&pkg_name=");
        stringBuffer.append(URLEncoder.encode(strC));
        stringBuffer.append("&download_url=");
        stringBuffer.append(URLEncoder.encode(strA2));
        stringBuffer.append("&name=");
        stringBuffer.append(URLEncoder.encode(strB2));
        stringBuffer.append("&orientation=");
        stringBuffer.append(this.m == 1 ? "portrait" : "landscape");
        stringBuffer.append("&apptitle=");
        stringBuffer.append(URLEncoder.encode(strM));
        String str = strJ + "?" + stringBuffer.toString();
        q.c("Playable", "Playable-loadH5Url=" + str);
        return str;
    }

    public void c() {
        this.c = true;
    }

    public boolean d() {
        return this.c;
    }

    public void a(boolean z) {
        if (Build.VERSION.SDK_INT < 19 || !z) {
            return;
        }
        this.k.c().getSettings().setDomStorageEnabled(true);
    }

    public void b(boolean z) {
        if (z) {
            try {
                if (!TextUtils.isEmpty(this.k.p()) && this.k.n() != 0) {
                    com.bytedance.sdk.openadsdk.i.a.a().a(this.k.p(), this.k.n(), this.k.o());
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            try {
                if (TextUtils.isEmpty(this.k.p())) {
                    return;
                }
                com.bytedance.sdk.openadsdk.i.a.a().b(this.k.p());
            } catch (Throwable unused2) {
            }
        }
    }

    public void e() {
        try {
            HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
            this.p = homeWatcherReceiver;
            homeWatcherReceiver.a(new HomeWatcherReceiver.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.b.2
                @Override // com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver.a
                public void a() {
                    b.this.d = true;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.HomeWatcherReceiver.a
                public void b() {
                    b.this.d = true;
                }
            });
            this.i.getApplicationContext().registerReceiver(this.p, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        } catch (Throwable unused) {
        }
    }

    public void a(Context context) {
        try {
            this.p.a(null);
            context.unregisterReceiver(this.p);
        } catch (Throwable unused) {
        }
    }

    public void a(String str) {
        if (this.d) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - this.e));
            com.bytedance.sdk.openadsdk.d.e.e(this.i, this.j, this.l, str, map);
            if ("return_foreground".equals(str)) {
                this.d = false;
            }
        }
    }

    public void f() {
        this.e = System.currentTimeMillis();
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - this.e));
        }
    }

    public void a(int i) {
        PlayableLoadingView playableLoadingView = this.n;
        if (playableLoadingView != null) {
            playableLoadingView.setProgress(i);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e eVar) {
        PlayableLoadingView playableLoadingView = this.n;
        if (playableLoadingView == null || playableLoadingView.getPlayView() == null || !i.b(this.j)) {
            return;
        }
        this.n.getPlayView().setOnClickListener(eVar);
        this.n.getPlayView().setOnTouchListener(eVar);
    }

    public void g() {
        PlayableLoadingView playableLoadingView = this.n;
        if (playableLoadingView != null) {
            playableLoadingView.a();
        }
    }

    public void h() {
        this.b.set(true);
    }

    public boolean i() {
        return this.b.get();
    }

    public int b(int i) {
        return this.h - (this.g - i);
    }

    public int j() {
        return this.g;
    }

    public int k() {
        return this.f;
    }

    public void a(int i, boolean z) {
        this.g = n.h().o(String.valueOf(i));
        this.h = n.h().a(String.valueOf(i), z);
    }

    public void c(int i) {
        this.f = i - 1;
    }

    public void d(int i) {
        this.f = i;
    }
}
