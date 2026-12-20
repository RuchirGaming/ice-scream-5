package com.bytedance.sdk.openadsdk.activity;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.multipro.b;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected boolean B() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void i() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void o() {
        if (this.f == null) {
            finish();
        } else {
            this.p.a(false);
            super.o();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void d() {
        super.d();
        if (i.b(this.f)) {
            this.p.a(true);
            this.p.b();
            a(false);
            return;
        }
        d(0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.video.c.b
    public boolean a(long j, boolean z) {
        this.n.a(this.m.b(), this.f, this.a, A());
        HashMap map = new HashMap();
        map.put("dynamic_show_type", Integer.valueOf(this.m.h() ? 1 : 0));
        if (!TextUtils.isEmpty(this.E)) {
            map.put("rit_scene", this.E);
        }
        this.n.a(map);
        this.n.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i) {
                TTRewardExpressVideoActivity.this.r.removeMessages(300);
                TTRewardExpressVideoActivity.this.w();
                TTRewardExpressVideoActivity.this.m.b(true);
                TTRewardExpressVideoActivity.this.F();
                TTRewardExpressVideoActivity.this.a(false);
                TTRewardExpressVideoActivity.this.Q = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.C();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i) {
                TTRewardExpressVideoActivity.this.r.removeMessages(300);
                if (b.b()) {
                    TTRewardExpressVideoActivity.this.b("onVideoError");
                } else if (TTRewardExpressVideoActivity.this.R != null) {
                    TTRewardExpressVideoActivity.this.R.onVideoError();
                }
                TTRewardExpressVideoActivity.this.v();
                if (TTRewardExpressVideoActivity.this.n.a()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.w();
                TTRewardExpressVideoActivity.this.n.k();
                TTRewardExpressVideoActivity.this.a(false);
                TTRewardExpressVideoActivity.this.m.a(true);
                TTRewardExpressVideoActivity.this.n.a(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                TTRewardExpressVideoActivity.this.r.removeMessages(300);
                TTRewardExpressVideoActivity.this.w();
                TTRewardExpressVideoActivity.this.a(false);
                TTRewardExpressVideoActivity.this.n.a(0);
                TTRewardExpressVideoActivity.this.n.k();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
                if (TTRewardExpressVideoActivity.this.w.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.r.removeMessages(300);
                if (j2 != TTRewardExpressVideoActivity.this.n.d()) {
                    TTRewardExpressVideoActivity.this.w();
                }
                if (TTRewardExpressVideoActivity.this.n.a()) {
                    TTRewardExpressVideoActivity.this.n.a(j2);
                    int iG = n.h().g(String.valueOf(TTRewardExpressVideoActivity.this.u));
                    boolean z2 = TTRewardExpressVideoActivity.this.m.h() && iG != -1 && iG >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    double dY = tTRewardExpressVideoActivity.n.y();
                    long j4 = j2 / 1000;
                    double d = j4;
                    Double.isNaN(d);
                    tTRewardExpressVideoActivity.t = (int) (dY - d);
                    int i = (int) j4;
                    if ((TTRewardExpressVideoActivity.this.B.get() || TTRewardExpressVideoActivity.this.z.get()) && TTRewardExpressVideoActivity.this.n.a()) {
                        TTRewardExpressVideoActivity.this.n.m();
                    }
                    if (TTRewardExpressVideoActivity.this.t >= 0) {
                        TTRewardExpressVideoActivity.this.l.a(String.valueOf(TTRewardExpressVideoActivity.this.t), (CharSequence) null);
                    }
                    TTRewardExpressVideoActivity.this.j.c(i);
                    TTRewardExpressVideoActivity.this.a(j2, j3);
                    if (TTRewardExpressVideoActivity.this.t <= 0) {
                        TTRewardExpressVideoActivity.this.a(false);
                        return;
                    }
                    if (z2 && i >= iG) {
                        TTRewardExpressVideoActivity.this.x.getAndSet(true);
                        TTRewardExpressVideoActivity.this.l.d(true);
                        TTRewardExpressVideoActivity.this.l.a(String.valueOf(TTRewardExpressVideoActivity.this.t), TTBaseVideoActivity.b);
                        TTRewardExpressVideoActivity.this.l.e(true);
                        return;
                    }
                    TTRewardExpressVideoActivity.this.l.a(String.valueOf(TTRewardExpressVideoActivity.this.t), (CharSequence) null);
                }
            }
        });
        boolean zA = a(j, z, map);
        if (zA && !z) {
            this.P = (int) (System.currentTimeMillis() / 1000);
        }
        return zA;
    }
}
