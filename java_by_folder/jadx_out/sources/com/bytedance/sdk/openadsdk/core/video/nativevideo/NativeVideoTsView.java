package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.y;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class NativeVideoTsView extends FrameLayout implements c.a, f.a, ai.a {
    private ViewStub A;
    private c.b B;
    private final AtomicBoolean C;
    private boolean D;
    private AtomicBoolean E;
    protected final i a;
    protected c b;
    protected FrameLayout c;
    protected boolean d;
    protected RelativeLayout e;
    protected ImageView f;
    protected ImageView g;
    protected ImageView h;
    protected boolean i;
    protected String j;
    protected int k;
    AtomicBoolean l;
    boolean m;
    public a n;
    private final Context o;
    private ViewGroup p;
    private boolean q;
    private boolean r;
    private String s;
    private boolean t;
    private boolean u;
    private boolean v;
    private long w;
    private final ai x;
    private boolean y;
    private final String z;

    public interface a {
        void a(boolean z, long j, long j2, long j3, boolean z2);
    }

    public interface b {
        void a(View view, int i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void b(long j, int i) {
    }

    public void setDrawVideoListener(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        c cVar = this.b;
        if (cVar != null) {
            ((f) cVar).a(drawVideoListener);
        }
    }

    public void setVideoAdClickListener(b bVar) {
        c cVar = this.b;
        if (cVar != null) {
            ((f) cVar).a(bVar);
        }
    }

    public void setControllerStatusCallBack(a aVar) {
        this.n = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a(long j, int i) {
        c.b bVar = this.B;
        if (bVar != null) {
            bVar.g_();
        }
    }

    private void d() {
        a(0L, 0);
        this.B = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a(long j, long j2) {
        c.b bVar = this.B;
        if (bVar != null) {
            bVar.a(j, j2);
        }
    }

    public NativeVideoTsView(Context context, i iVar) {
        this(context, iVar, false);
    }

    public NativeVideoTsView(Context context, i iVar, String str, boolean z, boolean z2) {
        this(context, iVar, false, str, z, z2);
    }

    public NativeVideoTsView(Context context, i iVar, boolean z) {
        this(context, iVar, z, "embeded_ad", false, false);
    }

    public NativeVideoTsView(Context context, i iVar, boolean z, String str, boolean z2, boolean z3) {
        super(context);
        this.q = true;
        this.d = true;
        this.r = false;
        this.t = false;
        this.u = true;
        this.i = true;
        this.j = "embeded_ad";
        this.k = 50;
        this.v = true;
        this.l = new AtomicBoolean(false);
        this.x = new ai(this);
        this.y = false;
        this.z = Build.MODEL;
        this.m = false;
        this.C = new AtomicBoolean(false);
        this.D = true;
        this.E = new AtomicBoolean(false);
        this.j = str;
        this.o = context;
        this.a = iVar;
        this.r = z;
        setContentDescription("NativeVideoAdView");
        this.t = z2;
        this.u = z3;
        b();
        e();
    }

    protected void b() {
        i iVar = this.a;
        if (iVar == null) {
            return;
        }
        int iD = ag.d(iVar.S());
        int iC = n.h().c(iD);
        if (iC == 1) {
            this.q = t.d(this.o);
        } else if (iC == 2) {
            this.q = t.e(this.o) || t.d(this.o) || t.f(this.o);
        } else if (iC == 3) {
            this.q = false;
        } else if (iC == 4) {
            this.m = true;
        } else if (iC == 5) {
            this.q = t.d(this.o) || t.f(this.o);
        }
        if (!this.r) {
            this.d = n.h().a(iD);
        } else {
            this.d = false;
        }
        if ("splash_ad".equals(this.j)) {
            this.q = true;
            this.d = true;
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.e(this.q);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        c cVar;
        if (!this.r && (aVar = this.n) != null && (cVar = this.b) != null) {
            aVar.a(cVar.w(), this.b.s(), this.b.p(), this.b.n(), this.q);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    private View a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(y.e(this.o, "tt_native_video_layout"));
        layoutParams.gravity = 17;
        frameLayout.setVisibility(8);
        this.p = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        frameLayout2.setId(y.e(this.o, "tt_native_video_frame"));
        layoutParams2.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout.addView(frameLayout2);
        this.c = frameLayout2;
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        viewStub.setId(y.e(this.o, "tt_native_video_img_cover_viewStub"));
        viewStub.setLayoutResource(y.f(this.o, "tt_native_video_img_cover_layout"));
        viewStub.setLayoutParams(layoutParams3);
        frameLayout.addView(viewStub);
        this.A = viewStub;
        return frameLayout;
    }

    private void e() {
        addView(a(this.o));
        k();
    }

    public void g() {
        ViewStub viewStub;
        if (this.o == null || (viewStub = this.A) == null || viewStub.getParent() == null || this.a == null || this.e != null) {
            return;
        }
        this.e = (RelativeLayout) this.A.inflate();
        this.f = (ImageView) findViewById(y.e(this.o, "tt_native_video_img_id"));
        ImageView imageView = (ImageView) findViewById(y.e(this.o, "tt_native_video_play"));
        this.h = imageView;
        if (this.i) {
            ah.a((View) imageView, 0);
        }
        if (this.a.B() != null && this.a.B().g() != null) {
            com.bytedance.sdk.openadsdk.j.e.c().a(this.a.B().g(), this.f);
        }
        j();
    }

    private void j() {
        if (!(this instanceof NativeDrawVideoTsView) || this.l.get() || com.bytedance.sdk.openadsdk.core.g.b().q() == null) {
            return;
        }
        this.h.setImageBitmap(com.bytedance.sdk.openadsdk.core.g.b().q());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.h.getLayoutParams();
        int iB = (int) ah.b(getContext(), this.k);
        layoutParams.width = iB;
        layoutParams.height = iB;
        this.h.setLayoutParams(layoutParams);
        this.l.set(true);
    }

    private void k() {
        this.b = new f(this.o, this.c, this.a, this.j, !w(), this.t, this.u);
        l();
        this.p.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ((f) NativeVideoTsView.this.b).a(NativeVideoTsView.this.p.getWidth(), NativeVideoTsView.this.p.getHeight());
                NativeVideoTsView.this.p.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
        });
    }

    public void setVideoAdLoadListener(c.InterfaceC0064c interfaceC0064c) {
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(interfaceC0064c);
        }
    }

    public void setNativeVideoAdListener(c.a aVar) {
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(aVar);
        }
    }

    public boolean a(long j, boolean z, boolean z2) {
        c cVar;
        boolean zA = false;
        this.p.setVisibility(0);
        if (this.b == null) {
            this.b = new f(this.o, this.c, this.a, this.j, this.t, this.u);
            l();
        }
        this.w = j;
        if (!w()) {
            return true;
        }
        this.b.b(false);
        i iVar = this.a;
        if (iVar != null && iVar.B() != null) {
            String strH = this.s;
            if (TextUtils.isEmpty(strH)) {
                strH = this.a.B().h();
            }
            zA = this.b.a(strH, this.a.P(), this.p.getWidth(), this.p.getHeight(), null, this.a.S(), j, v());
        }
        if (((j > 0 && !z && !z2) || (j > 0 && z)) && (cVar = this.b) != null) {
            com.bytedance.sdk.openadsdk.d.e.a(this.o, this.a, this.j, "feed_continue", cVar.p(), this.b.r(), ag.a(this.a, this.b.o(), this.b.u()));
        }
        return zA;
    }

    private void l() {
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        cVar.e(this.q);
        ((f) this.b).a((f.a) this);
        this.b.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m();
    }

    private void m() {
        c cVar = this.b;
        if (cVar == null) {
            k();
        } else if ((cVar instanceof f) && !w()) {
            ((f) this.b).g();
        }
        if (this.b == null || !this.C.get()) {
            return;
        }
        this.C.set(false);
        b();
        if (h()) {
            ah.a((View) this.e, 8);
            ImageView imageView = this.g;
            if (imageView != null) {
                ah.a((View) imageView, 8);
            }
            i iVar = this.a;
            if (iVar != null && iVar.B() != null) {
                String strH = this.s;
                if (TextUtils.isEmpty(strH)) {
                    strH = this.a.B().h();
                }
                this.b.a(strH, this.a.P(), this.p.getWidth(), this.p.getHeight(), null, this.a.S(), 0L, v());
            }
            this.b.d(false);
            return;
        }
        if (this.b.w()) {
            q.b("NativeVideoAdView", "attachTask-mNativeVideoController.isPlayComplete()=" + this.b.w());
            b(true);
            return;
        }
        q.c("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
        g();
        ah.a((View) this.e, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        n();
    }

    private void n() {
        this.n = null;
        i();
        o();
    }

    private void o() {
        if (!this.C.get()) {
            this.C.set(true);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(true);
            }
        }
        this.E.set(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            o();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what != 1) {
            return;
        }
        p();
    }

    private void p() {
        c(x.a(this, 50, 5));
        this.x.sendEmptyMessageDelayed(1, 500L);
    }

    private boolean q() {
        if (w()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    private void r() {
        if (w()) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) false);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_from_detail_page", (Boolean) false);
    }

    private void c(boolean z) {
        if (this.a == null || this.b == null) {
            return;
        }
        boolean zQ = q();
        r();
        if (zQ && this.b.w()) {
            q.b("NativeVideoAdView", "changeVideoStatus---isFromDetailPage()=" + zQ + "，mNativeVideoController.isPlayComplete()=" + this.b.w());
            b(true);
            d();
            return;
        }
        if (z && !this.b.w() && !this.b.t()) {
            if (this.b.u() != null && this.b.u().i()) {
                if (this.q) {
                    if ("ALP-AL00".equals(this.z)) {
                        this.b.k();
                    } else {
                        ((f) this.b).g(zQ);
                    }
                    c.b bVar = this.B;
                    if (bVar != null) {
                        bVar.f_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.q && this.b.u() == null) {
                if (!this.C.get()) {
                    this.C.set(true);
                }
                this.E.set(false);
                m();
                return;
            }
            return;
        }
        if (this.b.u() == null || !this.b.u().g()) {
            return;
        }
        this.b.i();
        c.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.e_();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        super.onWindowFocusChanged(z);
        s();
        if (q() && (cVar4 = this.b) != null && cVar4.w()) {
            r();
            ah.a((View) this.e, 8);
            b(true);
            d();
            return;
        }
        b();
        if (w() || !h() || (cVar2 = this.b) == null || cVar2.t()) {
            if (h()) {
                return;
            }
            if (!z && (cVar = this.b) != null && cVar.u() != null && this.b.u().g()) {
                this.x.removeMessages(1);
                c(false);
                return;
            } else {
                if (z) {
                    this.x.obtainMessage(1).sendToTarget();
                    return;
                }
                return;
            }
        }
        if (this.x != null) {
            if (z && (cVar3 = this.b) != null && !cVar3.w()) {
                this.x.obtainMessage(1).sendToTarget();
            } else {
                this.x.removeMessages(1);
                c(false);
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        c cVar;
        i iVar;
        c cVar2;
        c cVar3;
        super.onWindowVisibilityChanged(i);
        s();
        if (this.D) {
            this.D = i == 0;
        }
        if (q() && (cVar3 = this.b) != null && cVar3.w()) {
            r();
            ah.a((View) this.e, 8);
            b(true);
            d();
            return;
        }
        b();
        if (w() || !h() || (cVar = this.b) == null || cVar.t() || (iVar = this.a) == null) {
            return;
        }
        if (this.v) {
            if (iVar.B() != null) {
                String strH = this.s;
                if (TextUtils.isEmpty(strH)) {
                    strH = this.a.B().h();
                }
                this.b.a(strH, this.a.P(), this.p.getWidth(), this.p.getHeight(), null, this.a.S(), this.w, v());
            }
            this.v = false;
            ah.a((View) this.e, 8);
        }
        if (i != 0 || this.x == null || (cVar2 = this.b) == null || cVar2.w()) {
            return;
        }
        this.x.obtainMessage(1).sendToTarget();
    }

    private void s() {
        if (this.b == null || w() || !com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", false)) {
            return;
        }
        boolean zA = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", false);
        long jA = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_current_play_position", 0L);
        long jA2 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_total_play_duration", this.b.p());
        long jA3 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_duration", this.b.s());
        this.b.d(zA);
        this.b.a(jA);
        this.b.b(jA2);
        this.b.c(jA3);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) false);
        q.e("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + zA + ",position=" + jA + ",totalPlayDuration=" + jA2 + ",duration=" + jA3);
    }

    public void setNativeVideoController(c cVar) {
        this.b = cVar;
    }

    public c getNativeVideoController() {
        return this.b;
    }

    public boolean h() {
        return this.q;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.y) {
            return;
        }
        int iC = n.h().c(ag.d(this.a.S()));
        if (z && iC != 4 && (!t.e(this.o) ? !(!t.f(this.o) ? t.d(this.o) : t() || u()) : !t())) {
            z = false;
        }
        this.q = z;
        c cVar = this.b;
        if (cVar != null) {
            cVar.e(z);
        }
        if (!this.q) {
            g();
            RelativeLayout relativeLayout = this.e;
            if (relativeLayout != null) {
                ah.a((View) relativeLayout, 0);
                i iVar = this.a;
                if (iVar != null && iVar.B() != null) {
                    com.bytedance.sdk.openadsdk.j.e.c().a(this.a.B().g(), this.f);
                }
            }
        } else {
            ah.a((View) this.e, 8);
        }
        this.y = true;
    }

    private boolean t() {
        return 2 == n.h().c(ag.d(this.a.S()));
    }

    private boolean u() {
        return 5 == n.h().c(ag.d(this.a.S()));
    }

    private boolean v() {
        return this.d;
    }

    public void setIsQuiet(boolean z) {
        this.d = z;
        c cVar = this.b;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    private boolean w() {
        return this.r;
    }

    public void setVideoAdInteractionListener(c.b bVar) {
        this.B = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.f.a
    public void f() {
        c.b bVar = this.B;
        if (bVar != null) {
            bVar.d_();
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.f.a
    public void a(int i) {
        b();
    }

    protected void c() {
        if (t.c(n.a()) == 0) {
            return;
        }
        if (this.b.u() != null) {
            if (this.b.u().g()) {
                c(false);
                ai aiVar = this.x;
                if (aiVar != null) {
                    aiVar.removeMessages(1);
                }
                a(true);
                return;
            }
            if (this.b.u().i()) {
                this.q = true;
                c(true);
                b();
                ai aiVar2 = this.x;
                if (aiVar2 != null) {
                    aiVar2.sendEmptyMessageDelayed(1, 500L);
                }
                a(false);
                return;
            }
        }
        if (h() || this.E.get()) {
            return;
        }
        this.E.set(true);
        x();
        i iVar = this.a;
        if (iVar != null && iVar.B() != null) {
            String strH = this.s;
            if (TextUtils.isEmpty(strH)) {
                strH = this.a.B().h();
            }
            this.b.a(strH, this.a.P(), this.p.getWidth(), this.p.getHeight(), null, this.a.S(), this.w, v());
        }
        ai aiVar3 = this.x;
        if (aiVar3 != null) {
            aiVar3.sendEmptyMessageDelayed(1, 500L);
        }
        a(false);
    }

    protected void a(boolean z) {
        if (this.g == null) {
            this.g = new ImageView(getContext());
            if (com.bytedance.sdk.openadsdk.core.g.b().q() != null) {
                this.g.setImageBitmap(com.bytedance.sdk.openadsdk.core.g.b().q());
            } else {
                this.g.setImageResource(y.d(n.a(), "tt_new_play_video"));
            }
            this.g.setScaleType(ImageView.ScaleType.FIT_XY);
            int iB = (int) ah.b(getContext(), this.k);
            int iB2 = (int) ah.b(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, iB);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iB2;
            layoutParams.bottomMargin = iB2;
            this.p.addView(this.g, layoutParams);
        }
        if (z) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
    }

    public void b(boolean z) {
        c cVar = this.b;
        if (cVar != null) {
            cVar.d(z);
            h hVarV = this.b.v();
            if (hVarV != null) {
                hVarV.w();
                View viewS = hVarV.s();
                if (viewS != null) {
                    if (viewS.getParent() != null) {
                        ((ViewGroup) viewS.getParent()).removeView(viewS);
                    }
                    viewS.setVisibility(0);
                    addView(viewS);
                    hVarV.a(this.a, new WeakReference<>(this.o), false);
                }
            }
        }
    }

    public void i() {
        h hVarV;
        c cVar = this.b;
        if (cVar == null || (hVarV = cVar.v()) == null) {
            return;
        }
        hVarV.e();
        View viewS = hVarV.s();
        if (viewS != null) {
            viewS.setVisibility(8);
            if (viewS.getParent() != null) {
                ((ViewGroup) viewS.getParent()).removeView(viewS);
            }
        }
    }

    private void x() {
        ah.e(this.g);
        ah.e(this.e);
    }

    public void setVideoCacheUrl(String str) {
        this.s = str;
    }
}
