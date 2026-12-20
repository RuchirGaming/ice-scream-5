package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.d.q;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.VisionDataDBAdapter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class NativeExpressView extends FrameLayout implements j {
    private final AtomicBoolean A;
    private String B;
    private float C;
    private float D;
    private final AtomicBoolean E;
    private com.bytedance.sdk.openadsdk.d.k F;
    private q G;
    private String H;
    private com.bytedance.sdk.openadsdk.dislike.b a;
    private TTDislikeDialogAbstract b;
    private String c;
    private String d;
    private int e;
    protected final AtomicBoolean f;
    protected final Context g;
    protected WeakReference<SSWebView> h;
    protected w i;
    protected String j;
    protected AdSlot k;
    protected com.bytedance.sdk.openadsdk.core.e.i l;
    protected TTNativeExpressAd.ExpressVideoAdListener m;
    protected FrameLayout n;
    protected boolean o;
    protected boolean p;
    protected ScheduledFuture<?> q;
    protected c r;
    protected boolean s;
    protected BackupView t;
    private int u;
    private TTNativeExpressAd.ExpressAdInteractionListener v;
    private d w;
    private e x;
    private final Map<String, com.a.a.a.a.a.c> y;
    private final AtomicBoolean z;

    public NativeExpressView(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, AdSlot adSlot, String str) {
        super(context);
        this.f = new AtomicBoolean(false);
        this.j = "embeded_ad";
        this.y = Collections.synchronizedMap(new HashMap());
        this.z = new AtomicBoolean(false);
        this.A = new AtomicBoolean(false);
        this.B = null;
        this.p = false;
        this.s = false;
        this.E = new AtomicBoolean(false);
        this.H = "{\"id\":0,\"tplId\":0,\"title\":\"\",\"data\":{\"id\":\"root\",\"type\":\"vessel\",\"values\":{\"widthMode\":\"fixed\",\"width\":320,\"height\":320},\"children\":[[{\"type\":\"text\",\"values\":{\"fontSize\":19,\"fontWeight\":500,\"color\":\"#222222\",\"lineHeight\":1.3,\"data\":\"title\"}}],[{\"type\":\"text\",\"values\":{\"fontSize\":15,\"fontWeight\":500,\"color\":\"#999999\",\"lineHeight\":1,\"data\":\"subtitle\"}}],[{\"type\":\"image\",\"values\":{},\"children\":[]}],[{\"type\":\"vessel\",\"values\":{\"height\":40,\"paddingTop\":10,\"paddingRight\":15,\"paddingBottom\":10,\"paddingLeft\":15},\"children\":[[{\"type\":\"logo\",\"values\":{}},{\"type\":\"text\",\"values\":{\"widthMode\":\"auto\",\"paddingTop\":3,\"paddingRight\":0,\"paddingBottom\":3,\"paddingLeft\":6,\"fontSize\":12,\"color\":\"#999999\",\"lineHeight\":1,\"data\":\"source\"}},{\"type\":\"text\",\"values\":{\"widthMode\":\"auto\",\"paddingTop\":3,\"paddingRight\":0,\"paddingBottom\":3,\"paddingLeft\":10,\"fontSize\":12,\"color\":\"#999999\",\"lineHeight\":1,\"data\":\"time\"}},{\"type\":\"empty\",\"values\":{\"height\":18}},{\"type\":\"dislike\",\"values\":{}}]]}]]}}";
        this.j = str;
        this.g = context;
        this.l = iVar;
        a(adSlot);
        f();
    }

    private void a(AdSlot adSlot) {
        this.k = adSlot;
        if (adSlot == null) {
            return;
        }
        this.C = adSlot.getExpressViewAcceptedWidth();
        this.D = this.k.getExpressViewAcceptedHeight();
    }

    protected void f() {
        setBackgroundColor(0);
        if (getWebView().getParent() != null) {
            ((ViewGroup) getWebView().getParent()).removeView(getWebView());
        }
        getWebView().setBackgroundColor(0);
        addView(getWebView(), new FrameLayout.LayoutParams(-1, -1));
        a();
        g();
        b();
        getWebView().addJavascriptInterface(this.i, "SDK_INJECT_GLOBAL");
    }

    private void a() {
        this.c = this.l.P();
        this.d = this.l.S();
        this.u = 3604;
        this.e = ag.a(this.j);
        this.B = this.k.getCodeId();
    }

    protected void g() {
        this.G = new q(1, this.j, this.l);
        w wVar = new w(this.g);
        this.i = wVar;
        wVar.b(getWebView()).a(this.l).a(this.c).b(this.d).b(this.e).c(ag.f(this.l)).a((j) this).a(getTemplateInfo()).a(getWebView()).a(this.G);
    }

    public SSWebView getWebView() {
        WeakReference<SSWebView> weakReference = this.h;
        if (weakReference != null && weakReference.get() != null) {
            return this.h.get();
        }
        WeakReference<SSWebView> weakReferenceC = com.bytedance.sdk.openadsdk.core.widget.webview.d.a().c();
        this.h = weakReferenceC;
        return weakReferenceC.get();
    }

    private void b() {
        a(getWebView());
        com.bytedance.sdk.openadsdk.d.k kVarA = new com.bytedance.sdk.openadsdk.d.k(this.g, this.l, getWebView()).a(false);
        this.F = kVarA;
        kVarA.a(this.G);
        getWebView().setWebViewClient(new f(this.g, this.i, this.l, this.F));
        getWebView().setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.i, this.F));
        getWebView().setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                com.a.a.a.a.a.c cVarA = com.a.a.a.a.a.d.a(NativeExpressView.this.g, NativeExpressView.this.l, NativeExpressView.this.j);
                if (cVarA != null) {
                    cVarA.d();
                }
            }
        });
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.g).a(!this.j.equals("embeded_ad")).a(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.clearCache(true);
            sSWebView.clearHistory();
            WebSettings settings = sSWebView.getSettings();
            settings.setUserAgentString(com.bytedance.sdk.openadsdk.utils.n.a(sSWebView, this.u));
            if (Build.VERSION.SDK_INT >= 21) {
                settings.setMixedContentMode(0);
            }
            settings.setJavaScriptEnabled(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setCacheMode(2);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            settings.setUseWideViewPort(true);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.utils.q.e("NativeExpressView", e.toString());
        }
    }

    public void setVideoAdListener(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        this.m = expressVideoAdListener;
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        BackupView backupView = this.t;
        if (backupView != null) {
            backupView.setDislikeOuter(tTDislikeDialogAbstract);
        }
        this.b = tTDislikeDialogAbstract;
    }

    public void setDislike(com.bytedance.sdk.openadsdk.dislike.b bVar) {
        BackupView backupView = this.t;
        if (backupView != null) {
            backupView.setDislikeInner(bVar);
        }
        this.a = bVar;
    }

    public void setExpressInteractionListener(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.v = expressAdInteractionListener;
    }

    public void setClickCreativeListener(d dVar) {
        this.w = dVar;
    }

    public d getClickCreativeListener() {
        return this.w;
    }

    public e getClickListener() {
        return this.x;
    }

    public void setClickListener(e eVar) {
        this.x = eVar;
    }

    public void setBackupListener(c cVar) {
        this.r = cVar;
    }

    public void i() {
        if (this.i == null || this.E.get()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.i.a("expressShow", jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void j() {
        this.A.set(true);
        this.G.a();
        this.q = com.bytedance.sdk.openadsdk.l.e.d().schedule(new a(1), com.bytedance.sdk.openadsdk.core.n.h().k(), TimeUnit.MILLISECONDS);
        if (!com.bytedance.sdk.openadsdk.core.widget.webview.a.a.e()) {
            a(false, 0.0f, 0.0f, 102);
            return;
        }
        String strC = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.d() != null ? com.bytedance.sdk.openadsdk.core.widget.webview.a.a.d().c() : null;
        if (TextUtils.isEmpty(strC)) {
            a(false, 0.0f, 0.0f, 102);
        } else if (com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.l) == null && !c()) {
            a(false, 0.0f, 0.0f, 103);
        } else {
            getWebView().loadUrl(strC);
        }
    }

    private boolean c() {
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.l;
        return (iVar == null || iVar.z() == null || TextUtils.isEmpty(this.l.z().b()) || TextUtils.isEmpty(this.l.z().e())) ? false : true;
    }

    private JSONObject getTemplateInfo() {
        String strE;
        String strF;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TapjoyConstants.TJC_PLATFORM, TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.C);
            jSONObject2.put("height", this.D);
            if (this.p) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put(VisionDataDBAdapter.VisionDataColumns.COLUMN_CREATIVE, getCreativeJson());
            if (this.l.z() != null) {
                strE = this.l.z().e();
                strF = this.l.z().f();
            } else {
                strE = null;
                strF = null;
            }
            if (!TextUtils.isEmpty(strE)) {
                this.H = strE;
            } else if (com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.l) != null) {
                this.H = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(this.l).e();
            }
            jSONObject.put("template_Plugin", this.H);
            jSONObject.put("diff_template_Plugin", strF);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject getCreativeJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", this.l.O());
            if (this.l.E() != null) {
                jSONObject.put(InMobiNetworkValues.ICON, this.l.E().a());
            }
            JSONArray jSONArray = new JSONArray();
            if (this.l.H() != null) {
                for (int i = 0; i < this.l.H().size(); i++) {
                    com.bytedance.sdk.openadsdk.core.e.h hVar = this.l.H().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", hVar.c());
                    jSONObject2.put("width", hVar.b());
                    jSONObject2.put("url", hVar.a());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", this.l.T());
            jSONObject.put("interaction_type", this.l.D());
            jSONObject.put("title", this.l.M());
            jSONObject.put(InMobiNetworkValues.DESCRIPTION, this.l.N());
            jSONObject.put("source", this.l.C());
            if (this.l.Q() != null) {
                jSONObject.put("comment_num", this.l.Q().e());
                jSONObject.put("score", this.l.Q().d());
                jSONObject.put("app_size", this.l.Q().f());
                jSONObject.put(TapjoyConstants.TJC_APP_PLACEMENT, this.l.Q().g());
            }
            if (this.l.B() != null) {
                jSONObject.put("video", this.l.B().l());
            }
            if (this.l.z() != null) {
                jSONObject.put("dynamic_creative", this.l.z().g());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null) {
            a(false, 0.0f, 0.0f, 105);
        } else {
            boolean zA = kVar.a();
            a(zA, (float) kVar.b(), (float) kVar.c(), zA ? 0 : kVar.h());
        }
    }

    private void a(float f, float f2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int iB = (int) ah.b(this.g, f);
        int iB2 = (int) ah.b(this.g, f2);
        com.bytedance.sdk.openadsdk.utils.q.e("ExpressView", "width:" + iB);
        com.bytedance.sdk.openadsdk.utils.q.e("ExpressView", "height:" + iB2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getWebView().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iB, iB2);
        }
        layoutParams.width = iB;
        layoutParams.height = iB2;
        getWebView().setLayoutParams(layoutParams);
    }

    public void a(int i, com.bytedance.sdk.openadsdk.core.e.g gVar) {
        if (i == -1 || gVar == null) {
            return;
        }
        int i2 = gVar.a;
        int i3 = gVar.b;
        int i4 = gVar.c;
        int i5 = gVar.d;
        String str = gVar.k;
        if (i == 1) {
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
            }
            e eVar = this.x;
            if (eVar != null) {
                eVar.a(gVar);
                this.x.a(str);
                this.x.a(this, i2, i3, i4, i5);
            }
            TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.v;
            if (expressAdInteractionListener != null) {
                expressAdInteractionListener.onAdClicked(this, this.l.D());
                return;
            }
            return;
        }
        if (i == 2) {
            d dVar = this.w;
            if (dVar != null) {
                dVar.a(gVar);
                this.w.a(str);
                this.w.a(this, i2, i3, i4, i5);
            }
            TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener2 = this.v;
            if (expressAdInteractionListener2 != null) {
                expressAdInteractionListener2.onAdClicked(this, this.l.D());
                return;
            }
            return;
        }
        if (i == 3) {
            TTDislikeDialogAbstract tTDislikeDialogAbstract = this.b;
            if (tTDislikeDialogAbstract != null) {
                tTDislikeDialogAbstract.show();
            } else {
                com.bytedance.sdk.openadsdk.dislike.b bVar = this.a;
                if (bVar != null) {
                    bVar.showDislikeDialog();
                } else {
                    TTDelegateActivity.a(this.l);
                }
            }
            TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener3 = this.v;
            if (expressAdInteractionListener3 != null) {
                expressAdInteractionListener3.onAdClicked(this, this.l.D());
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        FrameLayout frameLayout2 = this.n;
        if (frameLayout2 != null) {
            frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
        }
        com.bytedance.sdk.openadsdk.utils.q.b("ClickCreativeListener", "Creativity....mAdType=" + this.j + ",!mVideoPause=" + (true ^ this.o) + "，isAutoPlay=" + ag.g(this.l));
        if ("embeded_ad".equals(this.j) && d() && !this.o && ag.g(this.l)) {
            com.bytedance.sdk.openadsdk.utils.q.b("ClickCreativeListener", "Creative....");
            d dVar2 = this.w;
            if (dVar2 != null) {
                dVar2.a(gVar);
                this.w.a(str);
                this.w.a(this, i2, i3, i4, i5);
            }
        } else {
            com.bytedance.sdk.openadsdk.utils.q.b("ClickCreativeListener", "normal....");
            e eVar2 = this.x;
            if (eVar2 != null) {
                eVar2.a(gVar);
                this.x.a(str);
                this.x.a(this, i2, i3, i4, i5);
            }
        }
        TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener4 = this.v;
        if (expressAdInteractionListener4 != null) {
            expressAdInteractionListener4.onAdClicked(this, this.l.D());
        }
    }

    private boolean d() {
        return com.bytedance.sdk.openadsdk.core.e.i.e(this.l);
    }

    private void a(int i) {
        com.bytedance.sdk.openadsdk.i.a.a().b(com.bytedance.sdk.openadsdk.i.a.b.b().a(getAdSlotType()).c(this.B).e(ag.h(this.d)).b(i).f(com.bytedance.sdk.openadsdk.core.f.a(i)));
    }

    private void e() {
        com.bytedance.sdk.openadsdk.i.a.a().a(com.bytedance.sdk.openadsdk.i.a.b.b().a(getAdSlotType()).c(this.B).e(ag.h(this.d)).a("dynamic_backup_render_new"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    private int getAdSlotType() {
        switch (this.j) {
            case "draw_ad":
                return 9;
            case "rewarded_video":
                return 7;
            case "fullscreen_interstitial_ad":
                return 8;
            case "banner_ad":
                return 1;
            case "interaction":
                return 2;
            case "splash_ad":
                return 3;
            case "embeded_ad":
            default:
                return 5;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.utils.q.e("webviewpool", "onAttachedToWindow+++");
        h();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.openadsdk.utils.q.e("webviewpool", "onFinishTemporaryDetach+++");
        h();
    }

    private void h() {
        if (this.z.getAndSet(false) && getWebView().getParent() == null && !this.s) {
            com.bytedance.sdk.openadsdk.utils.q.e("webviewpool", "attachCallback+++========-----------===========");
            f();
            j();
        }
    }

    private void p() {
        if (this.z.getAndSet(true) || this.s) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.d.a().a(this, this.h, l());
    }

    public void k() {
        if (getWebView() == null || this.E.get()) {
            return;
        }
        try {
            if (this.j.equals("embeded_ad")) {
                com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.g).a(true).a(getWebView());
            }
            getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    boolean l() {
        if ("embeded_ad".equals(this.j) || "draw_ad".equals(this.j)) {
            return false;
        }
        this.E.set(true);
        return true;
    }

    public void m() {
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.d.a().a(this, this.h, true);
            this.E.set(true);
            this.i = null;
            this.a = null;
            this.b = null;
            this.k = null;
            this.l = null;
            this.v = null;
            this.w = null;
            this.x = null;
            this.y.clear();
            this.m = null;
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            q();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.utils.q.c("NativeExpressView", "detach error", th);
        }
    }

    public void n() {
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.d.a().a(this, this.h, true);
            this.E.set(true);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.utils.q.a("NativeExpressView", "backupDestroy remove webview error", th);
        }
        try {
            if (this.n == null || this.n.getParent() == null) {
                return;
            }
            removeView(this.n);
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.utils.q.a("NativeExpressView", "backupDestroy remove video container error", th2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p();
        com.bytedance.sdk.openadsdk.utils.q.e("webviewpool", "onDetachedFromWindow===");
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        p();
    }

    private class a implements Runnable {
        private int b;

        public a(int i) {
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b == 1) {
                com.bytedance.sdk.openadsdk.utils.q.c("NativeExpressView", "MSG_RENDER_TIME_OUT-->OnAdRenderRunnable......run....");
                NativeExpressView.this.a(false, 0.0f, 0.0f, 107);
            }
        }
    }

    protected void a(final boolean z, final float f, final float f2, final int i) {
        q();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            b(z, f, f2, i);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (NativeExpressView.this.l == null) {
                        return;
                    }
                    NativeExpressView.this.b(z, f, f2, i);
                }
            });
        }
    }

    private void q() {
        try {
            if (this.q == null || this.q.isCancelled()) {
                return;
            }
            com.bytedance.sdk.openadsdk.utils.q.b("NativeExpressView", "MSG_RENDER_TIME_OUT-->mRenderTimeOutFuture-->cancel.....success=" + this.q.cancel(false));
            this.q = null;
        } catch (Throwable unused) {
        }
    }

    public boolean o() {
        return this.s;
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.C).intValue();
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.D).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z, float f, float f2, int i) {
        if (this.f.getAndSet(true)) {
            return;
        }
        if (z) {
            this.G.b();
            a(f, f2);
            TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener = this.v;
            if (expressAdInteractionListener != null) {
                expressAdInteractionListener.onRenderSuccess(this, f, f2);
            }
        } else {
            this.G.a(i);
            this.G.c();
            this.G.a(true);
            c cVar = this.r;
            this.s = cVar != null && cVar.a(this, i);
            this.G.d();
            if (this.s) {
                e();
                com.bytedance.sdk.openadsdk.d.e.e(com.bytedance.sdk.openadsdk.core.n.a(), this.l, this.j, "dynamic_backup_render", null);
                BackupView backupView = (BackupView) findViewWithTag("tt_express_backup_fl_tag_26");
                this.t = backupView;
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener2 = this.v;
                if (expressAdInteractionListener2 != null) {
                    expressAdInteractionListener2.onRenderSuccess(this, backupView.getRealWidth(), this.t.getRealHeight());
                }
            } else {
                TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener3 = this.v;
                if (expressAdInteractionListener3 != null) {
                    expressAdInteractionListener3.onRenderFail(this, com.bytedance.sdk.openadsdk.core.f.a(i), i);
                }
            }
            a(i);
        }
        this.G.l();
        this.G.m();
    }
}
