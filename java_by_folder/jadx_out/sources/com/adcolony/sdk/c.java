package com.adcolony.sdk;

import android.R;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.VideoView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class c extends FrameLayout {
    private HashMap<Integer, t0> a;
    private HashMap<Integer, r0> b;
    private HashMap<Integer, u0> c;
    private HashMap<Integer, r> d;
    private HashMap<Integer, v> e;
    private HashMap<Integer, Boolean> f;
    private HashMap<Integer, View> g;
    private int h;
    private int i;
    private int j;
    private int k;
    private String l;
    boolean m;
    boolean n;
    private float o;
    private double p;
    private int q;
    private int r;
    private ArrayList<e0> s;
    private ArrayList<String> t;
    private boolean u;
    private boolean v;
    private boolean w;
    private AdSession x;
    Context y;
    VideoView z;

    class a implements Runnable {
        final /* synthetic */ Runnable a;

        a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!c.this.m) {
                s0.a(this.a);
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                c cVar = c.this;
                cVar.a(cVar.c(c0Var), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    /* JADX INFO: renamed from: com.adcolony.sdk.c$c, reason: collision with other inner class name */
    class C0009c implements e0 {
        C0009c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                c.this.g(c0Var);
            }
        }
    }

    class d implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a(cVar.d(this.a), FriendlyObstructionPurpose.OTHER);
            }
        }

        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                s0.a(new a(c0Var));
            }
        }
    }

    class e implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.h(this.a);
            }
        }

        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                s0.a(new a(c0Var));
            }
        }
    }

    class f implements e0 {
        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                c cVar = c.this;
                cVar.a(cVar.b(c0Var), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    class g implements e0 {
        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                c.this.f(c0Var);
            }
        }
    }

    class h implements e0 {
        h() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                c cVar = c.this;
                cVar.a(cVar.a(c0Var), FriendlyObstructionPurpose.OTHER);
            }
        }
    }

    class i implements e0 {
        i() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (c.this.i(c0Var)) {
                c.this.e(c0Var);
            }
        }
    }

    class j implements Runnable {
        final /* synthetic */ boolean a;

        j(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = (View) c.this.getParent();
            AdColonyAdView adColonyAdView = com.adcolony.sdk.a.c().b().b().get(c.this.l);
            u0 webView = adColonyAdView == null ? null : adColonyAdView.getWebView();
            Context contextB = com.adcolony.sdk.a.b();
            boolean z = true;
            float fA = w0.a(view, contextB, true, this.a, true, adColonyAdView != null);
            double dA = contextB == null ? 0.0d : s0.a(s0.a(contextB));
            int iA = s0.a(webView);
            int iB = s0.b(webView);
            if (iA == c.this.q && iB == c.this.r) {
                z = false;
            }
            if (z) {
                c.this.q = iA;
                c.this.r = iB;
                c.this.a(iA, iB, webView);
            }
            if (c.this.o != fA || c.this.p != dA || z) {
                c.this.a(fA, dA);
            }
            c.this.o = fA;
            c.this.p = dA;
        }
    }

    c(Context context, String str) {
        super(context);
        this.o = 0.0f;
        this.p = 0.0d;
        this.q = 0;
        this.r = 0;
        this.y = context;
        this.l = str;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    boolean f(c0 c0Var) {
        int iE = x.e(c0Var.b(), "id");
        View viewRemove = this.g.remove(Integer.valueOf(iE));
        r0 r0VarRemove = this.f.remove(Integer.valueOf(iE)).booleanValue() ? this.d.remove(Integer.valueOf(iE)) : this.b.remove(Integer.valueOf(iE));
        if (viewRemove != null && r0VarRemove != null) {
            removeView(r0VarRemove);
            return true;
        }
        com.adcolony.sdk.a.c().b().a(c0Var.c(), "" + iE);
        return false;
    }

    boolean g(c0 c0Var) {
        int iE = x.e(c0Var.b(), "id");
        View viewRemove = this.g.remove(Integer.valueOf(iE));
        t0 t0VarRemove = this.a.remove(Integer.valueOf(iE));
        if (viewRemove != null && t0VarRemove != null) {
            if (t0VarRemove.c()) {
                t0VarRemove.j();
            }
            t0VarRemove.a();
            removeView(t0VarRemove);
            return true;
        }
        com.adcolony.sdk.a.c().b().a(c0Var.c(), "" + iE);
        return false;
    }

    boolean h(c0 c0Var) {
        int iE = x.e(c0Var.b(), "id");
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        View viewRemove = this.g.remove(Integer.valueOf(iE));
        u0 u0VarRemove = this.c.remove(Integer.valueOf(iE));
        if (u0VarRemove != null && viewRemove != null) {
            iVarC.p().a(u0VarRemove.d());
            removeView(u0VarRemove);
            return true;
        }
        iVarC.b().a(c0Var.c(), "" + iE);
        return false;
    }

    boolean i(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        return x.e(jSONObjectB, "container_id") == this.j && x.i(jSONObjectB, "ad_session_id").equals(this.l);
    }

    void j(c0 c0Var) {
        this.a = new HashMap<>();
        this.b = new HashMap<>();
        this.c = new HashMap<>();
        this.d = new HashMap<>();
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.s = new ArrayList<>();
        this.t = new ArrayList<>();
        JSONObject jSONObjectB = c0Var.b();
        if (x.c(jSONObjectB, "transparent")) {
            setBackgroundColor(0);
        }
        this.j = x.e(jSONObjectB, "id");
        this.h = x.e(jSONObjectB, "width");
        this.i = x.e(jSONObjectB, "height");
        this.k = x.e(jSONObjectB, "module_id");
        this.n = x.c(jSONObjectB, "viewability_enabled");
        this.u = this.j == 1;
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        if (this.h == 0 && this.i == 0) {
            this.h = iVarC.j().s();
            this.i = iVarC.t().getMultiWindowEnabled() ? iVarC.j().r() - s0.e(com.adcolony.sdk.a.b()) : iVarC.j().r();
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(this.h, this.i));
        }
        this.s.add(com.adcolony.sdk.a.a("VideoView.create", (e0) new b(), true));
        this.s.add(com.adcolony.sdk.a.a("VideoView.destroy", (e0) new C0009c(), true));
        this.s.add(com.adcolony.sdk.a.a("WebView.create", (e0) new d(), true));
        this.s.add(com.adcolony.sdk.a.a("WebView.destroy", (e0) new e(), true));
        this.s.add(com.adcolony.sdk.a.a("TextView.create", (e0) new f(), true));
        this.s.add(com.adcolony.sdk.a.a("TextView.destroy", (e0) new g(), true));
        this.s.add(com.adcolony.sdk.a.a("ImageView.create", (e0) new h(), true));
        this.s.add(com.adcolony.sdk.a.a("ImageView.destroy", (e0) new i(), true));
        this.t.add("VideoView.create");
        this.t.add("VideoView.destroy");
        this.t.add("WebView.create");
        this.t.add("WebView.destroy");
        this.t.add("TextView.create");
        this.t.add("TextView.destroy");
        this.t.add("ImageView.create");
        this.t.add("ImageView.destroy");
        VideoView videoView = new VideoView(this.y);
        this.z = videoView;
        videoView.setVisibility(8);
        addView(this.z);
        setClipToPadding(false);
        if (this.n) {
            a(x.c(c0Var.b(), "advanced_viewability"));
        }
    }

    int k() {
        return this.k;
    }

    HashMap<Integer, r0> l() {
        return this.b;
    }

    HashMap<Integer, t0> m() {
        return this.a;
    }

    HashMap<Integer, u0> n() {
        return this.c;
    }

    boolean o() {
        return this.v;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        com.adcolony.sdk.d dVarB = iVarC.b();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        JSONObject jSONObjectB = x.b();
        x.b(jSONObjectB, "view_id", -1);
        x.a(jSONObjectB, "ad_session_id", this.l);
        x.b(jSONObjectB, "container_x", x);
        x.b(jSONObjectB, "container_y", y);
        x.b(jSONObjectB, "view_x", x);
        x.b(jSONObjectB, "view_y", y);
        x.b(jSONObjectB, "id", this.j);
        if (action == 0) {
            new c0("AdContainer.on_touch_began", this.k, jSONObjectB).d();
        } else if (action == 1) {
            if (!this.u) {
                iVarC.a(dVarB.b().get(this.l));
            }
            new c0("AdContainer.on_touch_ended", this.k, jSONObjectB).d();
        } else if (action == 2) {
            new c0("AdContainer.on_touch_moved", this.k, jSONObjectB).d();
        } else if (action == 3) {
            new c0("AdContainer.on_touch_cancelled", this.k, jSONObjectB).d();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            x.b(jSONObjectB, "container_x", (int) motionEvent.getX(action2));
            x.b(jSONObjectB, "container_y", (int) motionEvent.getY(action2));
            x.b(jSONObjectB, "view_x", (int) motionEvent.getX(action2));
            x.b(jSONObjectB, "view_y", (int) motionEvent.getY(action2));
            new c0("AdContainer.on_touch_began", this.k, jSONObjectB).d();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            x.b(jSONObjectB, "container_x", (int) motionEvent.getX(action3));
            x.b(jSONObjectB, "container_y", (int) motionEvent.getY(action3));
            x.b(jSONObjectB, "view_x", (int) motionEvent.getX(action3));
            x.b(jSONObjectB, "view_y", (int) motionEvent.getY(action3));
            x.b(jSONObjectB, "x", (int) motionEvent.getX(action3));
            x.b(jSONObjectB, "y", (int) motionEvent.getY(action3));
            if (!this.u) {
                iVarC.a(dVarB.b().get(this.l));
            }
            new c0("AdContainer.on_touch_ended", this.k, jSONObjectB).d();
        }
        return true;
    }

    boolean p() {
        return this.u;
    }

    boolean q() {
        return this.w;
    }

    void r() {
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", this.l);
        new c0("AdSession.on_error", this.k, jSONObjectB).d();
    }

    t0 c(c0 c0Var) {
        int iE = x.e(c0Var.b(), "id");
        t0 t0Var = new t0(this.y, c0Var, iE, this);
        t0Var.d();
        this.a.put(Integer.valueOf(iE), t0Var);
        this.g.put(Integer.valueOf(iE), t0Var);
        return t0Var;
    }

    u0 d(c0 c0Var) {
        u0 u0Var;
        JSONObject jSONObjectB = c0Var.b();
        int iE = x.e(jSONObjectB, "id");
        boolean zC = x.c(jSONObjectB, "is_module");
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        if (zC) {
            u0Var = iVarC.A().get(Integer.valueOf(x.e(jSONObjectB, "module_id")));
            if (u0Var == null) {
                new z.a().a("Module WebView created with invalid id").a(z.i);
                return null;
            }
            u0Var.a(c0Var, iE, this);
        } else {
            try {
                u0Var = new u0(this.y, c0Var, iE, iVarC.p().d(), this);
            } catch (RuntimeException e2) {
                new z.a().a(e2.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(z.i);
                AdColony.disable();
                return null;
            }
        }
        this.c.put(Integer.valueOf(iE), u0Var);
        this.g.put(Integer.valueOf(iE), u0Var);
        JSONObject jSONObjectB2 = x.b();
        x.b(jSONObjectB2, "module_id", u0Var.d());
        x.b(jSONObjectB2, "mraid_module_id", u0Var.c());
        c0Var.a(jSONObjectB2).d();
        return u0Var;
    }

    boolean e(c0 c0Var) {
        int iE = x.e(c0Var.b(), "id");
        View viewRemove = this.g.remove(Integer.valueOf(iE));
        v vVarRemove = this.e.remove(Integer.valueOf(iE));
        if (viewRemove != null && vVarRemove != null) {
            removeView(vVarRemove);
            return true;
        }
        com.adcolony.sdk.a.c().b().a(c0Var.c(), "" + iE);
        return false;
    }

    View b(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        int iE = x.e(jSONObjectB, "id");
        if (x.c(jSONObjectB, "editable")) {
            r rVar = new r(this.y, c0Var, iE, this);
            rVar.a();
            this.d.put(Integer.valueOf(iE), rVar);
            this.g.put(Integer.valueOf(iE), rVar);
            this.f.put(Integer.valueOf(iE), Boolean.TRUE);
            return rVar;
        }
        if (!x.c(jSONObjectB, "button")) {
            r0 r0Var = new r0(this.y, c0Var, iE, this);
            r0Var.a();
            this.b.put(Integer.valueOf(iE), r0Var);
            this.g.put(Integer.valueOf(iE), r0Var);
            this.f.put(Integer.valueOf(iE), Boolean.FALSE);
            return r0Var;
        }
        r0 r0Var2 = new r0(this.y, R.style.Widget.DeviceDefault.Button, c0Var, iE, this);
        r0Var2.a();
        this.b.put(Integer.valueOf(iE), r0Var2);
        this.g.put(Integer.valueOf(iE), r0Var2);
        this.f.put(Integer.valueOf(iE), Boolean.FALSE);
        return r0Var2;
    }

    ArrayList<e0> i() {
        return this.s;
    }

    v a(c0 c0Var) {
        int iE = x.e(c0Var.b(), "id");
        v vVar = new v(this.y, c0Var, iE, this);
        vVar.a();
        this.e.put(Integer.valueOf(iE), vVar);
        this.g.put(Integer.valueOf(iE), vVar);
        return vVar;
    }

    int c() {
        return this.j;
    }

    void c(boolean z) {
        this.w = z;
    }

    HashMap<Integer, View> e() {
        return this.g;
    }

    private void a(boolean z) {
        new Thread(new a(new j(z))).start();
    }

    HashMap<Integer, v> h() {
        return this.e;
    }

    HashMap<Integer, Boolean> g() {
        return this.f;
    }

    HashMap<Integer, r> f() {
        return this.d;
    }

    int b() {
        return this.i;
    }

    void b(int i2) {
        this.h = i2;
    }

    void b(boolean z) {
        this.u = z;
    }

    int d() {
        return this.h;
    }

    void d(boolean z) {
        this.v = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, u0 u0Var) {
        float fN = com.adcolony.sdk.a.c().j().n();
        if (u0Var != null) {
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, "app_orientation", s0.d(s0.e()));
            x.b(jSONObjectB, "width", (int) (u0Var.m() / fN));
            x.b(jSONObjectB, "height", (int) (u0Var.l() / fN));
            x.b(jSONObjectB, "x", i2);
            x.b(jSONObjectB, "y", i3);
            x.a(jSONObjectB, "ad_session_id", this.l);
            new c0("MRAID.on_size_change", this.k, jSONObjectB).d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f2, double d2) {
        JSONObject jSONObjectB = x.b();
        x.b(jSONObjectB, "id", this.j);
        x.a(jSONObjectB, "ad_session_id", this.l);
        x.a(jSONObjectB, "exposure", f2);
        x.a(jSONObjectB, TapjoyConstants.TJC_VOLUME, d2);
        new c0("AdContainer.on_exposure_change", this.k, jSONObjectB).d();
    }

    String a() {
        return this.l;
    }

    void a(int i2) {
        this.i = i2;
    }

    void a(AdSession adSession) {
        this.x = adSession;
        a(this.g);
    }

    void a(Map map) {
        if (this.x == null || map == null) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            a((View) ((Map.Entry) it.next()).getValue(), FriendlyObstructionPurpose.OTHER);
        }
    }

    void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.x;
        if (adSession == null || view == null) {
            return;
        }
        try {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        } catch (RuntimeException unused) {
        }
    }

    void a(View view) {
        AdSession adSession = this.x;
        if (adSession == null || view == null) {
            return;
        }
        try {
            adSession.removeFriendlyObstruction(view);
        } catch (RuntimeException unused) {
        }
    }

    ArrayList<String> j() {
        return this.t;
    }
}
