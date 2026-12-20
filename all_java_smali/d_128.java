package com.fyber.inneractive.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.fyber.inneractive.mraidkit.R;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.o;
import com.fyber.inneractive.sdk.d.m;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.h.p;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.aj;
import com.fyber.inneractive.sdk.util.ak;
import com.fyber.inneractive.sdk.util.k;
import com.fyber.inneractive.sdk.util.l;
import com.fyber.inneractive.sdk.util.t;
import com.fyber.inneractive.sdk.util.u;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d extends com.fyber.inneractive.sdk.d.h<m, InneractiveAdViewEventsListener> implements com.fyber.inneractive.sdk.e.b, t.b {
    InneractiveAdViewUnitController h;
    IAmraidWebViewController i;
    com.fyber.inneractive.sdk.m.d.c j;
    ViewGroup l;
    FrameLayout m;
    private Runnable p;
    private com.fyber.inneractive.sdk.i.b v;
    private long n = 0;
    boolean k = false;
    private long o = 0;
    private int q = 0;
    private long r = 0;
    private boolean s = false;
    private boolean t = true;
    private boolean u = false;

    @Override // com.fyber.inneractive.sdk.e.b
    public final void d() {
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final void f() {
    }

    static /* synthetic */ boolean B(d dVar) {
        dVar.s = true;
        return true;
    }

    public enum b {
        BANNER_WIDTH(320),
        BANNER_HEIGHT(50),
        BANNER_TABLET_HEIGHT(90),
        BANNER_TABLET_WIDTH(728),
        RECTANGLE_HEIGHT(250),
        RECTANGLE_WIDTH(300);

        final int g;

        b(int i) {
            this.g = i;
        }
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final boolean a(com.fyber.inneractive.sdk.d.g gVar) {
        return gVar instanceof m;
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final void a(ViewGroup viewGroup) {
        if (this.a == null) {
            IAlog.d("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            return;
        }
        this.k = false;
        this.f = false;
        if (viewGroup != null) {
            this.l = viewGroup;
            this.h = (InneractiveAdViewUnitController) this.a.getSelectedUnitController();
        } else if (viewGroup == null && !this.u) {
            a();
            if (this.a.getAdContent() instanceof m) {
                this.b = (m) this.a.getAdContent();
                this.e = false;
                super.a_();
            } else {
                IAlog.d("InneractiveAdViewMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", this.a.getAdContent());
                return;
            }
        }
        IAmraidWebViewController iAmraidWebViewController = ((m) this.b).a;
        this.i = iAmraidWebViewController;
        if (iAmraidWebViewController != null) {
            if (this.j == null) {
                this.j = new com.fyber.inneractive.sdk.m.d.c() { // from class: com.fyber.inneractive.sdk.i.d.2
                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void a(boolean z) {
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void a(boolean z, Orientation orientation) {
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void c() {
                        IAlog.b("%sweb view callback: onExpand", IAlog.a(d.this));
                        if (d.this.c != null) {
                            ((InneractiveAdViewEventsListener) d.this.c).onAdExpanded(d.this.a);
                        }
                        IAlog.b("%sweb view callback: onExpand", IAlog.a(d.this));
                        d.this.b(true);
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void d() {
                        d.this.b(true);
                        IAlog.b("%sweb view callback: onResize", IAlog.a(d.this));
                        if (d.this.c != null) {
                            ((InneractiveAdViewEventsListener) d.this.c).onAdResized(d.this.a);
                        }
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void e() {
                        IAlog.b("%sweb view callback: onClose", IAlog.a(d.this));
                        if (d.this.c != null) {
                            ((InneractiveAdViewEventsListener) d.this.c).onAdCollapsed(d.this.a);
                        }
                        d.this.s();
                        IAlog.b("%sweb view callback: onClose", IAlog.a(d.this));
                    }

                    @Override // com.fyber.inneractive.sdk.m.l
                    public final u.a a(String str, aj ajVar) {
                        String str2;
                        IAlog.b("%sweb view callback: onClicked", IAlog.a(d.this));
                        Context contextP = (d.this.l == null || d.this.l.getContext() == null) ? l.p() : d.this.l.getContext();
                        if (contextP != null && ((com.fyber.inneractive.sdk.d.h) d.this).g) {
                            com.fyber.inneractive.sdk.j.f fVarE = d.this.b != null ? ((m) d.this.b).e() : null;
                            if (fVarE != null && (str2 = fVarE.o) != null && str2.trim().length() > 0) {
                                IAlog.a(IAlog.b, "AD_CLICKED", new Object[0]);
                                d.this.b(str2);
                            }
                            if (d.this.b != null && ((m) d.this.b).h() != null && ((m) d.this.b).h().h() != null) {
                                d.a(com.fyber.inneractive.sdk.a.a.a.a.b, ((m) d.this.b).h().h().a() == UnitDisplayType.MRECT ? com.fyber.inneractive.sdk.a.a.a.b.RECTANGLE_DISPLAY : com.fyber.inneractive.sdk.a.a.a.b.BANNER_DISPLAY);
                            }
                            return d.this.a(contextP, str, ajVar);
                        }
                        return new u.a(u.c.FAILED, new Exception("No context or no native click detected"), contextP == null ? "null" : contextP.getClass().getName());
                    }

                    @Override // com.fyber.inneractive.sdk.m.l
                    public final void b() {
                        d.this.a(new WebViewRendererProcessHasGoneError());
                    }

                    @Override // com.fyber.inneractive.sdk.m.l
                    public final void a(String str, String str2) {
                        IAlog.b("%sweb view callback: onSuspiciousNoUserWebActionDetected", IAlog.a(d.this));
                        if (d.this.l == null || d.this.l.getContext() == null) {
                            return;
                        }
                        if (d.this.s) {
                            IAlog.b("%sredirect already reported for this ad", IAlog.a(d.this));
                            return;
                        }
                        p.a(d.this.l.getContext(), str, str2, d.this.b);
                        d.B(d.this);
                        IAlog.b("%sreporting auto redirect", IAlog.a(d.this));
                    }

                    @Override // com.fyber.inneractive.sdk.m.l
                    public final void b(boolean z) {
                        IAlog.b("%sweb view callback: onVisibilityChanged: %s", IAlog.a(d.this), Boolean.valueOf(z));
                        if (!z) {
                            if (d.this.v != null) {
                                d.this.v.b();
                            }
                            d.this.b(false);
                        } else if (d.this.k) {
                            if (d.this.v != null) {
                                d.this.v.c();
                            }
                            d.this.s();
                        } else {
                            d.F(d.this);
                            d.this.k = true;
                        }
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final boolean a(String str) {
                        if (d.this.l == null || d.this.l.getContext() == null) {
                            return false;
                        }
                        boolean zStartRichMediaIntent = InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(d.this.l.getContext(), str);
                        if (!zStartRichMediaIntent || d.this.c == null) {
                            return zStartRichMediaIntent;
                        }
                        d.this.k();
                        return zStartRichMediaIntent;
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void a() {
                        d.this.k();
                        d.this.l();
                    }

                    @Override // com.fyber.inneractive.sdk.m.d.c
                    public final void a(InneractiveUnitController.AdDisplayError adDisplayError) {
                        if (d.this.c != null) {
                            ((InneractiveAdViewEventsListener) d.this.c).onAdEnteredErrorState(d.this.a, adDisplayError);
                        }
                    }
                };
            }
            this.i.setListener(this.j);
            if (((m) this.b).h() != null && ((m) this.b).h().h() != null && ((m) this.b).h().h().a() != null && ((m) this.b).h().h().a().isFullscreenUnit()) {
                a aVar = new a(this.l.getContext(), 1.5f);
                this.m = aVar;
                this.i.a(aVar, new ViewGroup.LayoutParams(-1, -1));
                this.l.addView(this.m, new ViewGroup.LayoutParams(-2, -2));
            } else {
                this.m = new a(this.l.getContext(), 0.0f);
                ak akVarA = a(((m) this.b).e().g, ((m) this.b).e().h, ((m) this.b).h());
                this.i.setAdDefaultSize(akVarA.a, akVarA.b);
                com.fyber.inneractive.sdk.m.c cVarE = this.i.e();
                if (cVarE == null && l.p() != null) {
                    if (!this.u) {
                        this.u = true;
                        if (!this.i.a(l.p())) {
                            a(akVarA);
                        }
                    } else {
                        a(akVarA);
                    }
                } else {
                    ViewParent parent = cVarE.getParent();
                    if (parent != null && (parent instanceof ViewGroup)) {
                        ((ViewGroup) parent).removeView(cVarE);
                    }
                    this.i.a(this.m, new FrameLayout.LayoutParams(akVarA.a, akVarA.b, 17));
                    this.l.addView(this.m, new ViewGroup.LayoutParams(-2, -2));
                }
            }
            com.fyber.inneractive.sdk.j.f fVarE = this.b != 0 ? ((m) this.b).e() : null;
            if (fVarE != null) {
                com.fyber.inneractive.sdk.i.b bVar = new com.fyber.inneractive.sdk.i.b(fVarE, this.m, new com.fyber.inneractive.sdk.i.b.a() { // from class: com.fyber.inneractive.sdk.i.d.1
                    @Override // com.fyber.inneractive.sdk.i.b.a
                    public final void a() {
                        d.a(d.this);
                    }
                });
                this.v = bVar;
                bVar.h = false;
                bVar.d = 1;
                bVar.e = 0.0f;
                if (bVar.b.x > 0) {
                    bVar.d = Math.min(bVar.b.x, 100);
                }
                if (bVar.b.y >= -1.0f) {
                    bVar.e = bVar.b.y;
                }
                if (bVar.e >= 0.0f) {
                    IAlog.b("IAVisibilityTracker: startTrackingVisibility", new Object[0]);
                    bVar.c = 0.0f;
                    bVar.f = System.currentTimeMillis();
                    bVar.g = true;
                    bVar.d();
                }
            }
        } else {
            IAlog.d("InneractiveAdViewMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", this.b);
        }
        t tVar = t.a.a;
        if (tVar.a.contains(this)) {
            return;
        }
        tVar.a.add(this);
    }

    @Override // com.fyber.inneractive.sdk.d.h, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        r();
        a();
        this.j = null;
        t.a.a.a.remove(this);
        if (this.p != null) {
            com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.p);
        }
        super.destroy();
    }

    private void a() {
        com.fyber.inneractive.sdk.i.b bVar = this.v;
        if (bVar != null) {
            bVar.a();
        }
        if (this.i != null) {
            r();
            ((m) this.b).a();
            this.i = null;
            this.b = null;
            ViewGroup viewGroup = this.l;
            if (viewGroup != null) {
                viewGroup.removeView(this.m);
            }
        }
        this.s = false;
    }

    private int b() {
        o oVarH;
        int iIntValue;
        int i = this.q;
        if (i == -1) {
            IAlog.b("%sreturning disable value for banner refresh", IAlog.a(this));
            return 0;
        }
        if (i > 0) {
            IAlog.b("%sreturning overriden refresh interval = %d", IAlog.a(this), Integer.valueOf(this.q));
            iIntValue = this.q;
        } else {
            com.fyber.inneractive.sdk.config.u uVarH = this.a.getAdContent().h();
            if (uVarH != null && (oVarH = uVarH.h()) != null) {
                Integer numB = oVarH.b();
                IAlog.b("%sreturning refreshConfig = %d", IAlog.a(this), numB);
                if (numB != null) {
                    iIntValue = numB.intValue();
                }
            }
            IAlog.b("%sgetRefreshInterval: returning 0. Refresh is disabled", IAlog.a(this));
            return 0;
        }
        return iIntValue * 1000;
    }

    private void a(long j, boolean z) {
        IAmraidWebViewController iAmraidWebViewController;
        if (!TextUtils.isEmpty(this.a.getMediationNameString()) || j == 0 || (this.a.getSelectedUnitController() instanceof InneractiveFullscreenUnitController) || this.q == -1 || (iAmraidWebViewController = this.i) == null || iAmraidWebViewController.e() == null) {
            return;
        }
        if (!this.i.e().getIsVisible()) {
            IAlog.b("%sstartRefreshTimer called but ad is not visible", IAlog.a(this));
            return;
        }
        this.o = System.currentTimeMillis();
        this.n = z ? this.n : j;
        IAlog.b("%sstartRefreshTimer in %d msec, mRefreshInterval = %d", IAlog.a(this), Long.valueOf(j), Long.valueOf(this.n));
        if (j > 1) {
            if (this.p != null) {
                com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.p);
            }
            r();
            this.p = new Runnable() { // from class: com.fyber.inneractive.sdk.i.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.q();
                }
            };
            com.fyber.inneractive.sdk.util.m.a().postDelayed(this.p, j);
            return;
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController == null || iAmraidWebViewController.e() == null) {
            return;
        }
        IAlog.b("%srefreshing ad", IAlog.a(this));
        if (!this.i.q() || this.i.r()) {
            this.o = 0L;
            this.h.refreshAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (this.p != null) {
            this.t = z;
            r();
            this.r = this.n - (System.currentTimeMillis() - this.o);
            IAlog.b("%sPause refresh time : time remaning:%d ,refreshInterval: %d", IAlog.a(this), Long.valueOf(this.r), Long.valueOf(this.n));
        }
    }

    private void r() {
        if (this.p != null) {
            IAlog.b("%scancelling refreen runnable", IAlog.a(this));
            com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.p);
            this.p = null;
        }
    }

    public static ak a(int i, int i2, com.fyber.inneractive.sdk.config.u uVar) {
        int iA;
        int iA2;
        IAlog.b("View layout params: response width and height: %d, %d", Integer.valueOf(i), Integer.valueOf(i2));
        if (i > 0 && i2 > 0) {
            iA = l.a(i);
            iA2 = l.a(i2);
        } else {
            UnitDisplayType unitDisplayTypeA = UnitDisplayType.BANNER;
            if (uVar != null && uVar.h() != null) {
                unitDisplayTypeA = uVar.h().a();
            }
            if (unitDisplayTypeA.equals(UnitDisplayType.MRECT)) {
                iA = l.a(b.RECTANGLE_WIDTH.g);
                iA2 = l.a(b.RECTANGLE_HEIGHT.g);
            } else if (k.n()) {
                iA = l.a(b.BANNER_TABLET_WIDTH.g);
                iA2 = l.a(b.BANNER_TABLET_HEIGHT.g);
            } else {
                iA = l.a(b.BANNER_WIDTH.g);
                iA2 = l.a(b.BANNER_HEIGHT.g);
            }
        }
        IAlog.a("View layout params: final scaled width and height: %d, %d", Integer.valueOf(iA), Integer.valueOf(iA2));
        return new ak(iA, iA2);
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final boolean a(View view) {
        return view.equals(this.l);
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final void e() {
        com.fyber.inneractive.sdk.i.b bVar = this.v;
        if (bVar != null) {
            bVar.a();
        }
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController == null || iAmraidWebViewController.e() == null || !this.i.e().getIsVisible() || this.o == 0 || this.i.q() || this.i.r()) {
            return;
        }
        if (!this.t) {
            if (this.n < System.currentTimeMillis() - this.o) {
                this.r = 1L;
            } else {
                this.r = this.n - (System.currentTimeMillis() - this.o);
            }
        }
        IAlog.b("%sresuming refresh runnable mRefreshTimeStamp %d", IAlog.a(this), Long.valueOf(this.r));
        a(this.r, false);
    }

    private static class a extends FrameLayout {
        private final float a;

        public a(Context context, float f) {
            super(context);
            this.a = f;
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected final void onMeasure(int i, int i2) {
            int iMakeMeasureSpec;
            View.MeasureSpec.getMode(i);
            int mode = View.MeasureSpec.getMode(i2);
            if (mode == 0 || (mode == Integer.MIN_VALUE && View.MeasureSpec.getSize(i2) > 0)) {
                int size = View.MeasureSpec.getSize(i);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                float f = this.a;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size * f), 1073741824);
                }
                iMakeMeasureSpec = iMakeMeasureSpec2;
            } else {
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
                i2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            super.onMeasure(iMakeMeasureSpec, i2);
        }
    }

    @Override // com.fyber.inneractive.sdk.d.h, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final boolean canRefreshAd() {
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController != null) {
            return (iAmraidWebViewController.q() || this.i.r()) ? false : true;
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final int g() {
        return this.i.x();
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final int h() {
        return this.i.y();
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final void a(int i) {
        this.q = i;
    }

    @Override // com.fyber.inneractive.sdk.d.h
    public final int o() {
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController == null) {
            return -1;
        }
        if (iAmraidWebViewController.e() != null && this.i.q()) {
            return l.a(this.i.e().getWidth());
        }
        return l.a(this.i.x());
    }

    @Override // com.fyber.inneractive.sdk.d.h
    public final int p() {
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController == null) {
            return -1;
        }
        if (iAmraidWebViewController.e() != null && this.i.q()) {
            return l.a(this.i.e().getHeight());
        }
        return l.a(this.i.y());
    }

    private void a(ak akVar) {
        FrameLayout frameLayout = new FrameLayout(this.l.getContext());
        frameLayout.setBackgroundResource(R.color.blank_background);
        this.l.removeAllViews();
        this.l.addView(frameLayout, new FrameLayout.LayoutParams(akVar.a, akVar.b, 17));
    }

    @Override // com.fyber.inneractive.sdk.e.b
    public final void c() {
        IAlog.b("%sgot onAdRefreshFailed", IAlog.a(this));
        IAmraidWebViewController iAmraidWebViewController = this.i;
        if (iAmraidWebViewController == null || iAmraidWebViewController.e() == null) {
            return;
        }
        if (this.i.e().getIsVisible() && !t.a.a.b && !this.i.q() && !this.i.r()) {
            IAlog.b("%sview is visible and screen is unlocked: refreshing ad and webView is not expanded", IAlog.a(this));
            long jB = b();
            this.n = jB;
            if (jB != 0) {
                a(jB, true);
                return;
            }
            return;
        }
        IAlog.b("%sview is not visible or screen is locked or webView is Expanded or web is Resised. Waiting for visibility change", IAlog.a(this));
        this.r = 1L;
    }

    @Override // com.fyber.inneractive.sdk.util.t.b
    public final void a(boolean z) {
        IAlog.b("%sgot onLockScreenStateChanged with: %s", IAlog.a(this), Boolean.valueOf(z));
        if (z) {
            b(false);
            com.fyber.inneractive.sdk.i.b bVar = this.v;
            if (bVar != null) {
                bVar.b();
                return;
            }
            return;
        }
        s();
        com.fyber.inneractive.sdk.i.b bVar2 = this.v;
        if (bVar2 != null) {
            bVar2.c();
        }
    }

    static /* synthetic */ void a(d dVar) {
        String str;
        try {
            if (dVar.b == 0 || ((m) dVar.b).e() == null || (str = ((m) dVar.b).e().z) == null || str.trim().length() <= 0) {
                return;
            }
            IAlog.a("%sfiring banner mrc visibility impression!", IAlog.a(dVar));
            IAlog.a(IAlog.b, "MRC_VISIBILITY_IMPRESSION", new Object[0]);
            dVar.b(str);
        } catch (Exception unused) {
        }
    }

    static /* synthetic */ void F(d dVar) {
        IAlog.b("%sonShownForTheFirstTime called", IAlog.a(dVar));
        com.fyber.inneractive.sdk.j.f fVarE = dVar.b != 0 ? ((m) dVar.b).e() : null;
        if (fVarE != null) {
            IAmraidWebViewController iAmraidWebViewController = dVar.i;
            if (iAmraidWebViewController != null) {
                iAmraidWebViewController.b();
            }
            dVar.a(fVarE);
        }
        long jB = dVar.b();
        dVar.n = jB;
        if (jB != 0) {
            dVar.a(jB, true);
        }
        if (dVar.b != 0 && ((m) dVar.b).h() != null && ((m) dVar.b).h().h() != null) {
            a(com.fyber.inneractive.sdk.a.a.a.a.a, ((m) dVar.b).h().h().a() == UnitDisplayType.MRECT ? com.fyber.inneractive.sdk.a.a.a.b.RECTANGLE_DISPLAY : com.fyber.inneractive.sdk.a.a.a.b.BANNER_DISPLAY);
        }
        dVar.b_();
    }
}
