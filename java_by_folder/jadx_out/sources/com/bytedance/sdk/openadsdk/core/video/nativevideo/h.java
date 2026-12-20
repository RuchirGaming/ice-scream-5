package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.renderview.SSRenderSurfaceView;
import com.bytedance.sdk.openadsdk.core.video.renderview.SSRenderTextureView;
import com.bytedance.sdk.openadsdk.core.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.y;
import java.lang.ref.WeakReference;
import java.util.EnumSet;

/* JADX INFO: compiled from: NativeVideoLayout.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class h implements b, com.bytedance.sdk.openadsdk.core.video.renderview.a, com.bytedance.sdk.openadsdk.core.widget.d.a, com.bytedance.sdk.openadsdk.core.widget.e.b, ai.a {
    com.bytedance.sdk.openadsdk.core.widget.e A;
    d B;
    boolean C;
    com.a.a.a.a.a.c D;
    c E;
    com.bytedance.sdk.openadsdk.core.b.a F;
    com.bytedance.sdk.openadsdk.core.b.a G;
    TTDrawFeedAd.DrawVideoListener H;
    boolean I;
    private View J;
    private TextView K;
    private TextView L;
    private NativeVideoTsView.b M;
    private final String N;
    View a;
    com.bytedance.sdk.openadsdk.core.video.renderview.b b;
    ImageView c;
    View d;
    View e;
    ImageView f;
    ViewStub g;
    View h;
    ImageView i;
    View j;
    RoundImageView k;
    TextView l;
    TextView m;
    TextView n;
    ProgressBar o;
    ViewStub p;
    int q;
    int r;
    int s;
    int t;
    boolean u;
    boolean v;
    int w;
    EnumSet<b.a> x;
    i y;
    Context z;

    public void a(long j) {
    }

    public void a(long j, long j2) {
    }

    public void a(Message message) {
    }

    public void a(View view, boolean z) {
    }

    public void a(ViewGroup viewGroup) {
    }

    public void a(String str) {
    }

    public void a(boolean z) {
    }

    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    public void b(ViewGroup viewGroup) {
    }

    public void b(boolean z) {
    }

    public boolean b(int i) {
        return false;
    }

    public void c() {
    }

    public boolean h() {
        return false;
    }

    public void l() {
    }

    public h(Context context, View view, boolean z, EnumSet<b.a> enumSet, i iVar, c cVar, boolean z2) {
        this.u = true;
        this.C = true;
        this.I = true;
        this.N = Build.MODEL;
        if (this instanceof g) {
            return;
        }
        this.z = n.a().getApplicationContext();
        c(z2);
        this.a = view;
        this.u = z;
        this.x = enumSet == null ? EnumSet.noneOf(b.a.class) : enumSet;
        this.E = cVar;
        this.y = iVar;
        c(8);
        a(context, this.a);
        a();
        n();
    }

    public h(Context context, View view, boolean z, EnumSet<b.a> enumSet, i iVar, c cVar) {
        this(context, view, z, enumSet, iVar, cVar, true);
    }

    void n() {
        String str;
        int i;
        com.bytedance.sdk.openadsdk.core.b.a aVar;
        String str2 = this.C ? "embeded_ad" : "embeded_ad_landingpage";
        if (ag.b(this.y)) {
            str = this.C ? "draw_ad" : "draw_ad_landingpage";
            i = 6;
        } else if (ag.d(this.y)) {
            str = "rewarded_video";
            i = 7;
        } else if (ag.e(this.y)) {
            str = "fullscreen_interstitial_ad";
            i = 5;
        } else {
            str = str2;
            i = 1;
        }
        if (this.y.D() == 4) {
            this.D = com.a.a.a.a.a.d.a(this.z, this.y, str);
        }
        z();
        com.bytedance.sdk.openadsdk.core.b.a aVar2 = new com.bytedance.sdk.openadsdk.core.b.a(this.z, this.y, str, i);
        this.F = aVar2;
        aVar2.b(true);
        if (this.C) {
            this.F.a(true);
        } else {
            this.F.a(false);
            this.F.c(true);
        }
        this.F.a(this.E);
        this.F.d(true);
        com.a.a.a.a.a.c cVar = this.D;
        if (cVar != null && (aVar = this.F) != null) {
            aVar.a(cVar);
        }
        if (y()) {
            com.bytedance.sdk.openadsdk.core.b.a aVar3 = new com.bytedance.sdk.openadsdk.core.b.a(this.z, this.y, str, i) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.1
                @Override // com.bytedance.sdk.openadsdk.core.b.a
                public boolean b() {
                    boolean zA = h.this.A != null ? h.this.A.a() : false;
                    StringBuilder sb = new StringBuilder();
                    sb.append("isVisible=");
                    sb.append(zA);
                    sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
                    sb.append(h.this.c.getVisibility() == 0);
                    q.c("ClickCreativeListener", sb.toString());
                    return zA || h.this.c.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.b.a
                public boolean c() {
                    return (h.this.h != null && h.this.h.getVisibility() == 0) || (h.this.j != null && h.this.j.getVisibility() == 0) || ((h.this.k != null && h.this.k.getVisibility() == 0) || (h.this.l != null && h.this.l.getVisibility() == 0));
                }
            };
            this.G = aVar3;
            aVar3.a(new com.bytedance.sdk.openadsdk.core.b.b.a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.2
                @Override // com.bytedance.sdk.openadsdk.core.b.b.a
                public void a(View view, int i2) {
                    if (h.this.M != null) {
                        h.this.M.a(view, i2);
                    }
                }
            });
            this.G.b(true);
            if (this.C) {
                this.G.a(true);
            } else {
                this.G.a(false);
            }
            this.G.a(this.E);
            this.G.d(true);
            com.a.a.a.a.a.c cVar2 = this.D;
            if (cVar2 != null) {
                this.G.a(cVar2);
            }
            View view = this.a;
            if (view != null) {
                view.setOnClickListener(this.G);
                this.a.setOnTouchListener(this.G);
            }
        }
    }

    private boolean y() {
        return i.e(this.y) && this.y.z() == null && this.y.h() == 1;
    }

    public void a(NativeVideoTsView.b bVar) {
        this.M = bVar;
    }

    private void z() {
        if (this.z == null || this.a == null) {
            return;
        }
        View view = new View(this.z) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.3
            private void a() {
            }

            private void b() {
            }

            @Override // android.view.View
            public void onFinishTemporaryDetach() {
                super.onFinishTemporaryDetach();
                a();
            }

            @Override // android.view.View
            protected void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                b();
            }

            @Override // android.view.View
            public void onStartTemporaryDetach() {
                super.onStartTemporaryDetach();
                b();
            }
        };
        View view2 = this.a;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).addView(view, 0, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    public com.bytedance.sdk.openadsdk.core.video.renderview.b o() {
        return this.b;
    }

    private boolean A() {
        return "C8817D".equals(this.N) || "M5".equals(this.N) || "R7t".equals(this.N);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void a(Context context, View view) {
        View view2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = ag.a(context);
        if (strA == null) {
            strA = "0";
        }
        boolean z = Build.VERSION.SDK_INT != 20 || Integer.valueOf(strA).intValue() >= 1572864;
        if (!A() && z && com.bytedance.sdk.openadsdk.core.g.b().p() && Build.VERSION.SDK_INT >= 14) {
            SSRenderTextureView sSRenderTextureView = new SSRenderTextureView(this.z);
            q.b("NewLiveViewLayout", "use TextureView......");
            view2 = sSRenderTextureView;
        } else {
            SSRenderSurfaceView sSRenderSurfaceView = new SSRenderSurfaceView(this.z);
            q.b("NewLiveViewLayout", "use SurfaceView......");
            view2 = sSRenderSurfaceView;
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(view2, 0, layoutParams);
        }
        ah.a(view2, 8);
        this.b = (com.bytedance.sdk.openadsdk.core.video.renderview.b) view2;
        this.c = (ImageView) view.findViewById(y.e(context, "tt_video_play"));
        this.o = (ProgressBar) view.findViewById(y.e(context, "tt_video_progress"));
        this.d = view.findViewById(y.e(context, "tt_video_loading_retry_layout"));
        this.e = view.findViewById(y.e(context, "tt_video_loading_progress"));
        this.f = (ImageView) view.findViewById(y.e(context, "tt_video_loading_cover_image"));
        this.g = (ViewStub) view.findViewById(y.e(context, "tt_video_ad_cover"));
        this.p = (ViewStub) view.findViewById(y.e(context, "tt_video_draw_layout_viewStub"));
        q.b("useTime", "NativeVideoLayout**findViews use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    void a(View view, Context context) {
        ViewStub viewStub;
        if (view == null || context == null || (viewStub = this.g) == null || viewStub.getParent() == null || this.h != null) {
            return;
        }
        this.h = this.g.inflate();
        this.i = (ImageView) view.findViewById(y.e(context, "tt_video_ad_finish_cover_image"));
        this.j = view.findViewById(y.e(context, "tt_video_ad_cover_center_layout"));
        this.k = (RoundImageView) view.findViewById(y.e(context, "tt_video_ad_logo_image"));
        this.l = (TextView) view.findViewById(y.e(context, "tt_video_btn_ad_image_tv"));
        this.m = (TextView) view.findViewById(y.e(context, "tt_video_ad_name"));
        this.n = (TextView) view.findViewById(y.e(context, "tt_video_ad_button"));
    }

    private void b(View view, Context context) {
        ViewStub viewStub;
        if (view == null || context == null || (viewStub = this.p) == null || viewStub.getParent() == null || this.J != null) {
            return;
        }
        this.p.inflate();
        this.J = view.findViewById(y.e(context, "tt_video_ad_cover_center_layout_draw"));
        this.K = (TextView) view.findViewById(y.e(context, "tt_video_ad_button_draw"));
        this.L = (TextView) view.findViewById(y.e(context, "tt_video_ad_replay"));
    }

    void p() {
        if (this.B == null || this.A != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.widget.e eVar = new com.bytedance.sdk.openadsdk.core.widget.e();
        this.A = eVar;
        eVar.a(this.z, this.a);
        this.A.a(this.B, this);
        q.b("useTime", "mVideoTrafficTipLayout use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public boolean a(int i, o oVar, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        return eVar == null || eVar.a(i, oVar, z);
    }

    public void q() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        if (eVar != null) {
            eVar.a(false);
        }
    }

    public void a(a aVar) {
        if (aVar instanceof d) {
            this.B = (d) aVar;
            p();
        }
    }

    boolean r() {
        if (this.B != null) {
            return true;
        }
        q.e("NewLiveViewLayout", "callback is null");
        return false;
    }

    void a() {
        this.b.a(this);
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (h.this.r()) {
                    if (h.this.n == null || h.this.n.getVisibility() != 0) {
                        h.this.B.a(h.this, view);
                    }
                }
            }
        });
    }

    public void d(int i) {
        ah.a(this.a, 0);
        com.bytedance.sdk.openadsdk.core.video.renderview.b bVar = this.b;
        if (bVar != null) {
            bVar.setVisibility(i);
        }
    }

    public void c(boolean z) {
        this.C = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.b.a aVar = this.F;
            if (aVar != null) {
                aVar.a(true);
            }
            com.bytedance.sdk.openadsdk.core.b.a aVar2 = this.G;
            if (aVar2 != null) {
                aVar2.a(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar3 = this.F;
        if (aVar3 != null) {
            aVar3.a(false);
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar4 = this.G;
        if (aVar4 != null) {
            aVar4.a(false);
        }
    }

    public void a(int i, int i2) {
        if (i == -1) {
            i = ah.c(this.z);
        }
        if (i <= 0) {
            return;
        }
        this.q = i;
        if (i() || h() || this.x.contains(b.a.fixedSize)) {
            this.r = i2;
        } else {
            this.r = e(i);
        }
        b(this.q, this.r);
    }

    public void b(boolean z, boolean z2) {
        ImageView imageView = this.c;
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(y.d(this.z, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageResource(y.d(this.z, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void b(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.a.setLayoutParams(layoutParams);
    }

    private int e(int i) {
        if (this.s <= 0 || this.t <= 0) {
            return 0;
        }
        int dimensionPixelSize = this.z.getResources().getDimensionPixelSize(y.h(this.z, "tt_video_container_maxheight"));
        int dimensionPixelSize2 = this.z.getResources().getDimensionPixelSize(y.h(this.z, "tt_video_container_minheight"));
        int i2 = (int) (this.t * ((i * 1.0f) / this.s));
        if (i2 > dimensionPixelSize) {
            return dimensionPixelSize;
        }
        return i2 < dimensionPixelSize2 ? dimensionPixelSize2 : i2;
    }

    public void c(int i, int i2) {
        this.s = i;
        this.t = i2;
    }

    public void a(int i) {
        q.c("Progress", "setSeekProgress-percent=" + i);
        ah.a((View) this.o, 0);
        this.o.setProgress(i);
    }

    public void c(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.a.getParent() != null) {
            ((ViewGroup) this.a.getParent()).removeView(this.a);
        }
        viewGroup.addView(this.a);
        c(0);
    }

    public View s() {
        return this.a;
    }

    public void d() {
        i iVar;
        ah.f(this.d);
        ah.f(this.e);
        if (this.f != null && (iVar = this.y) != null && iVar.B() != null && this.y.B().g() != null) {
            ah.f(this.f);
            com.bytedance.sdk.openadsdk.j.e.c().a(this.y.B().g(), this.f);
        }
        if (this.c.getVisibility() == 0) {
            ah.a((View) this.c, 8);
        }
    }

    public void t() {
        ah.f(this.d);
        ah.f(this.e);
        if (this.c.getVisibility() == 0) {
            ah.a((View) this.c, 8);
        }
    }

    public void e() {
        a(false, this.u);
        v();
    }

    public void u() {
        ah.a(this.a, 0);
        com.bytedance.sdk.openadsdk.core.video.renderview.b bVar = this.b;
        if (bVar != null) {
            View view = bVar.getView();
            if (view instanceof TextureView) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int iIndexOfChild = viewGroup.indexOfChild(view);
                    viewGroup.removeView(view);
                    viewGroup.addView(view, iIndexOfChild);
                }
            }
            ah.a(view, 8);
            ah.a(view, 0);
        }
    }

    void v() {
        ah.a(this.h, 8);
        ah.a((View) this.i, 8);
        ah.a(this.j, 8);
        ah.a((View) this.k, 8);
        ah.a((View) this.l, 8);
        ah.a((View) this.m, 8);
        ah.a((View) this.n, 8);
    }

    private void f(int i) {
        ah.a(this.j, i);
        ah.a(this.J, i);
    }

    public void d(boolean z) {
        this.I = z;
    }

    public void a(i iVar, WeakReference<Context> weakReference, boolean z) {
        i iVar2;
        String strN;
        i iVar3;
        i iVar4;
        if (iVar == null) {
            return;
        }
        a(false, this.u);
        a(this.a, n.a());
        View view = this.h;
        if (view != null) {
            ah.a(view, 0);
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            ah.a((View) imageView, 0);
        }
        if (ag.b(this.y)) {
            b(this.a, n.a());
            ah.a(this.j, 8);
            ah.a((View) this.i, 0);
            ah.a(this.J, 0);
            ah.a((View) this.K, 0);
            ah.a((View) this.L, 0);
            if (this.L != null && t.c(n.a()) == 0) {
                ah.a((View) this.L, 8);
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        if (h.this.E != null) {
                            ((a) h.this.E).h();
                            if (h.this.H != null) {
                                h.this.H.onClickRetry();
                            }
                        }
                    }
                });
            }
            if (this.i != null && (iVar4 = this.y) != null && iVar4.B() != null && this.y.B().g() != null) {
                com.bytedance.sdk.openadsdk.core.video.e.b.a((long) this.y.B().e(), this.y.B().h(), new com.bytedance.sdk.openadsdk.core.video.e.b.InterfaceC0063b() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.6
                    @Override // com.bytedance.sdk.openadsdk.core.video.e.b.InterfaceC0063b
                    public void a(Bitmap bitmap) {
                        if (bitmap != null) {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) h.this.i.getLayoutParams();
                            if (bitmap.getWidth() > bitmap.getHeight()) {
                                float height = (bitmap.getHeight() * ah.c(n.a())) / bitmap.getWidth();
                                layoutParams.width = ah.c(n.a());
                                layoutParams.height = (int) height;
                                layoutParams.addRule(13);
                                h.this.i.setLayoutParams(layoutParams);
                            }
                            h.this.i.setImageBitmap(bitmap);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.j.e.c().a(h.this.y.B().g(), h.this.i);
                    }
                });
            }
        } else {
            ah.a(this.j, 0);
            if (this.i != null && (iVar2 = this.y) != null && iVar2.B() != null && this.y.B().g() != null) {
                com.bytedance.sdk.openadsdk.j.e.c().a(this.y.B().g(), this.i);
            }
        }
        if (!TextUtils.isEmpty(iVar.C())) {
            strN = iVar.C();
        } else if (!TextUtils.isEmpty(iVar.M())) {
            strN = iVar.M();
        } else {
            strN = !TextUtils.isEmpty(iVar.N()) ? iVar.N() : "";
        }
        if (this.k != null && (iVar3 = this.y) != null && iVar3.E() != null && this.y.E().a() != null) {
            ah.a((View) this.k, 0);
            ah.a((View) this.l, 4);
            com.bytedance.sdk.openadsdk.j.e.c().a(this.y.E().a(), this.k);
            if (y()) {
                this.k.setOnClickListener(this.G);
                this.k.setOnTouchListener(this.G);
            } else {
                this.k.setOnClickListener(this.F);
                this.k.setOnTouchListener(this.F);
            }
        } else if (!TextUtils.isEmpty(strN)) {
            ah.a((View) this.k, 4);
            ah.a((View) this.l, 0);
            TextView textView = this.l;
            if (textView != null) {
                textView.setText(strN.substring(0, 1));
                if (y()) {
                    this.l.setOnClickListener(this.G);
                    this.l.setOnTouchListener(this.G);
                } else {
                    this.l.setOnClickListener(this.F);
                    this.l.setOnTouchListener(this.F);
                }
            }
        }
        if (this.m != null && !TextUtils.isEmpty(strN)) {
            this.m.setText(strN);
        }
        ah.a((View) this.m, 0);
        ah.a((View) this.n, 0);
        String strO = iVar.O();
        if (TextUtils.isEmpty(strO)) {
            int iD = iVar.D();
            if (iD == 2 || iD == 3) {
                strO = y.a(this.z, "tt_video_mobile_go_detail");
            } else if (iD == 4) {
                strO = y.a(this.z, "tt_video_download_apk");
            } else if (iD == 5) {
                strO = y.a(this.z, "tt_video_dial_phone");
            } else {
                strO = y.a(this.z, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            textView2.setText(strO);
            this.n.setOnClickListener(this.F);
            this.n.setOnTouchListener(this.F);
        }
        TextView textView3 = this.K;
        if (textView3 != null) {
            textView3.setText(strO);
            this.K.setOnClickListener(this.F);
            this.K.setOnTouchListener(this.F);
        }
        if (this.I) {
            return;
        }
        f(4);
    }

    public void w() {
        ah.e(this.d);
        ah.e(this.e);
        ImageView imageView = this.f;
        if (imageView != null) {
            ah.e(imageView);
        }
    }

    public void f() {
        ah.e(this.d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.b.getHolder()) {
            return;
        }
        this.v = true;
        if (r()) {
            this.B.a(this, surfaceHolder);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder == this.b.getHolder() && r()) {
            this.B.a(this, surfaceHolder, i, i2, i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.b.getHolder()) {
            return;
        }
        this.v = false;
        if (r()) {
            this.B.b(this, surfaceHolder);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceTexture surfaceTexture, int i, int i2) {
        this.v = true;
        if (r()) {
            this.B.a(this, surfaceTexture);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public boolean a(SurfaceTexture surfaceTexture) {
        this.v = false;
        if (!r()) {
            return true;
        }
        this.B.b(this, surfaceTexture);
        return true;
    }

    public void g() {
        this.o.setProgress(0);
        this.o.setSecondaryProgress(0);
        c(8);
        if (x()) {
            this.b.setVisibility(8);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        c(8);
        ah.a(this.h, 8);
        ah.a((View) this.i, 8);
        ah.a(this.j, 8);
        ah.a((View) this.k, 8);
        ah.a((View) this.l, 8);
        ah.a((View) this.m, 8);
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        if (eVar != null) {
            eVar.a(true);
        }
    }

    public boolean i() {
        return this.u;
    }

    public void a(boolean z, boolean z2, boolean z3) {
        ah.a((View) this.o, 0);
        ah.a((View) this.c, (!z || this.d.getVisibility() == 0) ? 8 : 0);
    }

    public void a(boolean z, boolean z2) {
        ah.a((View) this.o, z ? 0 : 8);
        ah.a((View) this.c, 8);
    }

    public void j() {
        a(true, false);
    }

    public boolean k() {
        return this.v;
    }

    public void c(int i) {
        this.w = i;
        ah.a(this.a, i);
    }

    public boolean m() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        return eVar != null && eVar.a();
    }

    boolean x() {
        return !this.x.contains(b.a.alwayShowMediaView) || this.u;
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.H = drawVideoListener;
        com.bytedance.sdk.openadsdk.core.b.a aVar = this.F;
        if (aVar != null) {
            aVar.a(drawVideoListener);
        }
    }
}
