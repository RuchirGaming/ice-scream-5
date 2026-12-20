package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.widget.a;
import com.bytedance.sdk.openadsdk.l.e;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.y;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.warren.model.ReportDBAdapter;
import com.yandex.mobile.ads.video.tracking.Tracker;
import com.yodo1.mas.mediation.pangle.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static final String S = y.a(n.a(), "tt_reward_msg");
    private static final String T = y.a(n.a(), "tt_msgPlayable");
    private static final String U = y.a(n.a(), "tt_negtiveBtnBtnText");
    private static final String V = y.a(n.a(), "tt_postiveBtnText");
    private static final String W = y.a(n.a(), "tt_postiveBtnTextPlayable");
    private static TTRewardVideoAd.RewardAdInteractionListener ab;
    protected int P;
    protected int Q;
    protected TTRewardVideoAd.RewardAdInteractionListener R;
    private String X;
    private int Y;
    private String Z;
    private String aa;
    private AtomicBoolean ac = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected boolean A() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (b(bundle)) {
            n();
            o();
            d();
            a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        ab = this.R;
        super.onSaveInstanceState(bundle);
    }

    protected void b(String str) {
        a(str, false, 0, "");
    }

    protected void finalize() throws Throwable {
        super.finalize();
        ab = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final boolean z, final int i, final String str2) {
        e.b(new g("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.a(0).executeRewardVideoCallback(TTRewardVideoActivity.this.g, str, z, i, str2);
                } catch (Throwable th) {
                    q.c("TTRewardVideoActivity", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private boolean b(Bundle bundle) {
        String stringExtra;
        if (b.b()) {
            Intent intent = getIntent();
            if (intent != null && (stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA)) != null) {
                try {
                    this.f = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(stringExtra));
                } catch (Exception e) {
                    q.c("TTRewardVideoActivity", "TTRewardVideoActivity MultiGlobalInfo throw ", e);
                }
            }
        } else {
            this.f = t.a().c();
            this.R = t.a().d();
        }
        if (!b.b()) {
            t.a().g();
        }
        if (bundle != null) {
            if (this.R == null) {
                this.R = ab;
                ab = null;
            }
            try {
                this.f = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(bundle.getString("material_meta")));
                this.x.set(bundle.getBoolean("has_show_skip_btn"));
                if (this.x.get()) {
                    this.l.d(true);
                    this.l.a((String) null, b);
                    this.l.e(true);
                }
            } catch (Throwable unused) {
            }
        }
        if (this.f == null) {
            q.e("TTRewardVideoActivity", "mMaterialMeta is null , no data to display ,the TTRewardVideoActivity finished !!");
            finish();
            return false;
        }
        this.o.a(this.f, this.a);
        this.o.a();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void z() {
        View viewJ = this.j.j();
        if (viewJ != null) {
            viewJ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTRewardVideoActivity.this.p.r();
                    TTRewardVideoActivity.this.m();
                    if (i.b(TTRewardVideoActivity.this.f)) {
                        TTRewardVideoActivity.this.a(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            });
        }
        this.l.a(new com.bytedance.sdk.openadsdk.component.reward.top.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
            public void a(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.a(i.b(tTRewardVideoActivity.f), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
            public void b(View view) {
                if (TTRewardVideoActivity.this.L != null && TTRewardVideoActivity.this.L.a() != null) {
                    TTRewardVideoActivity.this.L.a().a(TTRewardVideoActivity.this.s);
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.s = !tTRewardVideoActivity.s;
                q.b("TTRewardVideoActivity", "will set is Mute " + TTRewardVideoActivity.this.s + " mLastVolume=" + TTRewardVideoActivity.this.F.b());
                TTRewardVideoActivity.this.n.c(TTRewardVideoActivity.this.s);
                if (!i.c(TTRewardVideoActivity.this.f) || TTRewardVideoActivity.this.w.get()) {
                    if (i.a(TTRewardVideoActivity.this.f)) {
                        TTRewardVideoActivity.this.F.a(TTRewardVideoActivity.this.s, true);
                    }
                    TTRewardVideoActivity.this.p.d(TTRewardVideoActivity.this.s);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.b
            public void c(View view) {
                TTRewardVideoActivity.this.y();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final boolean z, final boolean z2) {
        if (!n.h().e(String.valueOf(this.u))) {
            if (z) {
                if (!z2) {
                    if (b.b()) {
                        b("onSkippedVideo");
                    } else {
                        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
                        if (rewardAdInteractionListener != null) {
                            rewardAdInteractionListener.onSkippedVideo();
                        }
                    }
                }
                finish();
                return;
            }
            G();
            return;
        }
        if (this.ac.get()) {
            if (z) {
                if (!z2) {
                    if (b.b()) {
                        b("onSkippedVideo");
                    } else {
                        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener2 = this.R;
                        if (rewardAdInteractionListener2 != null) {
                            rewardAdInteractionListener2.onSkippedVideo();
                        }
                    }
                }
                finish();
                return;
            }
            G();
            return;
        }
        this.B.set(true);
        this.n.m();
        if (z) {
            q();
        }
        final a aVar = new a(this);
        this.C = aVar;
        if (z) {
            this.C.a(T).b(W).c(U);
        } else {
            this.C.a(S).b(V).c(U);
        }
        this.C.a(new a.InterfaceC0065a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.a.InterfaceC0065a
            public void a() {
                TTRewardVideoActivity.this.n.l();
                if (z) {
                    TTRewardVideoActivity.this.r();
                }
                aVar.dismiss();
                TTRewardVideoActivity.this.B.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.InterfaceC0065a
            public void b() {
                aVar.dismiss();
                TTRewardVideoActivity.this.B.set(false);
                TTRewardVideoActivity.this.q.d(Integer.MAX_VALUE);
                if (!z) {
                    TTRewardVideoActivity.this.G();
                    return;
                }
                TTRewardVideoActivity.this.m();
                if (!z2) {
                    if (b.b()) {
                        TTRewardVideoActivity.this.b("onSkippedVideo");
                    } else if (TTRewardVideoActivity.this.R != null) {
                        TTRewardVideoActivity.this.R.onSkippedVideo();
                    }
                }
                TTRewardVideoActivity.this.finish();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.n.k();
        this.n.a(Tracker.Events.CREATIVE_SKIP, (Map<String, Object>) null);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.E)) {
            map.put("rit_scene", this.E);
        }
        map.put("play_type", Integer.valueOf(this.n.g()));
        this.n.a("feed_break", map);
        a(true);
        if (b.b()) {
            b("onSkippedVideo");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onSkippedVideo();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void a(Intent intent) {
        super.a(intent);
        if (intent == null) {
            return;
        }
        this.X = intent.getStringExtra("reward_name");
        this.Y = intent.getIntExtra("reward_amount", 0);
        this.Z = intent.getStringExtra("media_extra");
        this.aa = intent.getStringExtra(ReportDBAdapter.ReportColumns.COLUMN_USER_ID);
    }

    public boolean a(long j, boolean z) {
        HashMap map;
        this.n.a(this.j.h(), this.f, this.a, A());
        if (TextUtils.isEmpty(this.E)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("rit_scene", this.E);
        }
        this.n.a(map);
        this.n.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i) {
                TTRewardVideoActivity.this.r.removeMessages(300);
                TTRewardVideoActivity.this.w();
                TTRewardVideoActivity.this.F();
                TTRewardVideoActivity.this.a(false);
                TTRewardVideoActivity.this.Q = (int) (System.currentTimeMillis() / 1000);
                TTRewardVideoActivity.this.C();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i) {
                TTRewardVideoActivity.this.r.removeMessages(300);
                if (b.b()) {
                    TTRewardVideoActivity.this.b("onVideoError");
                } else if (TTRewardVideoActivity.this.R != null) {
                    TTRewardVideoActivity.this.R.onVideoError();
                }
                TTRewardVideoActivity.this.v();
                if (TTRewardVideoActivity.this.n.a()) {
                    return;
                }
                TTRewardVideoActivity.this.w();
                TTRewardVideoActivity.this.n.k();
                TTRewardVideoActivity.this.C();
                TTRewardVideoActivity.this.a(false);
                TTRewardVideoActivity.this.n.a(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                TTRewardVideoActivity.this.r.removeMessages(300);
                TTRewardVideoActivity.this.w();
                TTRewardVideoActivity.this.a(false);
                TTRewardVideoActivity.this.n.a(0);
                TTRewardVideoActivity.this.n.k();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
                if (TTRewardVideoActivity.this.w.get()) {
                    return;
                }
                TTRewardVideoActivity.this.r.removeMessages(300);
                if (j2 != TTRewardVideoActivity.this.n.d()) {
                    TTRewardVideoActivity.this.w();
                }
                TTRewardVideoActivity.this.n.a(j2);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                double dY = tTRewardVideoActivity.n.y();
                long j4 = j2 / 1000;
                double d = j4;
                Double.isNaN(d);
                tTRewardVideoActivity.t = (int) (dY - d);
                if (TTRewardVideoActivity.this.t >= 0) {
                    TTRewardVideoActivity.this.l.a(String.valueOf(TTRewardVideoActivity.this.t), (CharSequence) null);
                }
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                double dY2 = tTRewardVideoActivity2.n.y();
                Double.isNaN(d);
                tTRewardVideoActivity2.t = (int) (dY2 - d);
                int i = (int) j4;
                int iG = n.h().g(String.valueOf(TTRewardVideoActivity.this.u));
                boolean z2 = iG >= 0;
                if ((TTRewardVideoActivity.this.B.get() || TTRewardVideoActivity.this.z.get()) && TTRewardVideoActivity.this.n.a()) {
                    TTRewardVideoActivity.this.n.m();
                }
                TTRewardVideoActivity.this.j.c(i);
                TTRewardVideoActivity.this.a(j2, j3);
                if (TTRewardVideoActivity.this.t > 0) {
                    TTRewardVideoActivity.this.l.d(true);
                    if (z2 && i >= iG) {
                        TTRewardVideoActivity.this.x.getAndSet(true);
                        TTRewardVideoActivity.this.l.a(String.valueOf(TTRewardVideoActivity.this.t), TTBaseVideoActivity.b);
                        TTRewardVideoActivity.this.l.e(true);
                        return;
                    }
                    TTRewardVideoActivity.this.l.a(String.valueOf(TTRewardVideoActivity.this.t), (CharSequence) null);
                    return;
                }
                TTRewardVideoActivity.this.a(false);
            }
        });
        boolean zA = a(j, z, map);
        if (zA && !z) {
            this.P = (int) (System.currentTimeMillis() / 1000);
        }
        return zA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.b
    public void a(View view, int i, int i2, int i3, int i4) {
        if (b.b()) {
            b("onAdVideoBarClick");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdVideoBarClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.b
    public void D() {
        if (b.b()) {
            b("onAdShow");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdShow();
        }
    }

    protected void C() {
        if (this.ac.get()) {
            return;
        }
        this.ac.set(true);
        if (n.h().n(String.valueOf(this.u))) {
            if (b.b()) {
                a("onRewardVerify", true, this.Y, this.X);
                return;
            }
            TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
            if (rewardAdInteractionListener != null) {
                rewardAdInteractionListener.onRewardVerify(true, this.Y, this.X);
                return;
            }
            return;
        }
        n.f().a(H(), new o.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                if (b.b()) {
                    TTRewardVideoActivity.this.a("onRewardVerify", false, 0, "");
                } else if (TTRewardVideoActivity.this.R != null) {
                    TTRewardVideoActivity.this.R.onRewardVerify(false, 0, "");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(p.b bVar) {
                int iA = bVar.c.a();
                String strB = bVar.c.b();
                if (b.b()) {
                    TTRewardVideoActivity.this.a("onRewardVerify", bVar.b, iA, strB);
                } else if (TTRewardVideoActivity.this.R != null) {
                    TTRewardVideoActivity.this.R.onRewardVerify(bVar.b, iA, strB);
                }
            }
        });
    }

    private JSONObject H() {
        JSONObject jSONObject = new JSONObject();
        int iS = (int) this.n.s();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", this.X);
            jSONObject.put("reward_amount", this.Y);
            jSONObject.put("network", com.bytedance.sdk.openadsdk.utils.t.c(this.e));
            jSONObject.put("sdk_version", BuildConfig.SDK_VERSION_NAME);
            int iY = this.f.y();
            String strB = "unKnow";
            if (iY == 2) {
                strB = ag.a();
            } else if (iY == 1) {
                strB = ag.b();
            }
            jSONObject.put("user_agent", strB);
            jSONObject.put("extra", new JSONObject(this.f.S()));
            jSONObject.put("media_extra", this.Z);
            jSONObject.put("video_duration", this.f.B().e());
            jSONObject.put("play_start_ts", this.P);
            jSONObject.put("play_end_ts", this.Q);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, iS);
            jSONObject.put(ReportDBAdapter.ReportColumns.COLUMN_USER_ID, this.aa);
            jSONObject.put("trans_id", UUID.randomUUID().toString().replace("-", ""));
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.b
    public void E() {
        if (b.b()) {
            b("onAdVideoBarClick");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdVideoBarClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.b
    public void f(int i) {
        if (i == 10000) {
            C();
        } else if (i == 10001) {
            F();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.m != null) {
            this.m.f();
        }
        I();
        if (b.b()) {
            b("recycleRes");
        }
        this.R = null;
    }

    @Override // android.app.Activity
    public void finish() {
        I();
        super.finish();
    }

    private void I() {
        if (this.H) {
            return;
        }
        this.H = true;
        if (b.b()) {
            b("onAdClose");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdClose();
        }
    }

    protected void F() {
        if (b.b()) {
            b("onVideoComplete");
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.R;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onVideoComplete();
        }
    }

    protected void a(long j, long j2) {
        int i = n.h().q(String.valueOf(this.u)).f;
        if (j2 <= 0 || (j * 100) / j2 < i) {
            return;
        }
        C();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void s() {
        int i = n.h().q(String.valueOf(this.u)).f;
        boolean z = true;
        boolean z2 = false;
        if (i.c(this.f)) {
            double dY = this.n.y();
            double d = this.t;
            Double.isNaN(d);
            if ((1.0d - (d / dY)) * 100.0d < i) {
                z = false;
            }
            z2 = z;
        } else {
            boolean z3 = (1.0f - (((float) this.q.k()) / ((float) n.h().o(String.valueOf(this.u))))) * 100.0f >= ((float) i);
            int iA = n.h().a(String.valueOf(this.u));
            if (iA == 0) {
                if (!z3 || !this.p.e().b()) {
                    z = false;
                }
                z2 = z;
            } else if (iA == 1) {
                z2 = z3;
            }
        }
        if (z2) {
            f(10000);
        }
    }
}
