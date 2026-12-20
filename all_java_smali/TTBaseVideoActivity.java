package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.c;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.c.b;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.h.d;
import com.bytedance.sdk.openadsdk.h.e;
import com.bytedance.sdk.openadsdk.h.f;
import com.bytedance.sdk.openadsdk.h.g;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.y;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import com.yodo1.android.ops.constants.Yodo1ErrorCode;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class TTBaseVideoActivity extends Activity implements b, f, ai.a {
    static final String b = y.a(n.a(), "tt_txt_skip");
    static final String c = y.a(n.a(), "tt_feedback_submit_text");
    static final String d = y.a(n.a(), "tt_feedback_thank_text") + "\n" + y.a(n.a(), "tt_feedback_experience_text");
    final AtomicBoolean A;
    protected final AtomicBoolean B;
    protected com.bytedance.sdk.openadsdk.core.widget.a C;
    protected IListenerManager D;
    protected String E;
    protected g F;
    boolean G;
    boolean H;
    ProgressBar I;
    protected int J;
    String K;
    protected com.bytedance.sdk.openadsdk.component.reward.b.a L;
    protected boolean M;
    protected e N;
    protected d O;
    private com.bytedance.sdk.openadsdk.core.b.e P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private float T;
    private int U;
    private int V;
    private int W;
    protected final String a;
    Context e;
    i f;
    String g;
    RewardDislikeDialog h;
    RewardDislikeToast i;
    c j;
    com.bytedance.sdk.openadsdk.component.reward.view.a k;
    com.bytedance.sdk.openadsdk.component.reward.a.c l;
    com.bytedance.sdk.openadsdk.component.reward.view.b m;
    com.bytedance.sdk.openadsdk.component.reward.a.d n;
    com.bytedance.sdk.openadsdk.component.reward.a.a o;
    com.bytedance.sdk.openadsdk.component.reward.a.e p;
    com.bytedance.sdk.openadsdk.component.reward.a.b q;
    final ai r;
    boolean s;
    int t;
    int u;
    protected int v;
    final AtomicBoolean w;
    final AtomicBoolean x;
    final AtomicBoolean y;
    final AtomicBoolean z;

    protected abstract boolean A();

    protected boolean B() {
        return false;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    protected void s() {
    }

    protected abstract void z();

    public TTBaseVideoActivity() {
        this.a = A() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.j = new c(this);
        this.k = new com.bytedance.sdk.openadsdk.component.reward.view.a(this);
        this.l = new com.bytedance.sdk.openadsdk.component.reward.a.c(this);
        this.m = new com.bytedance.sdk.openadsdk.component.reward.view.b(this);
        this.n = new com.bytedance.sdk.openadsdk.component.reward.a.d(this);
        this.o = new com.bytedance.sdk.openadsdk.component.reward.a.a(this);
        this.p = new com.bytedance.sdk.openadsdk.component.reward.a.e(this);
        this.q = new com.bytedance.sdk.openadsdk.component.reward.a.b(this);
        this.r = new ai(Looper.getMainLooper(), this);
        this.s = false;
        this.v = 0;
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.z = new AtomicBoolean(false);
        this.A = new AtomicBoolean(false);
        this.B = new AtomicBoolean(false);
        this.Q = false;
        this.R = false;
        this.J = -1;
        this.K = "video_player";
        this.S = false;
        this.U = 1;
        this.N = new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.16
            @Override // com.bytedance.sdk.openadsdk.h.e
            public void a() {
                TTBaseVideoActivity.this.s();
            }
        };
        this.O = new d() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.h.d
            public void a() {
                if (TTBaseVideoActivity.this.isFinishing()) {
                    return;
                }
                if ((TTBaseVideoActivity.this.f == null || TTBaseVideoActivity.this.f.u()) && TTBaseVideoActivity.this.f != null && TTBaseVideoActivity.this.f.v()) {
                    TTBaseVideoActivity.this.r.removeMessages(800);
                    TTBaseVideoActivity.this.r.sendMessage(TTBaseVideoActivity.this.e(1));
                }
            }
        };
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a(getIntent());
        a(bundle);
        try {
            this.v = ah.c(this, ah.j(this));
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            n.a(this);
        } catch (Throwable unused) {
        }
        if (bundle != null && bundle.getLong("video_current") > 0) {
            this.n.b(bundle.getLong("video_current", 0L));
        }
        this.e = this;
        g gVar = new g(getApplicationContext());
        this.F = gVar;
        gVar.a(this);
        this.J = this.F.g();
        q.b("onVolumeChanged", "onCreate >>>>>> mVolume = " + this.J);
    }

    protected void a() {
        f();
        this.l.b(this.s);
        this.p.h();
        h();
        a(A() ? "reward_endcard" : "fullscreen_endcard");
        g();
        if (i.b(this.f)) {
            this.q.e();
        }
        this.t = (int) this.n.y();
        this.j.a(e(), this.T == 100.0f);
        this.k.c();
        j();
        b();
        z();
        C();
        i();
    }

    private void C() {
        if (A()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.component.reward.b.c.a(this.f)) {
            com.bytedance.sdk.openadsdk.component.reward.b.c cVar = new com.bytedance.sdk.openadsdk.component.reward.b.c(this, this.f, this.V, this.W);
            this.L = cVar;
            cVar.a(this.l, this.j);
            this.L.a(this.n.v());
            this.L.a(this.U);
            this.L.a(this.T);
            this.L.a(this.P);
            return;
        }
        if (com.bytedance.sdk.openadsdk.component.reward.b.b.c(this.f)) {
            com.bytedance.sdk.openadsdk.component.reward.b.b bVar = new com.bytedance.sdk.openadsdk.component.reward.b.b(this, this.f, this.V, this.W);
            this.L = bVar;
            bVar.a(this.l, this.j);
            this.L.a(this.U);
            this.L.a(this.T);
        }
    }

    protected void b() {
        if (i.a(this.f) && this.J == 0) {
            this.s = true;
            this.l.b(true);
        }
    }

    void c() {
        if (i.c(this.f) && this.s) {
            this.l.b(true);
            this.F.a(true);
        }
    }

    protected void d() {
        this.l.a();
        this.l.a(A(), this.f);
        this.l.a(this.f.ag());
        if (i.a(this.f)) {
            this.p.c().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.p.d().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.l.c(true);
            if (i.b(this.f)) {
                this.j.b();
                ah.a((View) this.p.c(), 4);
                ah.a((View) this.p.d(), 0);
            }
        }
        this.j.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F() {
        return this.f.T() == 15 || this.f.T() == 5 || this.f.T() == 50;
    }

    protected void a(String str) {
        this.p.a(str, new com.bytedance.sdk.openadsdk.component.reward.a.e.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.a.e.a
            public void a(WebView webView, String str2) {
                try {
                    if (i.b(TTBaseVideoActivity.this.f) && !TTBaseVideoActivity.this.isFinishing() && TTBaseVideoActivity.this.f.u() && !TTBaseVideoActivity.this.f.v()) {
                        TTBaseVideoActivity.this.r.sendMessageDelayed(TTBaseVideoActivity.this.e(0), 1000L);
                    }
                } catch (Throwable unused) {
                }
                try {
                    if (TTBaseVideoActivity.this.p.j() && i.b(TTBaseVideoActivity.this.f)) {
                        TTBaseVideoActivity.this.q.b();
                        TTBaseVideoActivity.this.p.c(true);
                        TTBaseVideoActivity.this.p.b(true);
                        com.bytedance.sdk.openadsdk.d.e.b(TTBaseVideoActivity.this.e, TTBaseVideoActivity.this.f, TTBaseVideoActivity.this.a, "py_loading_success", (JSONObject) null);
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.a.e.a
            public void a(WebView webView, String str2, Bitmap bitmap) {
                if (TTBaseVideoActivity.this.S || !i.b(TTBaseVideoActivity.this.f)) {
                    return;
                }
                TTBaseVideoActivity.this.S = true;
                TTBaseVideoActivity.this.q.a(TTBaseVideoActivity.this.u, TTBaseVideoActivity.this.A());
                TTBaseVideoActivity.this.r.sendEmptyMessageDelayed(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED, TTBaseVideoActivity.this.q.j() * 1000);
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                messageObtain.arg1 = TTBaseVideoActivity.this.q.j();
                TTBaseVideoActivity.this.r.sendMessage(messageObtain);
                TTBaseVideoActivity.this.q.f();
                HashMap map = null;
                if (!TextUtils.isEmpty(TTBaseVideoActivity.this.E)) {
                    map = new HashMap();
                    map.put("rit_scene", TTBaseVideoActivity.this.E);
                }
                com.bytedance.sdk.openadsdk.d.e.a(TTBaseVideoActivity.this.e, TTBaseVideoActivity.this.f, TTBaseVideoActivity.this.a, map);
                TTBaseVideoActivity.this.D();
                TTBaseVideoActivity.this.q.h();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.a.e.a
            public void a(WebView webView, int i) {
                try {
                    if (i.b(TTBaseVideoActivity.this.f) && TTBaseVideoActivity.this.f.u() && !TTBaseVideoActivity.this.isFinishing()) {
                        TTBaseVideoActivity.this.q.a(i);
                    }
                } catch (Throwable unused) {
                }
            }
        });
        if (i.b(this.f)) {
            com.bytedance.sdk.openadsdk.component.reward.a.e eVar = this.p;
            eVar.a(eVar.d());
            this.q.a(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.9
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                    TTBaseVideoActivity.this.o.b();
                    TTBaseVideoActivity.this.E();
                }
            });
        }
        this.q.a(this.G);
        this.p.a(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.10
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                TTBaseVideoActivity.this.o.b();
                TTBaseVideoActivity.this.E();
            }
        });
    }

    protected String e() {
        String strA = y.a(this, "tt_video_download_apk");
        i iVar = this.f;
        if (iVar == null) {
            return strA;
        }
        if (TextUtils.isEmpty(iVar.O())) {
            return this.f.D() != 4 ? y.a(this, "tt_video_mobile_go_detail") : strA;
        }
        return this.f.O();
    }

    protected void f() {
        if (this.q.a() && i.b(this.f) && this.f.v()) {
            this.r.sendMessageDelayed(e(2), 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message e(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 800;
        messageObtain.arg1 = i;
        return messageObtain;
    }

    protected void g() {
        this.k.a(this.f);
        this.k.a(e());
    }

    private void G() {
        i iVar = this.f;
        if (iVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.i.a.b bVarE = com.bytedance.sdk.openadsdk.i.a.b.b().a(A() ? 7 : 8).c(String.valueOf(ag.d(iVar.S()))).e(ag.h(this.f.S()));
        bVarE.b(this.p.n()).f(this.p.o());
        bVarE.g(this.f.S()).d(this.f.P());
        com.bytedance.sdk.openadsdk.i.a.a().f(bVarE);
    }

    void h() {
        this.p.a(Boolean.valueOf(A()), this.E);
        this.p.e().a(this.j.j()).a(this.G).a(this.N).a(this.O).a(new com.bytedance.sdk.openadsdk.h.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.11
            @Override // com.bytedance.sdk.openadsdk.h.b
            public void a(boolean z, int i, String str) {
                q.b("end card load finish: ", "code=" + i + " msg=" + str + " isRenderSuc=" + z);
                StringBuilder sb = new StringBuilder();
                sb.append("loadFinish:isRenderSuc = ");
                sb.append(z);
                Log.i("TTBaseVideoActivity", sb.toString());
                if (z) {
                    TTBaseVideoActivity.this.q.c();
                }
                if (!i.d(TTBaseVideoActivity.this.f) || i.a(TTBaseVideoActivity.this.f)) {
                    return;
                }
                q.b("TTBaseVideoActivity", "TimeTrackLog report from js " + z);
                TTBaseVideoActivity.this.p.a(z, i, str);
            }
        });
    }

    void a(boolean z) {
        if ((Build.VERSION.SDK_INT < 17 || !isDestroyed()) && !isFinishing()) {
            this.p.s();
            this.K = "endcard";
            this.z.set(false);
            this.A.set(false);
            RewardDislikeToast rewardDislikeToast = this.i;
            if (rewardDislikeToast != null) {
                rewardDislikeToast.a();
            }
            L();
            c();
            if (this.w.getAndSet(true)) {
                return;
            }
            this.y.set(z);
            com.bytedance.sdk.openadsdk.core.widget.a aVar = this.C;
            if (aVar != null && aVar.isShowing()) {
                this.C.dismiss();
            }
            this.l.d(i.b(this.f));
            this.l.c(i.a(this.f));
            if (B() && i.a(this.f) && z) {
                this.l.d(true);
            }
            this.p.t();
            if (!i.a(this.f, this.p.j(), this.q.d(), this.p.u()) && !i.a(this.f)) {
                if (!i.d(this.f)) {
                    q.b("TTBaseVideoActivity", "TimeTrackLog report 408 from backup page");
                    this.p.a(false, 408, "end_card_timeout");
                }
                this.p.v();
                this.p.a(8);
                this.k.b();
                H();
                this.l.c(false);
                G();
                if (!A() && this.n.a() && this.y.get()) {
                    this.n.j();
                    return;
                }
                return;
            }
            if (!i.d(this.f) && !i.a(this.f)) {
                q.b("TTBaseVideoActivity", "TimeTrackLog report Success from Android");
                this.p.a(true, 0, null);
            }
            this.p.a(0.0f);
            this.j.a(0.0f);
            this.p.a(0);
            i iVar = this.f;
            if (iVar != null && iVar.w()) {
                int iP = n.h().p(String.valueOf(this.u));
                if (i.b(this.f)) {
                    iP = (n.h().o(String.valueOf(this.u)) + 1) * 1000;
                }
                if (iP == -1) {
                    H();
                } else if (iP >= 0) {
                    this.r.sendEmptyMessageDelayed(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED, iP);
                }
            } else {
                i iVar2 = this.f;
                if (iVar2 != null && !iVar2.w()) {
                    int iM = n.h().m(String.valueOf(this.u));
                    if (iM == -1) {
                        H();
                    } else if (iM >= 0) {
                        this.r.sendEmptyMessageDelayed(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED, iM);
                    }
                }
            }
            this.r.sendEmptyMessageDelayed(TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL, 100L);
            this.p.a(this.s, true);
            this.p.c(true);
            this.j.b(8);
            this.p.b(true);
        }
    }

    private void H() {
        this.l.d();
        this.j.d(0);
    }

    protected void i() {
        if (i.b(this.f)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.b.a aVar = this.L;
        if (aVar != null) {
            aVar.a(this.j.h());
        }
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        com.bytedance.sdk.openadsdk.component.reward.b.a aVar = this.L;
        if (aVar != null && !aVar.c()) {
            HashMap map = new HashMap();
            if (B()) {
                map.put("dynamic_show_type", Integer.valueOf(this.m.h() ? 1 : 0));
            }
            if (!TextUtils.isEmpty(this.E)) {
                map.put("rit_scene", this.E);
            }
            com.bytedance.sdk.openadsdk.d.e.a(this.e, this.f, this.a, map);
            D();
            return;
        }
        boolean zA = a(this.n.f(), false);
        if (!B()) {
            this.n.x();
        }
        if (zA) {
            return;
        }
        a(false);
        this.n.a(1);
    }

    protected boolean a(long j, boolean z, Map<String, Object> map) {
        if (!this.n.u()) {
            return false;
        }
        Message message = new Message();
        message.what = 300;
        this.r.sendMessageDelayed(message, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        boolean zA = this.n.a(j, this.s);
        if (zA && !z) {
            com.bytedance.sdk.openadsdk.d.e.a(this.e, this.f, this.a, map);
            D();
        }
        return zA;
    }

    void j() {
        i iVar = this.f;
        if (iVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.b.e eVar = new com.bytedance.sdk.openadsdk.core.b.e(this, iVar, this.a, A() ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.12
            @Override // com.bytedance.sdk.openadsdk.core.b.e
            public void b(View view, int i, int i2, int i3, int i4) {
                TTBaseVideoActivity.this.a(view, i, i2, i3, i4);
                if (view.getId() == y.e(TTBaseVideoActivity.this, "tt_playable_play") && TTBaseVideoActivity.this.f.x()) {
                    HashMap map = new HashMap();
                    if (TTBaseVideoActivity.this.f.B() != null) {
                        map.put("playable_url", TTBaseVideoActivity.this.f.B().i());
                    }
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.d.e.g(tTBaseVideoActivity, tTBaseVideoActivity.f, TTBaseVideoActivity.this.a, "click_playable_download_button_loading", map);
                }
                TTBaseVideoActivity.this.o.a(view, new com.bytedance.sdk.openadsdk.component.reward.a.a.InterfaceC0055a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.12.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.a.a.InterfaceC0055a
                    public void a(String str, JSONObject jSONObject) {
                        TTBaseVideoActivity.this.a(str, jSONObject);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.a.a.InterfaceC0055a
                    public void a(View view2) {
                        TTBaseVideoActivity.this.a(view2);
                    }
                });
            }
        };
        this.P = eVar;
        eVar.a(this.j.k());
        if (!TextUtils.isEmpty(this.E)) {
            HashMap map = new HashMap();
            map.put("rit_scene", this.E);
            this.P.a(map);
        }
        if (this.o.c() != null) {
            this.P.a(this.o.c());
        }
        this.q.a(this.P);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTBaseVideoActivity.this.a(view);
                } catch (Exception e) {
                    q.e("TTBaseVideoActivity", "onClickReport error :" + e.getMessage());
                }
            }
        };
        c cVar = this.j;
        com.bytedance.sdk.openadsdk.core.b.e eVar2 = this.P;
        cVar.a(eVar2, eVar2, onClickListener);
        this.k.a(this.P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        if (view == null) {
            return;
        }
        if (view.getId() == y.e(this, "tt_rb_score")) {
            a("click_play_star_level", (JSONObject) null);
        } else if (view.getId() == y.e(this, "tt_comment_vertical")) {
            a("click_play_star_nums", (JSONObject) null);
        } else if (view.getId() == y.e(this, "tt_reward_ad_appname")) {
            a("click_play_source", (JSONObject) null);
        } else if (view.getId() == y.e(this, "tt_reward_ad_icon")) {
            a("click_play_logo", (JSONObject) null);
        } else if (view.getId() == y.e(this, "tt_video_reward_bar") || view.getId() == y.e(this, "tt_click_lower_non_content_layout") || view.getId() == y.e(this, "tt_click_upper_non_content_layout")) {
            a("click_start_play_bar", k());
        } else if (view.getId() == y.e(this, "tt_reward_ad_download")) {
            a("click_start_play", k());
        } else if (view.getId() == y.e(this, "tt_video_reward_container")) {
            a("click_video", k());
        } else if (view.getId() == y.e(this, "tt_reward_ad_download_backup")) {
            a("fallback_endcard_click", k());
        }
        b(view);
    }

    private void b(View view) {
        if (!l() || this.f == null || view == null) {
            return;
        }
        if (view.getId() == y.e(this, "tt_rb_score")) {
            M();
            return;
        }
        if (view.getId() == y.e(this, "tt_comment_vertical")) {
            M();
            return;
        }
        if (view.getId() == y.e(this, "tt_reward_ad_appname")) {
            M();
            return;
        }
        if (view.getId() == y.e(this, "tt_reward_ad_icon")) {
            M();
            return;
        }
        if (view.getId() == y.e(this, "tt_video_reward_bar") || view.getId() == y.e(this, "tt_click_lower_non_content_layout") || view.getId() == y.e(this, "tt_click_upper_non_content_layout")) {
            M();
            return;
        }
        if (view.getId() == y.e(this, "tt_reward_ad_download")) {
            M();
        } else if (view.getId() == y.e(this, "tt_video_reward_container")) {
            M();
        } else if (view.getId() == y.e(this, "tt_reward_ad_download_backup")) {
            M();
        }
    }

    protected JSONObject k() {
        try {
            long jN = this.n.n();
            int iO = this.n.o();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, jN);
                jSONObject.put("percent", iO);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, JSONObject jSONObject) {
        Context context = this.e;
        i iVar = this.f;
        String str2 = this.a;
        if (!A()) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.d.e.a(context, iVar, str2, str, jSONObject);
    }

    boolean l() {
        i iVar = this.f;
        return (iVar == null || iVar.A() == 1) ? false : true;
    }

    protected void m() {
        HashMap map = new HashMap();
        if (i.b(this.f)) {
            this.q.a(map);
        }
        Context context = this.e;
        i iVar = this.f;
        String str = this.a;
        if (A()) {
            map = null;
        }
        com.bytedance.sdk.openadsdk.d.e.d(context, iVar, str, "click_close", map);
    }

    protected void n() {
        this.u = ag.d(this.f.S());
        this.s = n.h().b(this.u);
        this.T = this.f.ae();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.e.getResources().getConfiguration().orientation == 1) {
                this.U = 1;
                return;
            } else {
                this.U = 2;
                return;
            }
        }
        this.U = this.f.ad();
    }

    protected void o() {
        i iVar = this.f;
        if (iVar == null) {
            finish();
            return;
        }
        setContentView(this.j.a(iVar));
        p();
        this.j.a(this.f, this.a, this.U, A(), this.l);
        this.k.a();
        this.p.a(this.f, this.a, this.U, A());
        this.p.b(this.V, this.W);
        this.q.a(this.p, this.f, this.a, this.U);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    protected void p() {
        float fMin;
        float fMax;
        int iMax;
        int i;
        int iMax2 = 0;
        if (Build.VERSION.SDK_INT != 26) {
            if (this.U == 2) {
                setRequestedOrientation(0);
            } else {
                setRequestedOrientation(1);
            }
        }
        float fK = K();
        float fJ = J();
        if (this.U == 2) {
            fMin = Math.max(fK, fJ);
            fMax = Math.min(fK, fJ);
        } else {
            fMin = Math.min(fK, fJ);
            fMax = Math.max(fK, fJ);
        }
        Context context = this.e;
        int iC = ah.c(context, ah.j(context));
        if (this.U != 2) {
            if (ah.b((Activity) this)) {
                fMax -= iC;
            }
        } else if (ah.b((Activity) this)) {
            fMin -= iC;
        }
        if (A()) {
            this.V = (int) fMin;
            this.W = (int) fMax;
            return;
        }
        int i2 = 20;
        if (this.U != 2) {
            float f = this.T;
            if (f == 0.0f || f == 100.0f) {
                iMax = 0;
                i = 0;
                i2 = 0;
            } else {
                float f2 = 20;
                iMax = (int) Math.max((fMax - (((fMin - f2) - f2) / f)) / 2.0f, 0.0f);
                i = iMax;
                iMax2 = 20;
            }
        } else {
            float f3 = this.T;
            if (f3 == 0.0f || f3 == 100.0f) {
                iMax = 0;
                i = 0;
                i2 = 0;
            } else {
                float f4 = 20;
                iMax2 = (int) Math.max((fMin - (((fMax - f4) - f4) * f3)) / 2.0f, 0.0f);
                i2 = iMax2;
                iMax = 20;
                i = 20;
            }
        }
        float f5 = iMax2;
        float f6 = i2;
        this.V = (int) ((fMin - f5) - f6);
        float f7 = iMax;
        float f8 = i;
        this.W = (int) ((fMax - f7) - f8);
        getWindow().getDecorView().setPadding(ah.d(this, f5), ah.d(this, f7), ah.d(this, f6), ah.d(this, f8));
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.p.w();
    }

    @Override // android.app.Activity
    protected void onResume() {
        boolean z = true;
        this.R = true;
        q.b("TTBaseVideoActivity", "onResume mIsActivityShow=" + this.R + " mIsMute=" + this.s);
        if (N()) {
            L();
        }
        if (i.a(this.f)) {
            if (this.J == 0) {
                this.s = true;
            }
            if (this.s) {
                this.F.a(true);
                this.l.b(true);
            }
        }
        super.onResume();
        this.p.m();
        g gVar = this.F;
        if (gVar != null) {
            gVar.a(this);
            this.F.e();
        }
        com.bytedance.sdk.openadsdk.component.reward.a.d dVar = this.n;
        if (!this.w.get() && !this.z.get()) {
            z = false;
        }
        dVar.b(z, this);
        if (this.q.i() && i.b(this.f)) {
            this.q.a("return_foreground");
            com.bytedance.sdk.openadsdk.core.widget.a aVar = this.C;
            if ((aVar == null || !aVar.isShowing()) && this.q.k() > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                messageObtain.arg1 = this.q.k();
                this.r.sendMessage(messageObtain);
            }
        }
        t();
        com.bytedance.sdk.openadsdk.component.reward.view.b bVar = this.m;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.R = false;
        q.b("TTBaseVideoActivity", "onPause mIsActivityShow=" + this.R + " mIsMute=" + this.s);
        if (!this.z.get()) {
            this.n.h();
        }
        if (i.b(this.f)) {
            this.r.removeMessages(900);
            this.r.removeMessages(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED);
            this.q.a("go_background");
        }
        this.p.l();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        q.b("TTBaseVideoActivity", "onStop mIsMute=" + this.s + " mLast=" + this.F.b() + " mVolume=" + this.J);
        this.p.k();
        if (i.b(this.f)) {
            this.r.removeMessages(900);
            this.r.removeMessages(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED);
            this.q.a("go_background");
        }
        if (this.s) {
            runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.14
                @Override // java.lang.Runnable
                public void run() {
                    if (TTBaseVideoActivity.this.F.b() > 0) {
                        TTBaseVideoActivity.this.F.a(false);
                    }
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.component.reward.view.b bVar = this.m;
        if (bVar != null) {
            bVar.f();
        }
        RewardDislikeToast rewardDislikeToast = this.i;
        if (rewardDislikeToast != null) {
            rewardDislikeToast.b();
        }
        this.r.removeCallbacksAndMessages(null);
        z.a(this.e, this.p.c());
        z.a(this.p.c());
        this.n.d(A());
        com.bytedance.sdk.openadsdk.component.reward.b.a aVar = this.L;
        if (aVar != null && !aVar.b() && !this.w.get()) {
            this.p.q();
        }
        this.p.i();
        g gVar = this.F;
        if (gVar != null) {
            gVar.f();
            this.F.a((f) null);
        }
        this.q.a(getApplicationContext());
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString("material_meta", this.f != null ? this.f.ai().toString() : null);
            bundle.putString("multi_process_meta_md5", this.g);
            bundle.putString("video_cache_url", this.n.v());
            bundle.putLong("video_current", this.n.p());
            bundle.putBoolean("is_mute", this.s);
            bundle.putString("rit_scene", this.E);
            bundle.putBoolean("has_show_skip_btn", this.x.get());
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ah.a((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.15
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTBaseVideoActivity.this.isFinishing()) {
                            return;
                        }
                        TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.15.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ah.a((Activity) TTBaseVideoActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        int i = message.what;
        if (i == 300) {
            this.n.q();
            this.n.k();
            a(false);
            if (A()) {
                f(10000);
                return;
            }
            return;
        }
        if (i == 400) {
            this.n.k();
            a(false);
            return;
        }
        if (i == 500) {
            if (!i.a(this.f)) {
                this.l.c(false);
            }
            SSWebView sSWebViewC = this.p.c();
            if (sSWebViewC != null) {
                sSWebViewC.onResume();
                sSWebViewC.resumeTimers();
            }
            if (this.p.c() != null) {
                this.p.a(1.0f);
                this.j.a(1.0f);
            }
            if (!A() && this.n.a() && this.y.get()) {
                this.n.j();
                return;
            }
            return;
        }
        if (i == 600) {
            H();
            return;
        }
        if (i != 800) {
            if (i == 900 && i.b(this.f)) {
                int i2 = message.arg1;
                if (i2 > 0) {
                    this.l.d(true);
                    int iB = this.q.b(i2);
                    if (iB == i2) {
                        this.l.a(String.valueOf(i2), (CharSequence) null);
                    } else if (iB > 0) {
                        this.l.a(String.valueOf(i2), String.format(y.a(this.e, "tt_skip_ad_time_text"), Integer.valueOf(iB)));
                    } else {
                        this.l.a(String.valueOf(i2), y.a(this.e, "tt_txt_skip"));
                        this.l.e(true);
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 900;
                    messageObtain.arg1 = i2 - 1;
                    this.r.sendMessageDelayed(messageObtain, 1000L);
                    this.q.c(i2);
                } else {
                    this.l.d(false);
                    H();
                    f(A() ? 10001 : Yodo1ErrorCode.YODO1_ERRORCODE_NETWORK_ERROR);
                }
                s();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("remove_loading_page_type", Integer.valueOf(message.arg1));
        if (this.f.B() != null) {
            map.put("playable_url", this.f.B().i());
        }
        com.bytedance.sdk.openadsdk.d.e.g(this, this.f, this.a, "remove_loading_page", map);
        this.r.removeMessages(800);
        this.q.g();
    }

    protected void q() {
        ai aiVar = this.r;
        if (aiVar != null) {
            aiVar.removeMessages(900);
            this.r.removeMessages(IronSourceError.ERROR_BN_LOAD_AFTER_INIT_FAILED);
        }
    }

    protected void r() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 900;
        messageObtain.arg1 = this.q.k();
        this.r.sendMessageDelayed(messageObtain, 1000L);
    }

    protected IListenerManager a(int i) {
        if (this.D == null) {
            this.D = com.bytedance.sdk.openadsdk.multipro.aidl.a.a.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(i));
        }
        return this.D;
    }

    @Override // com.bytedance.sdk.openadsdk.h.f
    public void b(int i) {
        if (i > 0) {
            if (this.J > 0) {
                this.J = i;
            } else {
                q.b("onVolumeChanged", "onVolumeChanged >>>> 变为非静音状态通知 h5");
                this.p.d(false);
                this.J = i;
            }
        } else if (this.J > 0) {
            q.b("onVolumeChanged", "onVolumeChanged >>>> 变为静音状态通知 h5");
            this.p.d(true);
            this.J = i;
        } else {
            this.J = i;
        }
        if (!i.c(this.f) || this.w.get()) {
            if (i.b(this.f) || i.c(this.f)) {
                if (this.F.c()) {
                    q.b("TTBaseVideoActivity", "onVolumeChanged by SDK mIsMute=" + this.s + " mVolume=" + this.J + " mLastVolume=" + this.F.b());
                    if (this.J == 0) {
                        this.l.b(true);
                        this.n.c(true);
                        return;
                    } else {
                        this.l.b(false);
                        this.n.c(false);
                        return;
                    }
                }
                this.F.b(-1);
                q.b("TTBaseVideoActivity", "onVolumeChanged by User mIsMute=" + this.s + " mVolume=" + this.J + " mLastVolume=" + this.F.b());
                if (this.R) {
                    if (this.J == 0) {
                        this.s = true;
                        this.l.b(true);
                        this.n.c(true);
                    } else {
                        this.s = false;
                        this.l.b(false);
                        this.n.c(false);
                    }
                }
            }
        }
    }

    protected float[] c(int i) {
        float fJ = J();
        float fK = K();
        if ((this.U == 1) != (fJ > fK)) {
            float f = fJ + fK;
            fK = f - fK;
            fJ = f - fK;
        }
        if (this.U == 1) {
            fJ -= i;
        } else {
            fK -= i;
        }
        return new float[]{fK, fJ};
    }

    private float J() {
        return ah.c(this.e, ah.h(this.e));
    }

    private float K() {
        return ah.c(this.e, ah.i(this.e));
    }

    protected void t() {
        if (B() && !this.Q) {
            this.Q = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    if (TTBaseVideoActivity.this.f == null) {
                        return;
                    }
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    tTBaseVideoActivity.a(tTBaseVideoActivity.u());
                }
            });
        }
    }

    public float[] u() {
        float[] fArr = {getWindow().getDecorView().getWidth() - (getWindow().getDecorView().getPaddingLeft() * 2), getWindow().getDecorView().getHeight() - (getWindow().getDecorView().getPaddingTop() * 2)};
        fArr[0] = ah.c(this, fArr[0]);
        fArr[1] = ah.c(this, fArr[1]);
        if (fArr[0] >= 10.0f && fArr[1] >= 10.0f) {
            return fArr;
        }
        q.b("TTBaseVideoActivity", "get root view size error, so run backup");
        return c(this.v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float[] fArr) {
        this.m.a(this.f, new AdSlot.Builder().setCodeId(String.valueOf(ag.d(this.f.S()))).setExpressViewAcceptedSize(fArr[0], fArr[1]).build(), this.a);
        this.m.a(new com.bytedance.sdk.openadsdk.core.nativeexpress.g() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public void a(boolean z) {
                if (TTBaseVideoActivity.this.s != z) {
                    TTBaseVideoActivity.this.l.c();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public void a() {
                TTBaseVideoActivity.this.l.b();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public void b() {
                if (TTBaseVideoActivity.this.j == null || TTBaseVideoActivity.this.j.j() == null) {
                    return;
                }
                TTBaseVideoActivity.this.j.j().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public void a(int i) {
                if (i != 1) {
                    if (i == 2) {
                        TTBaseVideoActivity.this.n.w();
                        return;
                    }
                    if (i == 3) {
                        TTBaseVideoActivity.this.n.a(TTBaseVideoActivity.this.w.get() || TTBaseVideoActivity.this.z.get(), TTBaseVideoActivity.this);
                        return;
                    } else if (i == 4) {
                        TTBaseVideoActivity.this.n.i();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                if (TTBaseVideoActivity.this.n.a() || TTBaseVideoActivity.this.n.b()) {
                    return;
                }
                TTBaseVideoActivity.this.a(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public long c() {
                return TTBaseVideoActivity.this.n.d();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public int d() {
                if (TTBaseVideoActivity.this.m.c()) {
                    return 4;
                }
                if (TTBaseVideoActivity.this.m.d()) {
                    return 5;
                }
                if (TTBaseVideoActivity.this.n.c()) {
                    return 1;
                }
                if (TTBaseVideoActivity.this.n.a()) {
                    return 2;
                }
                if (TTBaseVideoActivity.this.n.b()) {
                }
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
            public void e() {
                TTBaseVideoActivity.this.y();
            }
        });
        this.m.a(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str, int i) {
                TTBaseVideoActivity.this.p.a(true);
                TTBaseVideoActivity.this.p.b();
                q.b("TTBaseVideoActivity", "onRenderFail、、、code:" + i);
                TTBaseVideoActivity.this.m.e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TTBaseVideoActivity.this.a(false);
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (i.b(TTBaseVideoActivity.this.f)) {
                    return;
                }
                if (TTBaseVideoActivity.this.m.h()) {
                    TTBaseVideoActivity.this.b(true);
                }
                TTBaseVideoActivity.this.d(8);
                TTBaseVideoActivity.this.p.a(true);
                TTBaseVideoActivity.this.p.b();
                if (TTBaseVideoActivity.this.m.h()) {
                    TTBaseVideoActivity.this.m.b().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    if (TTBaseVideoActivity.this.L != null) {
                        TTBaseVideoActivity.this.L.a(TTBaseVideoActivity.this.j.h());
                    }
                } else if (TTBaseVideoActivity.this.f.B() != null && TTBaseVideoActivity.this.F()) {
                    TTBaseVideoActivity.this.M = true;
                }
                TTBaseVideoActivity.this.I();
            }
        });
        Context context = this.e;
        i iVar = this.f;
        String str = this.a;
        com.bytedance.sdk.openadsdk.core.nativeexpress.e eVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.e(context, iVar, str, ag.a(str)) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
            public void a(View view, int i, int i2, int i3, int i4) {
                super.a(view, i, i2, i3, i4);
                TTBaseVideoActivity.this.a(view, i, i2, i3, i4);
            }
        };
        if (!TextUtils.isEmpty(this.E)) {
            HashMap map = new HashMap();
            map.put("rit_scene", this.E);
            eVar.a(map);
        }
        Context context2 = this.e;
        i iVar2 = this.f;
        String str2 = this.a;
        com.bytedance.sdk.openadsdk.core.nativeexpress.d dVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.d(context2, iVar2, str2, ag.a(str2)) { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.b.a, com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
            public void a(View view, int i, int i2, int i3, int i4) {
                super.a(view, i, i2, i3, i4);
                TTBaseVideoActivity.this.a(view, i, i2, i3, i4);
            }
        };
        if (!TextUtils.isEmpty(this.E)) {
            HashMap map2 = new HashMap();
            map2.put("rit_scene", this.E);
            dVar.a(map2);
        }
        this.m.a(eVar, dVar);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.j.h().addView(this.m.a(), layoutParams);
        if (!this.m.h()) {
            b(false);
        }
        this.m.j();
    }

    protected void b(boolean z) {
        if (this.w.get()) {
            return;
        }
        if (!z) {
            this.l.c(false);
            this.l.a(false);
            this.l.d(false);
            this.j.d(8);
        } else {
            this.l.a(this.f.ag());
            if (i.b(this.f) || F()) {
                this.l.c(true);
            }
            if (F() || ((this.L instanceof com.bytedance.sdk.openadsdk.component.reward.b.b) && B())) {
                this.l.d(true);
            } else {
                this.l.d();
                this.j.d(0);
            }
        }
        if (z) {
            if (!A() && (this.T != FullRewardExpressView.c || !F())) {
                this.j.a(8);
                this.j.b(8);
                return;
            } else {
                this.j.a(0);
                this.j.b(0);
                return;
            }
        }
        this.j.a(4);
        this.j.b(8);
    }

    protected void v() {
        Message message = new Message();
        message.what = 400;
        if (A()) {
            f(10000);
        }
        ai aiVar = this.r;
        if (aiVar != null) {
            aiVar.sendMessageDelayed(message, 2000L);
        }
    }

    protected void w() {
        this.r.removeMessages(400);
    }

    protected void d(int i) {
        if (this.I == null) {
            this.I = new ProgressBar(this);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.I.setLayoutParams(layoutParams);
            this.I.setIndeterminateDrawable(getResources().getDrawable(y.d(this, "tt_video_loading_progress_bar")));
            this.j.h().addView(this.I);
        }
        this.I.setVisibility(i);
    }

    private void L() {
        this.l.a(this.f.ag());
    }

    private void M() {
        if (l()) {
            a aVar = new a(0, 0, 0, 0);
            aVar.a(System.currentTimeMillis());
            a(aVar, this.j.k(), null, true);
        }
    }

    private void a(a aVar, View view, View view2, boolean z) {
        HashMap map;
        if (TextUtils.isEmpty(this.E)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("rit_scene", this.E);
        }
        HashMap map2 = map;
        if (aVar == null || this.f == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.d.e.a(this.e, "click_other", this.f, a(aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, view, view2), this.a, z, map2);
    }

    class a {
        private int b;
        private int c;
        private int d;
        private int e;
        private long f;
        private long g;

        a(int i, int i2, int i3, int i4) {
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public void a(long j) {
            this.f = j;
        }
    }

    protected com.bytedance.sdk.openadsdk.core.e.d a(int i, int i2, int i3, int i4, long j, long j2, View view, View view2) {
        return new com.bytedance.sdk.openadsdk.core.e.d.a().d(i).c(i2).b(i3).a(i4).b(j).a(j2).b(ah.a(view)).a(ah.a(view2)).c(ah.c(view)).d(ah.c(view2)).e(1).f(-1).g(0).a();
    }

    void x() {
        if (this.h == null) {
            RewardDislikeDialog rewardDislikeDialog = new RewardDislikeDialog(this, this.f);
            this.h = rewardDislikeDialog;
            rewardDislikeDialog.setCallback(new RewardDislikeDialog.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.8
                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void c(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void a(View view) {
                    TTBaseVideoActivity.this.z.set(true);
                    if (TTBaseVideoActivity.this.n.a()) {
                        TTBaseVideoActivity.this.n.m();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void b(View view) {
                    TTBaseVideoActivity.this.z.set(false);
                    if (TTBaseVideoActivity.this.n.b()) {
                        TTBaseVideoActivity.this.n.l();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog.a
                public void a(int i, FilterWord filterWord) {
                    if (TTBaseVideoActivity.this.A.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTBaseVideoActivity.this.A.set(true);
                    TTBaseVideoActivity.this.P();
                }
            });
            ((FrameLayout) findViewById(R.id.content)).addView(this.h);
        }
        if (this.i == null) {
            this.i = new RewardDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.i);
        }
    }

    private boolean N() {
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.w.get();
        }
        return true;
    }

    protected void y() {
        if (isFinishing()) {
            return;
        }
        if (this.A.get()) {
            O();
            return;
        }
        if (this.h == null) {
            x();
        }
        this.h.a();
    }

    private void O() {
        this.i.a(c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        this.i.a(d);
    }

    protected void a(Intent intent) {
        if (intent != null) {
            this.j.b(intent.getBooleanExtra("show_download_bar", true));
            this.E = intent.getStringExtra("rit_scene");
            this.n.a(intent.getStringExtra("video_cache_url"));
            this.g = intent.getStringExtra("multi_process_meta_md5");
        }
    }

    protected void a(Bundle bundle) {
        if (bundle != null) {
            this.g = bundle.getString("multi_process_meta_md5");
            this.n.a(bundle.getString("video_cache_url"));
            this.s = bundle.getBoolean("is_mute");
            this.E = bundle.getString("rit_scene");
        }
    }
}
