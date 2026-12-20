package com.bytedance.sdk.openadsdk.activity;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.component.reward.b.c;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.utils.q;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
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

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.video.c.b
    public boolean a(long j, boolean z) {
        if (this.L != null && (this.L instanceof c) && !this.M) {
            this.n.a(((c) this.L).d(), this.f, this.a, A());
        } else {
            this.n.a(this.m.b(), this.f, this.a, A());
        }
        HashMap map = new HashMap();
        map.put("dynamic_show_type", Integer.valueOf(this.m.h() ? 1 : 0));
        if (!TextUtils.isEmpty(this.E)) {
            map.put("rit_scene", this.E);
        }
        this.n.a(map);
        this.n.a(new com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, int i) {
                TTFullScreenExpressVideoActivity.this.r.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.w();
                TTFullScreenExpressVideoActivity.this.m.b(true);
                TTFullScreenExpressVideoActivity.this.F();
                if (TTFullScreenExpressVideoActivity.this.C()) {
                    TTFullScreenExpressVideoActivity.this.a(false);
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j2, int i) {
                TTFullScreenExpressVideoActivity.this.r.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.v();
                if (TTFullScreenExpressVideoActivity.this.n.a()) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.w();
                TTFullScreenExpressVideoActivity.this.n.k();
                q.e("TTFullScreenExpressVideoActivity", "onError、、、、、、、、");
                TTFullScreenExpressVideoActivity.this.m.a(true);
                if (TTFullScreenExpressVideoActivity.this.C()) {
                    TTFullScreenExpressVideoActivity.this.a(false);
                    TTFullScreenExpressVideoActivity.this.n.a(1);
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                TTFullScreenExpressVideoActivity.this.r.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.w();
                q.b("TTFullScreenExpressVideoActivity", "onTimeOut、、、、、、、、");
                if (TTFullScreenExpressVideoActivity.this.C()) {
                    TTFullScreenExpressVideoActivity.this.a(false);
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
                TTFullScreenExpressVideoActivity.this.n.a(0);
                TTFullScreenExpressVideoActivity.this.n.k();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j2, long j3) {
                if (TTFullScreenExpressVideoActivity.this.w.get()) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.r.removeMessages(300);
                if (j2 != TTFullScreenExpressVideoActivity.this.n.d()) {
                    TTFullScreenExpressVideoActivity.this.w();
                }
                if (TTFullScreenExpressVideoActivity.this.n.a()) {
                    TTFullScreenExpressVideoActivity.this.n.a(j2);
                    TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                    double dY = tTFullScreenExpressVideoActivity.n.y();
                    long j4 = j2 / 1000;
                    double d = j4;
                    Double.isNaN(d);
                    tTFullScreenExpressVideoActivity.t = (int) (dY - d);
                    int i = (int) j4;
                    if ((TTFullScreenExpressVideoActivity.this.B.get() || TTFullScreenExpressVideoActivity.this.z.get()) && TTFullScreenExpressVideoActivity.this.n.a()) {
                        TTFullScreenExpressVideoActivity.this.n.m();
                    }
                    if (TTFullScreenExpressVideoActivity.this.m.h()) {
                        TTFullScreenExpressVideoActivity.this.e(i);
                        if (TTFullScreenExpressVideoActivity.this.t >= 0) {
                            TTFullScreenExpressVideoActivity.this.l.d(true);
                            TTFullScreenExpressVideoActivity.this.l.a(String.valueOf(TTFullScreenExpressVideoActivity.this.t), (CharSequence) null);
                        }
                    }
                    if (TTFullScreenExpressVideoActivity.this.t <= 0) {
                        q.b("TTFullScreenExpressVideoActivity", "onProgressUpdate、、、、、、、、");
                        if (TTFullScreenExpressVideoActivity.this.C()) {
                            TTFullScreenExpressVideoActivity.this.a(false);
                        } else {
                            TTFullScreenExpressVideoActivity.this.finish();
                        }
                    }
                }
            }
        });
        return a(j, z, map);
    }
}
