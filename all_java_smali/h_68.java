package com.fyber.inneractive.sdk.i;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.d.l;
import com.fyber.inneractive.sdk.d.q;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.g.a.r;
import com.fyber.inneractive.sdk.h.p;
import com.fyber.inneractive.sdk.player.b.j;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.aj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class h extends l<q, InneractiveFullscreenAdEventsListener> implements com.fyber.inneractive.sdk.e.c, j {
    com.fyber.inneractive.sdk.e.c.a l;
    com.fyber.inneractive.sdk.player.e.e m;
    com.fyber.inneractive.sdk.player.b.b n;
    WeakReference<InneractiveFullscreenVideoContentController> o;
    private com.fyber.inneractive.sdk.e.c.b s;
    private i u;
    private boolean q = false;
    private boolean r = false;
    private UnitDisplayType t = UnitDisplayType.INTERSTITIAL;
    private final com.fyber.inneractive.sdk.player.b.a v = new com.fyber.inneractive.sdk.player.b.a() { // from class: com.fyber.inneractive.sdk.i.h.1
        @Override // com.fyber.inneractive.sdk.player.b.a
        public final void a() {
            h.this.n.a(false);
            h.this.n.d();
        }

        @Override // com.fyber.inneractive.sdk.player.b.a
        public final void a(Bitmap bitmap) {
            if (bitmap != null) {
                h.this.n.a(bitmap);
            }
        }

        @Override // com.fyber.inneractive.sdk.player.b.a
        public final void a(com.fyber.inneractive.sdk.player.b bVar) {
            if (h.this.n != null) {
                h.this.n.a();
            }
            if (h.this.b != null) {
                ((q) h.this.b).a();
            }
            if (bVar != null) {
                bVar.a();
            }
            h.this.m();
        }
    };
    private final RelativeLayout.LayoutParams w = new RelativeLayout.LayoutParams(-1, -1);
    boolean p = false;
    private boolean x = false;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final /* bridge */ /* synthetic */ boolean b(com.fyber.inneractive.sdk.d.g gVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final boolean c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final /* bridge */ /* synthetic */ boolean c(com.fyber.inneractive.sdk.d.g gVar) {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public final void c_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final /* synthetic */ boolean a(com.fyber.inneractive.sdk.d.g gVar) {
        com.fyber.inneractive.sdk.g.a.a aVar;
        boolean zA;
        q qVar = (q) gVar;
        if (IAConfigManager.c().a.a(IAConfigManager.k()).a.containsKey("endcard") || qVar.e() == null || (aVar = qVar.e().E) == null || aVar.g == null || aVar.g.a != com.fyber.inneractive.sdk.g.a.g.Static) {
            return false;
        }
        com.fyber.inneractive.sdk.config.a.a.f fVar = (com.fyber.inneractive.sdk.config.a.a.f) qVar.i().a(com.fyber.inneractive.sdk.config.a.a.f.class);
        int i = com.fyber.inneractive.sdk.config.a.a.f.AnonymousClass1.a[this.t.ordinal()];
        if (i == 1) {
            zA = fVar.a("countdown_rv", false);
        } else {
            if (i != 2) {
                return false;
            }
            zA = fVar.a("countdown_iv", false);
        }
        return zA;
    }

    @Override // com.fyber.inneractive.sdk.d.l, com.fyber.inneractive.sdk.e.c
    public final void a(com.fyber.inneractive.sdk.e.c.a aVar) throws InneractiveUnitController.AdDisplayError {
        super.a(aVar);
        this.l = aVar;
        this.q = false;
        this.r = false;
        this.x = false;
        InneractiveUnitController selectedUnitController = this.a.getSelectedUnitController();
        if (selectedUnitController != null) {
            if (!(selectedUnitController instanceof InneractiveFullscreenUnitController)) {
                IAlog.d("%sWrong type of unit controller found. Expecting InneractiveFullscreenUnitController", IAlog.a(this));
            } else {
                InneractiveContentController selectedContentController = selectedUnitController.getSelectedContentController();
                if (selectedContentController != null) {
                    if (selectedContentController instanceof InneractiveFullscreenVideoContentController) {
                        this.o = new WeakReference<>((InneractiveFullscreenVideoContentController) selectedContentController);
                    } else {
                        IAlog.d("%sContent controller expected to be InneractiveFullscreenVideoContentController and is %s", IAlog.a(this), selectedContentController.getClass().getSimpleName());
                    }
                }
            }
        }
        u uVarH = this.a.getAdContent().h();
        if (uVarH != null && uVarH.g() != null) {
            this.t = uVarH.g().h();
        }
        com.fyber.inneractive.sdk.player.g gVar = ((q) this.b).a;
        Context context = this.l.getLayout().getContext();
        if (gVar != null) {
            if (!(gVar.d != null && gVar.d.b())) {
                IAlog.d("%sFull screen video ad renderer is not valid.", IAlog.a(this));
                throw new InneractiveUnitController.AdDisplayError("Full screen video could not be loaded");
            }
            i iVarA = gVar.a(true);
            this.u = iVarA;
            this.m = iVarA.a(context);
            com.fyber.inneractive.sdk.player.b.b bVarA = this.u.a(this.a, (q) this.b);
            this.n = bVarA;
            bVarA.a(this.u.a());
            this.n.a(this);
            this.m.c();
            this.w.addRule(13);
            this.l.getLayout().addView((View) this.m, this.w);
            this.u.a(this.v);
            this.q = true;
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public final void a(com.fyber.inneractive.sdk.e.c.b bVar) {
        this.s = bVar;
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void e_() {
        IAConfigManager.n().a(this.t == UnitDisplayType.INTERSTITIAL ? com.fyber.inneractive.sdk.a.a.a.b.INTERSTITIAL_VIDEO : com.fyber.inneractive.sdk.a.a.a.b.REWARDED_VIDEO, com.fyber.inneractive.sdk.a.a.a.a.a);
        b_();
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final com.fyber.inneractive.sdk.util.u.a a(aj ajVar) {
        s();
        return a(this.m.getContext() == null ? com.fyber.inneractive.sdk.util.l.p() : this.m.getContext(), ((q) this.b).b(), ajVar);
    }

    private void s() {
        if (this.b == 0 || ((q) this.b).h() == null || ((q) this.b).h().h() == null) {
            return;
        }
        IAConfigManager.n().a(((q) this.b).h().h().a() == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.a.a.a.b.REWARDED_VIDEO : com.fyber.inneractive.sdk.a.a.a.b.INTERSTITIAL_VIDEO, com.fyber.inneractive.sdk.a.a.a.a.b);
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void i_() {
        this.p = true;
        if (this.k != null) {
            this.k.cancel();
            this.k = null;
        }
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar == null || !aVar.isCloseButtonDisplay()) {
            return;
        }
        a(true);
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void a(boolean z, Orientation orientation) {
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar != null) {
            aVar.setActivityOrientation(z, orientation);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void a(String str, String str2) {
        IAlog.b(IAlog.a(this) + "full screen video ad renderer callback: onSuspiciousNoUserWebActionDetected", new Object[0]);
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar == null || aVar.getLayout() == null || this.l.getLayout().getContext() == null) {
            return;
        }
        if (!this.x) {
            p.a(this.l.getLayout().getContext(), str, str2, this.b);
            this.x = true;
            IAlog.b(IAlog.a(this) + "reporting auto redirect", new Object[0]);
            return;
        }
        IAlog.b(IAlog.a(this) + "redirect already reported for this ad", new Object[0]);
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void f_() {
        com.fyber.inneractive.sdk.g.a.b bVar;
        if (this.b == 0 || ((q) this.b).g() == null || ((q) this.b).e() == null) {
            return;
        }
        String string = null;
        s();
        com.fyber.inneractive.sdk.g.a.a aVar = ((q) this.b).e().E;
        if (aVar != null && (bVar = aVar.g) != null && bVar.b != null) {
            string = bVar.b.toString();
        }
        a(string);
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final com.fyber.inneractive.sdk.util.u.a a(String str, aj ajVar) {
        if (this.b != 0 && ((q) this.b).e() != null && ((q) this.b).e() != null) {
            com.fyber.inneractive.sdk.g.a.a aVar = ((q) this.b).e().E;
            s();
            if (aVar != null) {
                com.fyber.inneractive.sdk.g.a.b bVar = aVar.g;
                String string = null;
                if (bVar != null && bVar.b != null) {
                    string = bVar.b.toString();
                }
                a(string);
                com.fyber.inneractive.sdk.util.u.a aVarA = a(this.m.getContext() == null ? com.fyber.inneractive.sdk.util.l.p() : this.m.getContext(), str, ajVar);
                if (bVar != null && aVarA.a != com.fyber.inneractive.sdk.util.u.c.FAILED) {
                    ((q) this.b).a("EVENT_TRACKING", r.EVENT_CLICK.toString());
                }
                return aVarA;
            }
        }
        return new com.fyber.inneractive.sdk.util.u.a(com.fyber.inneractive.sdk.util.u.c.FAILED, new Exception("Internal SDK Error"), "null");
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void g() {
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar != null) {
            aVar.dismissAd(true);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void a(int i, int i2) {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.q.a(this.o);
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onProgress(i, i2);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void g_() {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.q.a(this.o);
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onCompleted();
        }
        IAConfigManager.n().a(this.t == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.a.a.a.b.REWARDED_VIDEO : com.fyber.inneractive.sdk.a.a.a.b.INTERSTITIAL_VIDEO, com.fyber.inneractive.sdk.a.a.a.a.c);
        if (this.t == UnitDisplayType.REWARDED) {
            com.fyber.inneractive.sdk.e.c.b bVar = this.s;
            if (bVar != null) {
                bVar.a();
            }
            k_();
        }
        if (((q) this.b).a != null) {
            f();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void a_(boolean z) {
        com.fyber.inneractive.sdk.e.c.a aVar;
        if (((q) this.b).a != null) {
            ((q) this.b).a.a("TRACKING_COMPLETED", new String[0]);
            f();
            ((q) this.b).a("TRACKING_COMPLETED", new String[0]);
            if (IAConfigManager.c().a.b("endcard").b("dsos") && z && (aVar = this.l) != null) {
                aVar.dismissAd(true);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void m() {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.q.a(this.o);
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar != null) {
            aVar.dismissAd(false);
        }
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onPlayerError();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void a(View view, String str) {
        if (view == null || view.getContext() == null) {
            return;
        }
        InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(view.getContext(), str);
        k();
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void n() {
        k();
    }

    @Override // com.fyber.inneractive.sdk.player.b.j
    public final void h_() {
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar != null) {
            aVar.dismissAd(false);
        }
        a(new WebViewRendererProcessHasGoneError());
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public final void j() {
        t();
        if (this.a == null || !(this.a instanceof com.fyber.inneractive.sdk.d.j)) {
            return;
        }
        ((com.fyber.inneractive.sdk.d.j) this.a).a();
    }

    private void t() {
        if (this.r || this.c == 0) {
            return;
        }
        this.r = true;
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar != null && aVar.wasDismissedByUser()) {
            a(r.EVENT_CLOSE);
            a(r.EVENT_CLOSE_LINEAR);
        }
        ((InneractiveFullscreenAdEventsListener) this.c).onAdDismissed(this.a);
    }

    @Override // com.fyber.inneractive.sdk.d.l, com.fyber.inneractive.sdk.d.h, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        com.fyber.inneractive.sdk.e.c.a aVar = this.l;
        if (aVar != null) {
            aVar.destroy();
        }
        if (this.q) {
            t();
        }
        com.fyber.inneractive.sdk.player.b.b bVar = this.n;
        if (bVar != null) {
            bVar.a();
            this.n = null;
        }
        com.fyber.inneractive.sdk.player.e.e eVar = this.m;
        if (eVar != null) {
            eVar.a();
            this.m = null;
        }
        this.l = null;
        this.o = null;
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public final boolean i() {
        if (this.b == 0 || ((q) this.b).a == null || this.n == null || this.l == null || this.m == null) {
            return false;
        }
        com.fyber.inneractive.sdk.player.g gVar = ((q) this.b).a;
        gVar.d.a(this, this.n, this.m, this.l);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final boolean d() {
        com.fyber.inneractive.sdk.player.e.e eVar = this.m;
        return eVar != null && eVar.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final long a() {
        com.fyber.inneractive.sdk.g.a.a aVar;
        com.fyber.inneractive.sdk.config.g gVarB = IAConfigManager.c().a.b("endcard");
        if (gVarB.a("endcard_cr") || gVarB.a("endcard_ci")) {
            long jD = gVarB.d(this.t != UnitDisplayType.REWARDED ? "endcard_ci" : "endcard_cr");
            if (jD < 0 || jD > 5) {
                return 3000L;
            }
            return jD * 1000;
        }
        long j = 3;
        try {
            j = Long.parseLong(IAConfigManager.c().a.a("vast_endcard_x_delay", Long.toString(3L)));
        } catch (Throwable unused) {
        }
        if (this.b != 0 && ((q) this.b).e() != null && (aVar = ((q) this.b).e().E) != null && aVar.g != null && aVar.g.a == com.fyber.inneractive.sdk.g.a.g.Static) {
            com.fyber.inneractive.sdk.config.a.a.f fVar = (com.fyber.inneractive.sdk.config.a.a.f) ((q) this.b).i().a(com.fyber.inneractive.sdk.config.a.a.f.class);
            int i = com.fyber.inneractive.sdk.config.a.a.f.AnonymousClass1.a[this.t.ordinal()];
            int iA = 3;
            if (i == 1) {
                iA = fVar.a("endcard_x_btn_delay_rv", 3);
            } else if (i == 2) {
                iA = fVar.a("endcard_x_btn_delay_iv", 3);
            }
            j = iA;
        }
        return j * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final long a(long j) {
        long j2 = 12;
        try {
            j2 = Long.parseLong(IAConfigManager.c().a.a("vast_endcard_x_fallback_delay", Long.toString(12L)));
        } catch (Throwable unused) {
        }
        return j2 * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.d.l
    public final boolean b() {
        return this.p;
    }

    private void a(r rVar) {
        if (this.b == 0 || ((q) this.b).a == null) {
            return;
        }
        ((q) this.b).a("EVENT_TRACKING", rVar.w);
    }

    public final boolean r() {
        return ((l) this).i;
    }
}
