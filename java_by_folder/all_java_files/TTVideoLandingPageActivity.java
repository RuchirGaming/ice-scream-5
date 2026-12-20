package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.a.a.a.a.a.c;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.f;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.d.k;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.y;
import com.ironsource.sdk.constants.Constants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class TTVideoLandingPageActivity extends Activity implements d {
    private ViewStub A;
    private Button B;
    private ProgressBar C;
    private c D;
    private String F;
    private int K;
    private a L;
    private k M;
    private String P;
    private com.bytedance.sdk.openadsdk.preload.falconx.a.a Q;
    private SSWebView a;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private Context e;
    private int f;
    private String g;
    private String h;
    private w i;
    private int j;
    private RelativeLayout k;
    private FrameLayout l;
    private NativeVideoTsView n;
    private long o;
    private i p;
    private RelativeLayout v;
    private TextView w;
    private RoundImageView x;
    private TextView y;
    private TextView z;
    private int m = -1;
    private int q = 0;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private String u = "ダウンロード";
    private boolean E = false;
    private boolean G = false;
    private boolean H = true;
    private boolean I = false;
    private String J = null;
    private AtomicBoolean N = new AtomicBoolean(true);
    private JSONArray O = null;
    private int R = 0;
    private int S = 0;
    private com.bytedance.sdk.openadsdk.core.b.a T = null;
    private final e U = new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.e
        public void a(boolean z) {
            TTVideoLandingPageActivity.this.E = z;
            if (TTVideoLandingPageActivity.this.isFinishing()) {
                return;
            }
            if (z) {
                ah.a((View) TTVideoLandingPageActivity.this.a, 8);
                ah.a((View) TTVideoLandingPageActivity.this.k, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.l.getLayoutParams();
                TTVideoLandingPageActivity.this.r = marginLayoutParams.leftMargin;
                TTVideoLandingPageActivity.this.q = marginLayoutParams.topMargin;
                TTVideoLandingPageActivity.this.s = marginLayoutParams.width;
                TTVideoLandingPageActivity.this.t = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                TTVideoLandingPageActivity.this.l.setLayoutParams(marginLayoutParams);
                return;
            }
            ah.a((View) TTVideoLandingPageActivity.this.a, 0);
            ah.a((View) TTVideoLandingPageActivity.this.k, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.l.getLayoutParams();
            marginLayoutParams2.width = TTVideoLandingPageActivity.this.s;
            marginLayoutParams2.height = TTVideoLandingPageActivity.this.t;
            marginLayoutParams2.leftMargin = TTVideoLandingPageActivity.this.r;
            marginLayoutParams2.topMargin = TTVideoLandingPageActivity.this.q;
            TTVideoLandingPageActivity.this.l.setLayoutParams(marginLayoutParams2);
        }
    };
    private boolean V = false;
    private final BroadcastReceiver W = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                int iC = t.c(TTVideoLandingPageActivity.this.getApplicationContext());
                if (TTVideoLandingPageActivity.this.K == 0 && iC != 0 && TTVideoLandingPageActivity.this.a != null && TTVideoLandingPageActivity.this.J != null) {
                    TTVideoLandingPageActivity.this.a.loadUrl(TTVideoLandingPageActivity.this.J);
                }
                if (TTVideoLandingPageActivity.this.n != null && TTVideoLandingPageActivity.this.n.getNativeVideoController() != null && !TTVideoLandingPageActivity.this.G && TTVideoLandingPageActivity.this.K != iC) {
                    ((f) TTVideoLandingPageActivity.this.n.getNativeVideoController()).a(context);
                }
                TTVideoLandingPageActivity.this.K = iC;
            }
        }
    };

    static /* synthetic */ int c(TTVideoLandingPageActivity tTVideoLandingPageActivity) {
        int i = tTVideoLandingPageActivity.R;
        tTVideoLandingPageActivity.R = i + 1;
        return i;
    }

    static /* synthetic */ int e(TTVideoLandingPageActivity tTVideoLandingPageActivity) {
        int i = tTVideoLandingPageActivity.S;
        tTVideoLandingPageActivity.S = i + 1;
        return i;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            n.a(this);
        } catch (Throwable unused2) {
        }
        this.K = t.c(getApplicationContext());
        setContentView(y.f(this, "tt_activity_videolandingpage"));
        this.Q = com.bytedance.sdk.openadsdk.e.a.a().b();
        this.e = this;
        Intent intent = getIntent();
        this.f = intent.getIntExtra("sdk_version", 1);
        this.g = intent.getStringExtra("adid");
        this.h = intent.getStringExtra("log_extra");
        this.j = intent.getIntExtra("source", -1);
        this.J = intent.getStringExtra("url");
        String stringExtra = intent.getStringExtra("web_title");
        this.F = intent.getStringExtra("event_tag");
        this.P = intent.getStringExtra("gecko_id");
        this.I = intent.getBooleanExtra("video_is_auto_play", true);
        if (bundle != null && bundle.getLong("video_play_position") > 0) {
            this.o = bundle.getLong("video_play_position", 0L);
        }
        String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
        if (b.b()) {
            String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
            if (stringExtra3 != null) {
                try {
                    this.p = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(stringExtra3));
                } catch (Exception unused3) {
                }
            }
            i iVar = this.p;
            if (iVar != null) {
                this.m = iVar.T();
            }
        } else {
            i iVarC = com.bytedance.sdk.openadsdk.core.t.a().c();
            this.p = iVarC;
            if (iVarC != null) {
                this.m = iVarC.T();
            }
            com.bytedance.sdk.openadsdk.core.t.a().g();
        }
        if (this.p == null) {
            finish();
            return;
        }
        if (stringExtra2 != null) {
            try {
                this.L = a.a(new JSONObject(stringExtra2));
            } catch (Exception unused4) {
            }
            a aVar = this.L;
            if (aVar != null) {
                this.o = aVar.g;
                this.G = this.L.a;
            }
        }
        if (bundle != null) {
            String string = bundle.getString("material_meta");
            if (this.p == null) {
                try {
                    this.p = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(string));
                } catch (Throwable unused5) {
                }
            }
            long j = bundle.getLong("video_play_position");
            boolean z = bundle.getBoolean("is_complete");
            if (j > 0) {
                this.o = j;
            }
            if (z) {
                this.G = z;
            }
        }
        e();
        j();
        k();
        a(4);
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.e).a(Build.VERSION.SDK_INT >= 16).b(false).a(this.a);
        this.M = new k(this, this.p, this.a).a(true);
        this.a.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.webview.c(this.e, this.i, this.g, this.M) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageActivity.this.C == null || TTVideoLandingPageActivity.this.isFinishing()) {
                        return;
                    }
                    TTVideoLandingPageActivity.this.C.setVisibility(8);
                } catch (Throwable unused6) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.P)) {
                        return super.shouldInterceptRequest(webView, str);
                    }
                    TTVideoLandingPageActivity.c(TTVideoLandingPageActivity.this);
                    WebResourceResponse webResourceResponseA = com.bytedance.sdk.openadsdk.e.a.a().a(TTVideoLandingPageActivity.this.Q, TTVideoLandingPageActivity.this.P, str);
                    if (webResourceResponseA != null) {
                        TTVideoLandingPageActivity.e(TTVideoLandingPageActivity.this);
                        Log.d("TTVideoLandingPage", "GeckoLog: hit++");
                        return webResourceResponseA;
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable th) {
                    Log.e("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        });
        this.a.getSettings().setUserAgentString(com.bytedance.sdk.openadsdk.utils.n.a(this.a, this.f));
        if (Build.VERSION.SDK_INT >= 21) {
            this.a.getSettings().setMixedContentMode(0);
        }
        com.bytedance.sdk.openadsdk.d.e.a(this.e, this.p);
        this.a.loadUrl(this.J);
        this.a.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.webview.b(this.i, this.M) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageActivity.this.C == null || TTVideoLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (i != 100 || !TTVideoLandingPageActivity.this.C.isShown()) {
                    TTVideoLandingPageActivity.this.C.setProgress(i);
                } else {
                    TTVideoLandingPageActivity.this.C.setVisibility(8);
                }
            }
        });
        this.a.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                if (TTVideoLandingPageActivity.this.D != null) {
                    TTVideoLandingPageActivity.this.D.d();
                }
            }
        });
        TextView textView = this.d;
        if (textView != null) {
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = y.a(this, "tt_web_title_default");
            }
            textView.setText(stringExtra);
        }
        a();
        f();
        c();
    }

    private void c() {
        i iVar = this.p;
        if (iVar == null || iVar.D() != 4) {
            return;
        }
        this.A.setVisibility(0);
        Button button = (Button) findViewById(y.e(this, "tt_browser_download_btn"));
        this.B = button;
        if (button != null) {
            a(d());
            this.B.setOnClickListener(this.T);
            this.B.setOnTouchListener(this.T);
        }
    }

    private String d() {
        i iVar = this.p;
        if (iVar != null && !TextUtils.isEmpty(iVar.O())) {
            this.u = this.p.O();
        }
        return this.u;
    }

    private void a(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.B) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
            @Override // java.lang.Runnable
            public void run() {
                if (TTVideoLandingPageActivity.this.B == null || TTVideoLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.B.setText(str);
            }
        });
    }

    private void e() {
        this.C = (ProgressBar) findViewById(y.e(this, "tt_browser_progress"));
        this.A = (ViewStub) findViewById(y.e(this, "tt_browser_download_btn_stub"));
        this.a = (SSWebView) findViewById(y.e(this, "tt_browser_webview"));
        ImageView imageView = (ImageView) findViewById(y.e(this, "tt_titlebar_back"));
        this.b = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.a != null) {
                        if (TTVideoLandingPageActivity.this.a.canGoBack()) {
                            TTVideoLandingPageActivity.this.a.goBack();
                            return;
                        }
                        if (!TTVideoLandingPageActivity.this.n()) {
                            Map<String, Object> mapA = null;
                            if (TTVideoLandingPageActivity.this.n != null && TTVideoLandingPageActivity.this.n.getNativeVideoController() != null) {
                                mapA = ag.a(TTVideoLandingPageActivity.this.p, TTVideoLandingPageActivity.this.n.getNativeVideoController().o(), TTVideoLandingPageActivity.this.n.getNativeVideoController().u());
                            }
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            com.bytedance.sdk.openadsdk.d.e.a(tTVideoLandingPageActivity, tTVideoLandingPageActivity.p, "embeded_ad", "detail_back", TTVideoLandingPageActivity.this.g(), TTVideoLandingPageActivity.this.h(), mapA);
                            TTVideoLandingPageActivity.this.finish();
                            return;
                        }
                        TTVideoLandingPageActivity.this.onBackPressed();
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(y.e(this, "tt_titlebar_close"));
        this.c = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.n != null) {
                        Map<String, Object> mapA = TTVideoLandingPageActivity.this.n.getNativeVideoController() != null ? ag.a(TTVideoLandingPageActivity.this.p, TTVideoLandingPageActivity.this.n.getNativeVideoController().o(), TTVideoLandingPageActivity.this.n.getNativeVideoController().u()) : null;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.d.e.a(tTVideoLandingPageActivity, tTVideoLandingPageActivity.p, "embeded_ad", "detail_skip", TTVideoLandingPageActivity.this.g(), TTVideoLandingPageActivity.this.h(), mapA);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.d = (TextView) findViewById(y.e(this, "tt_titlebar_title"));
        this.l = (FrameLayout) findViewById(y.e(this, "tt_native_video_container"));
        this.k = (RelativeLayout) findViewById(y.e(this, "tt_native_video_titlebar"));
        this.v = (RelativeLayout) findViewById(y.e(this, "tt_rl_download"));
        this.w = (TextView) findViewById(y.e(this, "tt_video_btn_ad_image_tv"));
        this.y = (TextView) findViewById(y.e(this, "tt_video_ad_name"));
        this.z = (TextView) findViewById(y.e(this, "tt_video_ad_button"));
        this.x = (RoundImageView) findViewById(y.e(this, "tt_video_ad_logo_image"));
        i();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c();
    }

    private void f() {
        if (this.m == 5) {
            try {
                NativeVideoTsView nativeVideoTsView = new NativeVideoTsView(this.e, this.p, true);
                this.n = nativeVideoTsView;
                if (nativeVideoTsView.getNativeVideoController() != null) {
                    this.n.getNativeVideoController().b(false);
                }
                if (this.G) {
                    this.l.setVisibility(0);
                    this.l.removeAllViews();
                    this.l.addView(this.n);
                    this.n.b(true);
                } else {
                    if (!this.I) {
                        this.o = 0L;
                    }
                    if (this.L != null && this.n.getNativeVideoController() != null) {
                        this.n.getNativeVideoController().b(this.L.g);
                        this.n.getNativeVideoController().c(this.L.e);
                    }
                    if (this.n.a(this.o, this.H, this.G)) {
                        this.l.setVisibility(0);
                        this.l.removeAllViews();
                        this.l.addView(this.n);
                    }
                    if (this.n.getNativeVideoController() != null) {
                        this.n.getNativeVideoController().b(false);
                        this.n.getNativeVideoController().a(this.U);
                        this.n.setIsQuiet(n.h().a(ag.d(this.p.S())));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (t.c(this) == 0) {
                try {
                    Toast.makeText(this, y.b(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.n.getNativeVideoController().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0;
        }
        return this.n.getNativeVideoController().r();
    }

    private void i() {
        String strC;
        i iVar = this.p;
        if (iVar == null || iVar.D() != 4) {
            return;
        }
        ah.a((View) this.v, 0);
        if (!TextUtils.isEmpty(this.p.M())) {
            strC = this.p.M();
        } else if (!TextUtils.isEmpty(this.p.N())) {
            strC = this.p.N();
        } else {
            strC = !TextUtils.isEmpty(this.p.C()) ? this.p.C() : "";
        }
        if (this.p.E() != null && this.p.E().a() != null) {
            ah.a((View) this.x, 0);
            ah.a((View) this.w, 4);
            com.bytedance.sdk.openadsdk.j.e.c().a(this.p.E().a(), this.x);
        } else if (!TextUtils.isEmpty(strC)) {
            ah.a((View) this.x, 4);
            ah.a((View) this.w, 0);
            this.w.setText(strC.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.p.O())) {
            this.z.setText(this.p.O());
        }
        if (!TextUtils.isEmpty(strC)) {
            this.y.setText(strC);
        }
        ah.a((View) this.y, 0);
        ah.a((View) this.z, 0);
    }

    private void j() {
        i iVar = this.p;
        if (iVar == null || iVar.D() != 4) {
            return;
        }
        this.D = com.a.a.a.a.a.d.a(this, this.p, this.F);
        com.bytedance.sdk.openadsdk.core.b.a aVar = new com.bytedance.sdk.openadsdk.core.b.a(this, this.p, this.F, this.j);
        this.T = aVar;
        aVar.a(false);
        this.T.c(true);
        this.z.setOnClickListener(this.T);
        this.z.setOnTouchListener(this.T);
        this.T.a(this.D);
    }

    private void k() {
        w wVar = new w(this);
        this.i = wVar;
        wVar.b(this.a).a(this.g).b(this.h).b(this.j).a(this.p).a(this.p.y()).a(this.a).c(ag.f(this.p));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        NativeVideoTsView nativeVideoTsView;
        if (this.E && (nativeVideoTsView = this.n) != null && nativeVideoTsView.getNativeVideoController() != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.a) this.n.getNativeVideoController()).e(null, null);
            this.E = false;
        } else if (n() && !this.N.getAndSet(true)) {
            a(true);
            a(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        i iVar = this.p;
        bundle.putString("material_meta", iVar != null ? iVar.ai().toString() : null);
        bundle.putLong("video_play_position", this.o);
        bundle.putBoolean("is_complete", this.G);
        long jN = this.o;
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            jN = this.n.getNativeVideoController().n();
        }
        bundle.putLong("video_play_position", jN);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.H = false;
        w wVar = this.i;
        if (wVar != null) {
            wVar.h();
        }
        l();
        k kVar = this.M;
        if (kVar != null) {
            kVar.c();
        }
        o();
    }

    private void l() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        this.n.setIsQuiet(false);
        com.bytedance.sdk.openadsdk.core.video.d.d dVarU = this.n.getNativeVideoController().u();
        if (dVarU != null && dVarU.i()) {
            this.n.a(this.o, this.H, this.G);
            return;
        }
        if (!(dVarU == null && this.V) && (dVarU == null || !dVarU.j())) {
            return;
        }
        this.V = false;
        this.n.a(this.o, this.H, this.G);
    }

    @Override // android.app.Activity
    protected void onPause() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2;
        super.onPause();
        w wVar = this.i;
        if (wVar != null) {
            wVar.i();
        }
        m();
        if (this.G || ((nativeVideoTsView2 = this.n) != null && nativeVideoTsView2.getNativeVideoController() != null && this.n.getNativeVideoController().w())) {
            this.G = true;
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) true);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", (Boolean) true);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) true);
        }
        if (this.G || (nativeVideoTsView = this.n) == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        a(this.n.getNativeVideoController());
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        k kVar = this.M;
        if (kVar != null) {
            kVar.d();
        }
    }

    private void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar) {
        q.e("mutilproces", "initFeedNaitiveControllerData-isComplete=" + cVar.w() + ",position=" + cVar.n() + ",totalPlayDuration=" + cVar.p() + ",duration=" + cVar.s());
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) true);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) true);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(cVar.w()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(cVar.n()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(cVar.p()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_duration", Long.valueOf(cVar.s()));
    }

    private void m() {
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null) {
            com.bytedance.sdk.openadsdk.core.video.d.d dVarU = nativeVideoTsView.getNativeVideoController().u();
            if (dVarU != null && dVarU.h()) {
                this.V = true;
                ((f) this.n.getNativeVideoController()).e(this.n.getNativeVideoController().p());
                this.n.getNativeVideoController().a(false);
            } else {
                if (dVarU == null || dVarU.l()) {
                    return;
                }
                ((f) this.n.getNativeVideoController()).e(this.n.getNativeVideoController().p());
                this.n.getNativeVideoController().a(false);
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        b();
        try {
            if (getWindow() != null && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        z.a(this.e, this.a);
        z.a(this.a);
        this.a = null;
        w wVar = this.i;
        if (wVar != null) {
            wVar.j();
        }
        NativeVideoTsView nativeVideoTsView = this.n;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.n.getNativeVideoController().m();
        }
        this.n = null;
        this.p = null;
        k kVar = this.M;
        if (kVar != null) {
            kVar.e();
        }
        if (!TextUtils.isEmpty(this.P)) {
            com.bytedance.sdk.openadsdk.d.e.a.a(this.S, this.R, this.p);
        }
        com.bytedance.sdk.openadsdk.e.a.a().a(this.Q);
    }

    protected void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            this.e.registerReceiver(this.W, intentFilter);
        } catch (Exception unused) {
        }
    }

    protected void b() {
        try {
            this.e.unregisterReceiver(this.W);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return !TextUtils.isEmpty(this.J) && this.J.contains("__luban_sdk");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (this.c == null || !n()) {
            return;
        }
        ah.a((View) this.c, i);
    }

    private void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", z);
            this.i.a("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void o() {
        if (this.p == null) {
            return;
        }
        JSONArray jSONArrayB = b(this.J);
        int iD = ag.d(this.h);
        int iC = ag.c(this.h);
        o<com.bytedance.sdk.openadsdk.d.a> oVarF = n.f();
        if (jSONArrayB == null || oVarF == null || iD <= 0 || iC <= 0) {
            return;
        }
        j jVar = new j();
        jVar.d = jSONArrayB;
        AdSlot adSlotN = this.p.n();
        if (adSlotN == null) {
            return;
        }
        adSlotN.setAdCount(6);
        oVarF.a(adSlotN, jVar, iC, new o.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(int i, String str) {
                TTVideoLandingPageActivity.this.a(0);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.a
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (aVar != null) {
                    try {
                        TTVideoLandingPageActivity.this.N.set(false);
                        TTVideoLandingPageActivity.this.i.b(new JSONObject(aVar.c()));
                    } catch (Exception unused) {
                        TTVideoLandingPageActivity.this.a(0);
                    }
                }
            }
        });
    }

    private JSONArray b(String str) {
        int i;
        JSONArray jSONArray = this.O;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.O;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?id=");
        int iIndexOf2 = str.indexOf(Constants.RequestParameters.AMPERSAND);
        if (iIndexOf == -1 || iIndexOf2 == -1 || (i = iIndexOf + 4) >= iIndexOf2) {
            return null;
        }
        String strSubstring = str.substring(i, iIndexOf2);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(strSubstring);
        return jSONArray2;
    }

    @Override // com.bytedance.sdk.openadsdk.f.d
    public void a(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.O = jSONArray;
        o();
    }
}
