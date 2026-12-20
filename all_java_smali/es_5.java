package com.my.target;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.widget.FrameLayout;
import com.ironsource.sdk.constants.Constants;
import com.my.target.ads.Reward;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class es implements et, fk.a {
    ga cW;
    final Context context;
    ck ct;
    fu fX;
    final bn fY;
    private final bk fZ;
    private final fv gT;
    private final a gU;
    private final bk.a gV;
    final fu.a gW;
    bk gX;
    private ga gY;
    et.a gZ;
    private final WeakReference<Activity> ga;
    String gb;
    boolean gf;
    c ha;
    private Uri hb;
    fk hc;
    ViewGroup hd;
    private e he;
    f hf;

    class a implements View.OnLayoutChangeListener {
        private final bk fZ;

        a(bk bkVar) {
            this.fZ = bkVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            es.this.hf = null;
            es.this.dr();
            this.fZ.a(es.this.fY);
        }
    }

    class b implements fu.a {
        private b() {
        }

        @Override // com.my.target.fu.a
        public void onClose() {
            if (es.this.hc != null) {
                es.this.hc.dismiss();
            }
        }
    }

    public interface c {
        void a(float f, float f2, ck ckVar, Context context);

        void a(String str, ck ckVar, Context context);

        void ah();

        void ai();

        void onLoad();

        void onNoAd(String str);
    }

    static class d implements Runnable {
        private Context context;
        private ck ct;
        bk gX;
        private Uri hb;
        private fk hc;

        d(ck ckVar, fk fkVar, Uri uri, bk bkVar, Context context) {
            this.ct = ckVar;
            this.context = context.getApplicationContext();
            this.hc = fkVar;
            this.hb = uri;
            this.gX = bkVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            db dbVarCE = db.cE();
            dbVarCE.f(this.hb.toString(), this.context);
            final String strG = dn.g(this.ct.getMraidJs(), dbVarCE.cJ());
            af.c(new Runnable() { // from class: com.my.target.es.d.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!TextUtils.isEmpty(strG)) {
                        d.this.gX.h(strG);
                    } else {
                        d.this.gX.a(Tracker.Events.CREATIVE_EXPAND, "Failed to handling mraid");
                        d.this.hc.dismiss();
                    }
                }
            });
        }
    }

    class e implements bk.a {
        private final bk hj;
        private final String hk;

        e(bk bkVar, String str) {
            this.hj = bkVar;
            this.hk = str;
        }

        @Override // com.my.target.bk.a
        public boolean a(int i, int i2, int i3, int i4, boolean z, int i5) {
            bk bkVar;
            String str;
            es.this.hf = new f();
            if (es.this.hd == null) {
                ae.a("Unable to set resize properties: container view for resize is not defined");
                bkVar = this.hj;
                str = "container view for resize is not defined";
            } else if (i < 50 || i2 < 50) {
                ae.a("Unable to set resize properties: properties cannot be less than closeable container");
                bkVar = this.hj;
                str = "properties cannot be less than closeable container";
            } else {
                io ioVarAe = io.ae(es.this.context);
                es.this.hf.z(z);
                es.this.hf.a(ioVarAe.L(i), ioVarAe.L(i2), ioVarAe.L(i3), ioVarAe.L(i4), i5);
                if (z) {
                    return true;
                }
                Rect rect = new Rect();
                es.this.hd.getGlobalVisibleRect(rect);
                if (es.this.hf.c(rect)) {
                    return true;
                }
                ae.a("Unable to set resize properties: allowOffscreen is false, maxSize is (" + rect.width() + "," + rect.height() + ") resize properties: (" + es.this.hf.dM() + "," + es.this.hf.dN() + ")");
                bkVar = this.hj;
                str = "resize properties with allowOffscreen false out of viewport";
            }
            bkVar.a("setResizeProperties", str);
            es.this.hf = null;
            return false;
        }

        @Override // com.my.target.bk.a
        public boolean a(ConsoleMessage consoleMessage, bk bkVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("Console message: from ");
            sb.append(bkVar == es.this.gX ? " second " : " primary ");
            sb.append("webview: ");
            sb.append(consoleMessage.message());
            ae.a(sb.toString());
            return true;
        }

        @Override // com.my.target.bk.a
        public boolean a(String str, JsResult jsResult) {
            ae.a("JS Alert: " + str);
            jsResult.confirm();
            return true;
        }

        @Override // com.my.target.bk.a
        public boolean a(boolean z, bm bmVar) {
            ae.a("Orientation properties isn't supported in standard banners");
            return false;
        }

        @Override // com.my.target.bk.a
        public void aN() {
        }

        @Override // com.my.target.bk.a
        public void aO() {
            es.this.gf = true;
        }

        @Override // com.my.target.bk.a
        public boolean aP() {
            if (!es.this.gb.equals(Reward.DEFAULT)) {
                ae.a("Unable to resize: wrong state for resize: " + es.this.gb);
                this.hj.a("resize", "wrong state for resize " + es.this.gb);
                return false;
            }
            if (es.this.hf == null) {
                ae.a("Unable to resize: resize properties not set");
                this.hj.a("resize", "resize properties not set");
                return false;
            }
            if (es.this.hd == null || es.this.cW == null) {
                ae.a("Unable to resize: views not initialized");
                this.hj.a("resize", "views not initialized");
                return false;
            }
            if (!es.this.hf.a(es.this.hd, es.this.cW)) {
                ae.a("Unable to resize: views not visible");
                this.hj.a("resize", "views not visible");
                return false;
            }
            es.this.fX = new fu(es.this.context);
            es.this.hf.a(es.this.fX);
            if (!es.this.hf.b(es.this.fX)) {
                ae.a("Unable to resize: close button is out of visible range");
                this.hj.a("resize", "close button is out of visible range");
                es.this.fX = null;
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) es.this.cW.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(es.this.cW);
            }
            es.this.fX.addView(es.this.cW, new FrameLayout.LayoutParams(-1, -1));
            es.this.fX.setOnCloseListener(new fu.a() { // from class: com.my.target.es.e.1
                @Override // com.my.target.fu.a
                public void onClose() {
                    e.this.dL();
                }
            });
            es.this.hd.addView(es.this.fX);
            es.this.W("resized");
            if (es.this.ha == null) {
                return true;
            }
            es.this.ha.ah();
            return true;
        }

        @Override // com.my.target.bk.a
        public void b(Uri uri) {
            if (es.this.gZ == null || es.this.ct == null) {
                return;
            }
            es.this.gZ.a(es.this.ct, uri.toString());
        }

        @Override // com.my.target.bk.a
        public boolean b(float f, float f2) {
            if (!es.this.gf) {
                this.hj.a("playheadEvent", "Calling VPAID command before VPAID init");
                return false;
            }
            if (f < 0.0f || f2 < 0.0f || es.this.ha == null || es.this.ct == null) {
                return true;
            }
            es.this.ha.a(f, f2, es.this.ct, es.this.context);
            return true;
        }

        @Override // com.my.target.bk.a
        public void c(bk bkVar) {
            es esVar;
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("onPageLoaded callback from ");
            sb.append(bkVar == es.this.gX ? " second " : " primary ");
            sb.append(Constants.ParametersKeys.WEB_VIEW);
            ae.a(sb.toString());
            ArrayList<String> arrayList = new ArrayList<>();
            if (es.this.ds()) {
                arrayList.add("'inlineVideo'");
            }
            arrayList.add("'vpaid'");
            bkVar.a(arrayList);
            bkVar.i(this.hk);
            bkVar.q(bkVar.isVisible());
            if (es.this.hc == null || !es.this.hc.isShowing()) {
                esVar = es.this;
                str = Reward.DEFAULT;
            } else {
                esVar = es.this;
                str = "expanded";
            }
            esVar.W(str);
            bkVar.aL();
            if (bkVar == es.this.gX || es.this.ha == null) {
                return;
            }
            es.this.ha.onLoad();
        }

        @Override // com.my.target.bk.a
        public boolean c(Uri uri) {
            return es.this.d(uri);
        }

        void dL() {
            if (es.this.fX == null || es.this.cW == null) {
                return;
            }
            if (es.this.fX.getParent() != null) {
                ((ViewGroup) es.this.fX.getParent()).removeView(es.this.fX);
                es.this.fX.removeAllViews();
                es esVar = es.this;
                esVar.b(esVar.cW);
                es.this.W(Reward.DEFAULT);
                es.this.fX.setOnCloseListener(null);
                es.this.fX = null;
            }
            if (es.this.ha != null) {
                es.this.ha.ai();
            }
        }

        @Override // com.my.target.bk.a
        public boolean m(String str) {
            if (!es.this.gf) {
                this.hj.a("vpaidEvent", "Calling VPAID command before VPAID init");
                return false;
            }
            if (es.this.ha == null || es.this.ct == null) {
                return true;
            }
            es.this.ha.a(str, es.this.ct, es.this.context);
            return true;
        }

        @Override // com.my.target.bk.a
        public void onClose() {
            if (es.this.hc != null) {
                es.this.hc.dismiss();
            }
        }

        @Override // com.my.target.bk.a
        public void onVisibilityChanged(boolean z) {
            if (!z || es.this.hc == null) {
                this.hj.q(z);
            }
        }
    }

    public static class f {
        private boolean hm = true;
        private int hn;
        private int ho;
        private int hp;
        private int hq;
        private int hr;
        private Rect hs;
        private Rect ht;
        private int hu;
        private int hv;

        void a(int i, int i2, int i3, int i4, int i5) {
            this.hp = i;
            this.hq = i2;
            this.hn = i3;
            this.ho = i4;
            this.hr = i5;
        }

        void a(fu fuVar) {
            Rect rect = this.ht;
            if (rect == null || this.hs == null) {
                ae.a("Setup views before resizing");
                return;
            }
            this.hu = (rect.top - this.hs.top) + this.ho;
            this.hv = (this.ht.left - this.hs.left) + this.hn;
            if (!this.hm) {
                if (this.hu + this.hq > this.hs.height()) {
                    ae.a("Try to reposition creative vertically because of resize allowOffscreen:false and out of max size properties");
                    this.hu = this.hs.height() - this.hq;
                }
                if (this.hv + this.hp > this.hs.width()) {
                    ae.a("Try to reposition creative horizontally because of resize allowOffscreen:false and out of max size properties");
                    this.hv = this.hs.width() - this.hp;
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.hp, this.hq);
            layoutParams.topMargin = this.hu;
            layoutParams.leftMargin = this.hv;
            fuVar.setLayoutParams(layoutParams);
            fuVar.setCloseGravity(this.hr);
        }

        boolean a(ViewGroup viewGroup, ga gaVar) {
            this.hs = new Rect();
            this.ht = new Rect();
            return viewGroup.getGlobalVisibleRect(this.hs) && gaVar.getGlobalVisibleRect(this.ht);
        }

        boolean b(fu fuVar) {
            if (this.hs == null) {
                return false;
            }
            Rect rect = new Rect(this.hv, this.hu, this.hs.right, this.hs.bottom);
            int i = this.hv;
            int i2 = this.hu;
            Rect rect2 = new Rect(i, i2, this.hp + i, this.hq + i2);
            Rect rect3 = new Rect();
            fuVar.a(this.hr, rect2, rect3);
            return rect.contains(rect3);
        }

        boolean c(Rect rect) {
            return this.hp <= rect.width() && this.hq <= rect.height();
        }

        public int dM() {
            return this.hp;
        }

        public int dN() {
            return this.hq;
        }

        void z(boolean z) {
            this.hm = z;
        }
    }

    private es(ViewGroup viewGroup) {
        this(bk.g(TJAdUnitConstants.String.INLINE), new ga(viewGroup.getContext()), new fv(viewGroup.getContext()), viewGroup);
    }

    es(bk bkVar, ga gaVar, fv fvVar, ViewGroup viewGroup) {
        View rootView;
        this.gW = new b();
        this.fZ = bkVar;
        this.cW = gaVar;
        this.gT = fvVar;
        Context context = viewGroup.getContext();
        this.context = context;
        if (!(context instanceof Activity)) {
            this.ga = new WeakReference<>(null);
            rootView = viewGroup.getRootView();
            if (rootView != null) {
                ViewGroup viewGroup2 = (ViewGroup) rootView.findViewById(android.R.id.content);
                this.hd = viewGroup2;
                if (viewGroup2 == null) {
                }
            }
            this.gb = "loading";
            this.fY = bn.u(this.context);
            b(gaVar);
            e eVar = new e(bkVar, TJAdUnitConstants.String.INLINE);
            this.gV = eVar;
            bkVar.a(eVar);
            a aVar = new a(bkVar);
            this.gU = aVar;
            gaVar.addOnLayoutChangeListener(aVar);
        }
        this.ga = new WeakReference<>((Activity) this.context);
        rootView = ((Activity) this.context).getWindow().getDecorView().findViewById(android.R.id.content);
        this.hd = (ViewGroup) rootView;
        this.gb = "loading";
        this.fY = bn.u(this.context);
        b(gaVar);
        e eVar2 = new e(bkVar, TJAdUnitConstants.String.INLINE);
        this.gV = eVar2;
        bkVar.a(eVar2);
        a aVar2 = new a(bkVar);
        this.gU = aVar2;
        gaVar.addOnLayoutChangeListener(aVar2);
    }

    private void U(String str) {
        c cVar = this.ha;
        if (cVar != null) {
            cVar.onNoAd(str);
        }
    }

    public static es e(ViewGroup viewGroup) {
        return new es(viewGroup);
    }

    void W(String str) {
        ae.a("MRAID state set to " + str);
        this.gb = str;
        this.fZ.j(str);
        bk bkVar = this.gX;
        if (bkVar != null) {
            bkVar.j(str);
        }
        if ("hidden".equals(str)) {
            ae.a("MraidPresenter: Mraid on close");
        }
    }

    void a(bk bkVar, ga gaVar, fu fuVar) {
        Uri uri;
        e eVar = new e(bkVar, TJAdUnitConstants.String.INLINE);
        this.he = eVar;
        bkVar.a(eVar);
        fuVar.addView(gaVar, new ViewGroup.LayoutParams(-1, -1));
        bkVar.a(gaVar);
        fk fkVar = this.hc;
        if (fkVar != null) {
            ck ckVar = this.ct;
            if (ckVar == null || (uri = this.hb) == null) {
                this.hc.dismiss();
            } else {
                af.a(new d(ckVar, fkVar, uri, bkVar, this.context));
            }
        }
    }

    @Override // com.my.target.et
    public void a(ck ckVar) {
        ga gaVar;
        this.ct = ckVar;
        String source = ckVar.getSource();
        if (source == null || (gaVar = this.cW) == null) {
            U("failed to load, failed MRAID initialization");
        } else {
            this.fZ.a(gaVar);
            this.fZ.h(source);
        }
    }

    public void a(c cVar) {
        this.ha = cVar;
    }

    @Override // com.my.target.et
    public void a(et.a aVar) {
        this.gZ = aVar;
    }

    @Override // com.my.target.fk.a
    public void a(fk fkVar, FrameLayout frameLayout) {
        this.hc = fkVar;
        fu fuVar = new fu(this.context);
        this.fX = fuVar;
        a(fuVar, frameLayout);
    }

    void a(fu fuVar, FrameLayout frameLayout) {
        this.gT.setVisibility(8);
        frameLayout.addView(fuVar, new ViewGroup.LayoutParams(-1, -1));
        if (this.hb != null) {
            this.gX = bk.g(TJAdUnitConstants.String.INLINE);
            ga gaVar = new ga(this.context);
            this.gY = gaVar;
            a(this.gX, gaVar, fuVar);
        } else {
            ga gaVar2 = this.cW;
            if (gaVar2 != null && gaVar2.getParent() != null) {
                ((ViewGroup) this.cW.getParent()).removeView(this.cW);
                fuVar.addView(this.cW, new ViewGroup.LayoutParams(-1, -1));
                W("expanded");
            }
        }
        fuVar.setCloseVisible(true);
        fuVar.setOnCloseListener(this.gW);
        c cVar = this.ha;
        if (cVar != null && this.hb == null) {
            cVar.ah();
        }
        ae.a("MRAIDMRAID dialog create");
    }

    @Override // com.my.target.fk.a
    public void a(boolean z) {
        bk bkVar = this.gX;
        if (bkVar == null) {
            bkVar = this.fZ;
        }
        bkVar.q(z);
        ga gaVar = this.gY;
        if (gaVar != null) {
            if (z) {
                gaVar.onResume();
            } else {
                gaVar.D(false);
            }
        }
    }

    void b(ga gaVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        this.gT.addView(gaVar, 0);
        gaVar.setLayoutParams(layoutParams);
    }

    boolean d(Uri uri) {
        if (this.cW == null) {
            ae.a("Cannot expand: webview destroyed");
            return false;
        }
        if (!this.gb.equals(Reward.DEFAULT) && !this.gb.equals("resized")) {
            return false;
        }
        this.hb = uri;
        fk.a(this, this.context).show();
        return true;
    }

    @Override // com.my.target.et
    public fv dK() {
        return this.gT;
    }

    @Override // com.my.target.et
    public void destroy() {
        W("hidden");
        a((c) null);
        a((et.a) null);
        this.fZ.detach();
        fu fuVar = this.fX;
        if (fuVar != null) {
            fuVar.removeAllViews();
            this.fX.setOnCloseListener(null);
            ViewParent parent = this.fX.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.fX);
            }
            this.fX = null;
        }
        ga gaVar = this.cW;
        if (gaVar != null) {
            gaVar.D(true);
            if (this.cW.getParent() != null) {
                ((ViewGroup) this.cW.getParent()).removeView(this.cW);
            }
            this.cW.destroy();
            this.cW = null;
        }
        bk bkVar = this.gX;
        if (bkVar != null) {
            bkVar.detach();
            this.gX = null;
        }
        ga gaVar2 = this.gY;
        if (gaVar2 != null) {
            gaVar2.D(true);
            if (this.gY.getParent() != null) {
                ((ViewGroup) this.gY.getParent()).removeView(this.gY);
            }
            this.gY.destroy();
            this.gY = null;
        }
    }

    void dr() {
        bn bnVar;
        int i;
        int i2;
        int measuredWidth;
        int i3;
        ga gaVar;
        int[] iArr = new int[2];
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        this.fY.a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        ViewGroup viewGroup = this.hd;
        if (viewGroup != null) {
            viewGroup.getLocationOnScreen(iArr);
            this.fY.c(iArr[0], iArr[1], iArr[0] + this.hd.getMeasuredWidth(), iArr[1] + this.hd.getMeasuredHeight());
        }
        if (!this.gb.equals("expanded") && !this.gb.equals("resized")) {
            this.gT.getLocationOnScreen(iArr);
            this.fY.a(iArr[0], iArr[1], iArr[0] + this.gT.getMeasuredWidth(), iArr[1] + this.gT.getMeasuredHeight());
        }
        ga gaVar2 = this.gY;
        if (gaVar2 != null) {
            gaVar2.getLocationOnScreen(iArr);
            bnVar = this.fY;
            i = iArr[0];
            i2 = iArr[1];
            measuredWidth = iArr[0] + this.gY.getMeasuredWidth();
            i3 = iArr[1];
            gaVar = this.gY;
        } else {
            ga gaVar3 = this.cW;
            if (gaVar3 == null) {
                return;
            }
            gaVar3.getLocationOnScreen(iArr);
            bnVar = this.fY;
            i = iArr[0];
            i2 = iArr[1];
            measuredWidth = iArr[0] + this.cW.getMeasuredWidth();
            i3 = iArr[1];
            gaVar = this.cW;
        }
        bnVar.b(i, i2, measuredWidth, i3 + gaVar.getMeasuredHeight());
    }

    boolean ds() {
        ga gaVar;
        Activity activity = this.ga.get();
        if (activity == null || (gaVar = this.cW) == null) {
            return false;
        }
        return io.a(activity, gaVar);
    }

    @Override // com.my.target.fk.a
    public void o() {
        this.gT.setVisibility(0);
        if (this.hb != null) {
            this.hb = null;
            bk bkVar = this.gX;
            if (bkVar != null) {
                bkVar.q(false);
                this.gX.j("hidden");
                this.gX.detach();
                this.gX = null;
                this.fZ.q(true);
            }
            ga gaVar = this.gY;
            if (gaVar != null) {
                gaVar.D(true);
                if (this.gY.getParent() != null) {
                    ((ViewGroup) this.gY.getParent()).removeView(this.gY);
                }
                this.gY.destroy();
                this.gY = null;
            }
        } else {
            ga gaVar2 = this.cW;
            if (gaVar2 != null) {
                if (gaVar2.getParent() != null) {
                    ((ViewGroup) this.cW.getParent()).removeView(this.cW);
                }
                b(this.cW);
            }
        }
        fu fuVar = this.fX;
        if (fuVar != null && fuVar.getParent() != null) {
            ((ViewGroup) this.fX.getParent()).removeView(this.fX);
        }
        this.fX = null;
        W(Reward.DEFAULT);
        c cVar = this.ha;
        if (cVar != null) {
            cVar.ai();
        }
        dr();
        this.fZ.a(this.fY);
        this.cW.onResume();
    }

    @Override // com.my.target.et
    public void pause() {
        ga gaVar;
        if ((this.hc == null || this.gX != null) && (gaVar = this.cW) != null) {
            gaVar.D(false);
        }
    }

    @Override // com.my.target.et
    public void resume() {
        ga gaVar;
        if ((this.hc == null || this.gX != null) && (gaVar = this.cW) != null) {
            gaVar.onResume();
        }
    }

    @Override // com.my.target.et
    public void start() {
        ck ckVar;
        et.a aVar = this.gZ;
        if (aVar == null || (ckVar = this.ct) == null) {
            return;
        }
        aVar.a(ckVar);
    }

    @Override // com.my.target.et
    public void stop() {
        ga gaVar;
        if ((this.hc == null || this.gX != null) && (gaVar = this.cW) != null) {
            gaVar.D(true);
        }
    }
}
