package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.RoundFrameLayout;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class NativeExpressVideoView extends NativeExpressView implements g, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b, com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0064c {
    int a;
    boolean b;
    boolean c;
    int d;
    boolean e;
    private ExpressVideoView u;
    private com.bytedance.sdk.openadsdk.multipro.b.a v;
    private long w;
    private long x;

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public void e() {
    }

    public NativeExpressVideoView(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, AdSlot adSlot, String str) {
        super(context, iVar, adSlot, str);
        this.a = 1;
        this.b = false;
        this.c = true;
        this.e = true;
        h();
    }

    protected void h() {
        this.n = new RoundFrameLayout(this.g);
        int iD = ag.d(this.l.S());
        this.d = iD;
        b(iD);
        p();
        addView(this.n, new FrameLayout.LayoutParams(-1, -1));
        super.f();
        getWebView().setBackgroundColor(0);
    }

    private void p() {
        try {
            this.v = new com.bytedance.sdk.openadsdk.multipro.b.a();
            ExpressVideoView expressVideoView = new ExpressVideoView(this.g, this.l, this.j);
            this.u = expressVideoView;
            expressVideoView.setShouldCheckNetChange(false);
            this.u.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.1
                @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                public void a(boolean z, long j, long j2, long j3, boolean z2) {
                    NativeExpressVideoView.this.v.a = z;
                    NativeExpressVideoView.this.v.e = j;
                    NativeExpressVideoView.this.v.f = j2;
                    NativeExpressVideoView.this.v.g = j3;
                    NativeExpressVideoView.this.v.d = z2;
                }
            });
            this.u.setVideoAdLoadListener(this);
            this.u.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.j)) {
                this.u.setIsAutoPlay(this.b ? this.k.isAutoPlay() : this.c);
            } else if ("splash_ad".equals(this.j)) {
                this.u.setIsAutoPlay(true);
            } else {
                this.u.setIsAutoPlay(this.c);
            }
            if ("splash_ad".equals(this.j)) {
                this.u.setIsQuiet(true);
            } else {
                this.u.setIsQuiet(com.bytedance.sdk.openadsdk.core.n.h().a(this.d));
            }
            this.u.d();
        } catch (Exception unused) {
            this.u = null;
        }
    }

    void b(int i) {
        int iC = com.bytedance.sdk.openadsdk.core.n.h().c(i);
        if (3 == iC) {
            this.b = false;
            this.c = false;
        } else if (1 == iC) {
            this.b = false;
            this.c = t.d(this.g);
        } else if (2 == iC) {
            if (t.e(this.g) || t.d(this.g) || t.f(this.g)) {
                this.b = false;
                this.c = true;
            }
        } else if (5 == iC) {
            if (t.d(this.g) || t.f(this.g)) {
                this.b = false;
                this.c = true;
            }
        } else if (4 == iC) {
            this.b = true;
        }
        if (!this.c) {
            this.a = 3;
        }
        q.c("NativeVideoAdView", "mIsAutoPlay=" + this.c + ",status=" + iC);
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a getVideoModel() {
        return this.v;
    }

    public void setCanInterruptVideoPlay(boolean z) {
        ExpressVideoView expressVideoView = this.u;
        if (expressVideoView != null) {
            expressVideoView.setCanInterruptVideoPlay(z);
        }
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.u;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void g() {
        super.g();
        this.i.a((g) this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.j
    public void a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar != null && kVar.a()) {
            b(kVar);
        }
        super.a(kVar);
    }

    private void b(final com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c(kVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.2
                @Override // java.lang.Runnable
                public void run() {
                    NativeExpressVideoView.this.c(kVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null) {
            return;
        }
        double d = kVar.d();
        double dE = kVar.e();
        double dF = kVar.f();
        double dG = kVar.g();
        int iB = (int) ah.b(this.g, (float) d);
        int iB2 = (int) ah.b(this.g, (float) dE);
        int iB3 = (int) ah.b(this.g, (float) dF);
        int iB4 = (int) ah.b(this.g, (float) dG);
        float fB = ah.b(this.g, kVar.i());
        float fB2 = ah.b(this.g, kVar.j());
        float fB3 = ah.b(this.g, kVar.k());
        float fB4 = ah.b(this.g, kVar.l());
        q.b("ExpressView", "videoWidth:" + dF);
        q.b("ExpressView", "videoHeight:" + dG);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.n.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iB3, iB4);
        }
        layoutParams.width = iB3;
        layoutParams.height = iB4;
        layoutParams.topMargin = iB2;
        layoutParams.leftMargin = iB;
        this.n.setLayoutParams(layoutParams);
        this.n.removeAllViews();
        if (this.u != null) {
            this.n.addView(this.u);
            ((RoundFrameLayout) this.n).a(fB, fB2, fB3, fB4);
            this.u.a(0L, true, false);
            b(this.d);
            if (!t.d(this.g) && !this.c && this.e) {
                this.u.e();
            }
            setShowAdInteractionView(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public void a(boolean z) {
        q.b("NativeExpressVideoView", "onMuteVideo,mute:" + z);
        ExpressVideoView expressVideoView = this.u;
        if (expressVideoView == null || expressVideoView.getNativeVideoController() == null) {
            return;
        }
        this.u.getNativeVideoController().c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public void a() {
        q.b("NativeExpressVideoView", "onSkipVideo");
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public void a(int i) {
        q.b("NativeExpressVideoView", "onChangeVideoState,stateType:" + i);
        ExpressVideoView expressVideoView = this.u;
        if (expressVideoView == null) {
            q.e("NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (i == 1) {
            expressVideoView.a(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            this.u.setCanInterruptVideoPlay(true);
            this.u.performClick();
        } else if (i == 4) {
            expressVideoView.getNativeVideoController().m();
        } else {
            if (i != 5) {
                return;
            }
            expressVideoView.a(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.j
    public void a(int i, com.bytedance.sdk.openadsdk.core.e.g gVar) {
        if (i == -1 || gVar == null) {
            return;
        }
        if (i == 4 && this.j == "draw_ad") {
            ExpressVideoView expressVideoView = this.u;
            if (expressVideoView != null) {
                expressVideoView.performClick();
                return;
            }
            return;
        }
        super.a(i, gVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public long c() {
        return this.w;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public int d() {
        ExpressVideoView expressVideoView;
        if (this.a == 3 && (expressVideoView = this.u) != null) {
            expressVideoView.d();
        }
        ExpressVideoView expressVideoView2 = this.u;
        if (expressVideoView2 == null || !expressVideoView2.getNativeVideoController().x()) {
            return this.a;
        }
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void d_() {
        this.e = false;
        q.b("NativeExpressVideoView", "onVideoAdStartPlay");
        if (this.m != null) {
            this.m.onVideoAdStartPlay();
        }
        this.a = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void e_() {
        this.e = false;
        q.b("NativeExpressVideoView", "onVideoAdPaused");
        if (this.m != null) {
            this.m.onVideoAdPaused();
        }
        this.o = true;
        this.a = 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void f_() {
        this.e = false;
        q.b("NativeExpressVideoView", "onVideoAdContinuePlay");
        if (this.m != null) {
            this.m.onVideoAdContinuePlay();
        }
        this.o = false;
        this.a = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void a(long j, long j2) {
        this.e = false;
        if (this.m != null) {
            this.m.onProgressUpdate(j, j2);
        }
        int i = this.a;
        if (i != 5 && i != 3 && j > this.w) {
            this.a = 2;
        }
        this.w = j;
        this.x = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void g_() {
        this.e = false;
        q.b("NativeExpressVideoView", "onVideoComplete");
        if (this.m != null) {
            this.m.onVideoAdComplete();
        }
        this.a = 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0064c
    public void h_() {
        q.b("NativeExpressVideoView", "onVideoLoad");
        if (this.m != null) {
            this.m.onVideoLoad();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.InterfaceC0064c
    public void a(int i, int i2) {
        q.b("NativeExpressVideoView", "onVideoError,errorCode:" + i + ",extraCode:" + i2);
        if (this.m != null) {
            this.m.onVideoError(i, i2);
        }
        this.w = this.x;
        this.a = 4;
    }
}
