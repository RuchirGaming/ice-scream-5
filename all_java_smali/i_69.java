package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.iab.omid.library.adcolony.Omid;
import com.iab.omid.library.adcolony.adsession.Partner;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.yodo1.mas.mediation.adcolony.BuildConfig;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class i implements com.adcolony.sdk.p.a {
    static final String W = "026ae9c9824b3e483fa6c71fa88f57ae27816141";
    static final String X = "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5";
    static String Y = "https://adc3-launch.adcolony.com/v4/launch";
    private static volatile String Z = "";
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private int N;
    private Application.ActivityLifecycleCallbacks Q;
    private boolean V;
    private com.adcolony.sdk.j a;
    private d0 b;
    private com.adcolony.sdk.q c;
    private n0 d;
    private com.adcolony.sdk.d e;
    private com.adcolony.sdk.o f;
    private com.adcolony.sdk.u g;
    private q0 h;
    private o0 i;
    private b0 j;
    private com.adcolony.sdk.n k;
    private g0 l;
    private com.adcolony.sdk.c m;
    private AdColonyAdView n;
    private AdColonyInterstitial o;
    private AdColonyRewardListener p;
    private AdColonyAppOptions r;
    private c0 s;
    private JSONObject t;
    private String w;
    private String x;
    private String y;
    private String z;
    private HashMap<String, AdColonyCustomMessageListener> q = new HashMap<>();
    private HashMap<String, AdColonyZone> u = new HashMap<>();
    private HashMap<Integer, u0> v = new HashMap<>();
    private String A = "";
    private int O = 1;
    private final int P = 120;
    private Partner R = null;
    private JSONObject S = new JSONObject();
    private long T = 500;
    private long U = 500;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            com.adcolony.sdk.x.b(jSONObjectB, "crc32", s0.a(com.adcolony.sdk.x.i(c0Var.b(), "data")));
            c0Var.a(jSONObjectB).d();
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            int iE = com.adcolony.sdk.x.e(c0Var.b(), "number");
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            com.adcolony.sdk.x.a(jSONObjectB, "uuids", s0.a(iE));
            c0Var.a(jSONObjectB).d();
        }
    }

    class c implements e0 {

        class a implements Runnable {
            final /* synthetic */ Context a;
            final /* synthetic */ c0 b;

            a(Context context, c0 c0Var) {
                this.a = context;
                this.b = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.a(this.a, this.b);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB != null) {
                try {
                    s0.b.execute(new a(contextB, c0Var));
                } catch (RejectedExecutionException e) {
                    new z.a().a("ADCController.configure queryAdvertisingId failed with error: " + e.toString()).a(z.j);
                }
            }
        }
    }

    class d implements e0 {
        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            m0 m0VarA = i.this.o().a();
            i.this.j().b(com.adcolony.sdk.x.i(c0Var.b(), MediationMetaData.KEY_VERSION));
            if (m0VarA != null) {
                m0VarA.e(i.this.j().j());
            }
        }
    }

    class e implements e0 {
        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.S = com.adcolony.sdk.x.g(c0Var.b(), "signals");
        }
    }

    class f implements e0 {

        class a implements ADCFunction.Consumer<com.adcolony.sdk.l.b> {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // com.adcolony.sdk.ADCFunction.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(com.adcolony.sdk.l.b bVar) {
                JSONObject jSONObjectB = com.adcolony.sdk.x.b();
                if (bVar != null) {
                    com.adcolony.sdk.x.a(jSONObjectB, "odt", bVar.c());
                }
                this.a.a(jSONObjectB).d();
            }
        }

        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (i.this.F()) {
                i0.d().a(new a(c0Var), i.this.e());
                return;
            }
            com.adcolony.sdk.l.b bVarC = i0.d().c();
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            if (bVarC != null) {
                com.adcolony.sdk.x.a(jSONObjectB, "odt", bVarC.c());
            }
            c0Var.a(jSONObjectB).d();
        }
    }

    class g implements e0 {
        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i0.d().a();
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextB = com.adcolony.sdk.a.b();
            if (!i.this.M && contextB != null) {
                try {
                    Omid.activate(contextB.getApplicationContext());
                    i.this.M = true;
                } catch (IllegalArgumentException unused) {
                    new z.a().a("IllegalArgumentException when activating Omid").a(z.j);
                    i.this.M = false;
                }
            }
            if (i.this.M && i.this.R == null) {
                try {
                    i.this.R = Partner.createPartner("AdColony", BuildConfig.SDK_VERSION_NAME);
                } catch (IllegalArgumentException unused2) {
                    new z.a().a("IllegalArgumentException when creating Omid Partner").a(z.j);
                    i.this.M = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adcolony.sdk.i$i, reason: collision with other inner class name */
    class RunnableC0012i implements Runnable {
        RunnableC0012i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            com.adcolony.sdk.x.a(jSONObjectB, "url", i.Y);
            com.adcolony.sdk.x.a(jSONObjectB, "content_type", "application/json");
            com.adcolony.sdk.x.a(jSONObjectB, AppLovinEventTypes.USER_VIEWED_CONTENT, s0.a(i.this.j().a(2000L)).toString());
            i.this.c.a(new com.adcolony.sdk.p(new c0("WebServices.post", 0, jSONObjectB), i.this));
        }
    }

    class j implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ boolean b;
        final /* synthetic */ c0 c;

        j(Context context, boolean z, c0 c0Var) {
            this.a = context;
            this.b = z;
            this.c = c0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            u0 u0Var = new u0(this.a.getApplicationContext(), i.this.b.d(), this.b);
            u0Var.a(true, this.c);
            i.this.v.put(Integer.valueOf(u0Var.d()), u0Var);
        }
    }

    class k implements com.adcolony.sdk.s.c {
        k() {
        }

        @Override // com.adcolony.sdk.s.c
        public void a() {
            i0.d().e();
        }
    }

    class l implements Runnable {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.adcolony.sdk.a.c().w().e()) {
                    i.this.I();
                }
            }
        }

        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new Handler().postDelayed(new a(), i.this.O * 1000);
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.J();
        }
    }

    class n implements Runnable {
        final /* synthetic */ u0 a;

        n(u0 u0Var) {
            this.a = u0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            u0 u0Var = this.a;
            if (u0Var == null || !u0Var.y()) {
                return;
            }
            this.a.loadUrl("about:blank");
            this.a.clearCache(true);
            this.a.removeAllViews();
            this.a.a(true);
            this.a.destroy();
        }
    }

    class o implements ADCFunction.Consumer<h0> {
        o() {
        }

        @Override // com.adcolony.sdk.ADCFunction.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(h0 h0Var) {
            i0.d().a(h0Var);
        }
    }

    class p implements Runnable {
        final /* synthetic */ c0 a;

        p(c0 c0Var) {
            this.a = c0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.p.onReward(new AdColonyReward(this.a));
        }
    }

    class q implements Application.ActivityLifecycleCallbacks {
        private final Set<Integer> a = new HashSet();

        q() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!i.this.d.e()) {
                i.this.d.c(true);
            }
            com.adcolony.sdk.a.a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            com.adcolony.sdk.a.d = false;
            i.this.d.d(false);
            i.this.d.e(true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ScheduledExecutorService scheduledExecutorService;
            this.a.add(Integer.valueOf(activity.hashCode()));
            com.adcolony.sdk.a.d = true;
            com.adcolony.sdk.a.a(activity);
            m0 m0VarA = i.this.o().a();
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB == null || !i.this.d.d() || !(contextB instanceof com.adcolony.sdk.b) || ((com.adcolony.sdk.b) contextB).e) {
                com.adcolony.sdk.a.a(activity);
                if (i.this.s != null) {
                    i.this.s.a(i.this.s.b()).d();
                    i.this.s = null;
                }
                i.this.C = false;
                i.this.d.d(true);
                i.this.d.e(true);
                i.this.d.g(false);
                if (i.this.F && !i.this.d.e()) {
                    i.this.d.c(true);
                }
                i.this.f.c();
                if (m0VarA == null || (scheduledExecutorService = m0VarA.b) == null || scheduledExecutorService.isShutdown() || m0VarA.b.isTerminated()) {
                    AdColony.a(activity, com.adcolony.sdk.a.c().r);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            i.this.d.f(true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.a.remove(Integer.valueOf(activity.hashCode()));
            if (this.a.isEmpty()) {
                i.this.d.f(false);
            }
        }
    }

    class r implements e0 {
        r() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.c(c0Var);
        }
    }

    class s implements e0 {
        s() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.a(c0Var);
        }
    }

    class t implements e0 {
        t() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            m0 m0VarA = i.this.o().a();
            i.this.E = true;
            if (i.this.K) {
                JSONObject jSONObjectB = com.adcolony.sdk.x.b();
                JSONObject jSONObjectB2 = com.adcolony.sdk.x.b();
                com.adcolony.sdk.x.a(jSONObjectB2, TapjoyConstants.TJC_APP_VERSION_NAME, s0.c());
                com.adcolony.sdk.x.a(jSONObjectB, "app_bundle_info", jSONObjectB2);
                new c0("AdColony.on_update", 1, jSONObjectB).d();
                i.this.K = false;
            }
            if (i.this.L) {
                new c0("AdColony.on_install", 1).d();
            }
            if (m0VarA != null) {
                m0VarA.f(com.adcolony.sdk.x.i(c0Var.b(), "app_session_id"));
            }
            if (AdColonyEventTracker.a()) {
                AdColonyEventTracker.b();
            }
            int iA = com.adcolony.sdk.x.a(c0Var.b(), "concurrent_requests", 4);
            if (iA != i.this.c.a()) {
                i.this.c.a(iA);
            }
            i.this.K();
        }
    }

    class u implements e0 {
        u() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.b(c0Var);
        }
    }

    class v implements e0 {
        v() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.e(c0Var);
        }
    }

    class w implements e0 {
        w() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.f(c0Var);
        }
    }

    class x implements e0 {
        x() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i.this.a(true, true);
        }
    }

    class y implements e0 {
        y() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            com.adcolony.sdk.x.a(jSONObjectB, "sha1", s0.b(com.adcolony.sdk.x.i(c0Var.b(), "data")));
            c0Var.a(jSONObjectB).d();
        }
    }

    i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        new Thread(new RunnableC0012i()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J() {
        this.b.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        JSONObject jSONObjectB = com.adcolony.sdk.x.b();
        com.adcolony.sdk.x.a(jSONObjectB, "type", "AdColony.on_configuration_completed");
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = B().keySet().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        JSONObject jSONObjectB2 = com.adcolony.sdk.x.b();
        com.adcolony.sdk.x.a(jSONObjectB2, AdColonyAdapterUtils.KEY_ZONE_IDS, jSONArray);
        com.adcolony.sdk.x.a(jSONObjectB, TJAdUnitConstants.String.MESSAGE, jSONObjectB2);
        new c0("CustomMessage.controller_send", 0, jSONObjectB).d();
    }

    private void L() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null || this.Q != null || Build.VERSION.SDK_INT <= 14) {
            return;
        }
        this.Q = new q();
        (contextB instanceof Application ? (Application) contextB : ((Activity) contextB).getApplication()).registerActivityLifecycleCallbacks(this.Q);
    }

    private void M() {
        if (!com.adcolony.sdk.a.c().w().e()) {
            new z.a().a("Max launch server download attempts hit, or AdColony is no longer").a(" active.").a(z.h);
            return;
        }
        int i = this.N + 1;
        this.N = i;
        this.O = Math.min(this.O * i, 120);
        s0.a(new l());
    }

    HashMap<Integer, u0> A() {
        return this.v;
    }

    HashMap<String, AdColonyZone> B() {
        return this.u;
    }

    boolean C() {
        return this.r != null;
    }

    boolean D() {
        return this.C;
    }

    boolean E() {
        return this.D;
    }

    boolean F() {
        return this.V;
    }

    boolean G() {
        return this.E;
    }

    boolean H() {
        return this.B;
    }

    String r() {
        return this.w;
    }

    Partner s() {
        return this.R;
    }

    AdColonyAppOptions t() {
        if (this.r == null) {
            this.r = new AdColonyAppOptions();
        }
        return this.r;
    }

    String u() {
        return Z;
    }

    AdColonyRewardListener v() {
        return this.p;
    }

    n0 w() {
        if (this.d == null) {
            n0 n0Var = new n0();
            this.d = n0Var;
            n0Var.c();
        }
        return this.d;
    }

    long x() {
        return this.T;
    }

    o0 y() {
        if (this.i == null) {
            o0 o0Var = new o0();
            this.i = o0Var;
            o0Var.e();
        }
        return this.i;
    }

    q0 z() {
        if (this.h == null) {
            q0 q0Var = new q0();
            this.h = q0Var;
            q0Var.a();
        }
        return this.h;
    }

    AdColonyAdView g() {
        return this.n;
    }

    com.adcolony.sdk.c h() {
        return this.m;
    }

    HashMap<String, AdColonyCustomMessageListener> i() {
        return this.q;
    }

    com.adcolony.sdk.n j() {
        if (this.k == null) {
            com.adcolony.sdk.n nVar = new com.adcolony.sdk.n();
            this.k = nVar;
            nVar.I();
        }
        return this.k;
    }

    com.adcolony.sdk.o k() {
        if (this.f == null) {
            this.f = new com.adcolony.sdk.o();
        }
        return this.f;
    }

    com.adcolony.sdk.q l() {
        if (this.c == null) {
            this.c = new com.adcolony.sdk.q();
        }
        return this.c;
    }

    com.adcolony.sdk.u m() {
        if (this.g == null) {
            com.adcolony.sdk.u uVar = new com.adcolony.sdk.u();
            this.g = uVar;
            uVar.b();
        }
        return this.g;
    }

    JSONObject n() {
        return this.t;
    }

    b0 o() {
        if (this.j == null) {
            b0 b0Var = new b0();
            this.j = b0Var;
            b0Var.b();
        }
        return this.j;
    }

    d0 p() {
        if (this.b == null) {
            d0 d0Var = new d0();
            this.b = d0Var;
            d0Var.a();
        }
        return this.b;
    }

    g0 q() {
        if (this.l == null) {
            this.l = new g0();
        }
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(c0 c0Var) {
        if (this.p == null) {
            return false;
        }
        s0.a(new p(c0Var));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(c0 c0Var) {
        AdColonyZone adColonyZone;
        if (this.D) {
            return;
        }
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "zone_id");
        if (this.u.containsKey(strI)) {
            adColonyZone = this.u.get(strI);
        } else {
            AdColonyZone adColonyZone2 = new AdColonyZone(strI);
            this.u.put(strI, adColonyZone2);
            adColonyZone = adColonyZone2;
        }
        adColonyZone.a(c0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(c0 c0Var) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        try {
            int iE = c0Var.b().has("id") ? com.adcolony.sdk.x.e(c0Var.b(), "id") : 0;
            if (iE <= 0) {
                iE = this.b.d();
            }
            a(iE);
            s0.a(new j(contextB, com.adcolony.sdk.x.c(c0Var.b(), "is_display_module"), c0Var));
            return true;
        } catch (RuntimeException e2) {
            new z.a().a(e2.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(z.i);
            AdColony.disable();
            return false;
        }
    }

    void b(boolean z) {
        this.D = z;
    }

    String d() {
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c0 c0Var) {
        JSONObject jSONObjectB = this.r.b();
        com.adcolony.sdk.x.a(jSONObjectB, "app_id", this.r.a());
        com.adcolony.sdk.x.a(jSONObjectB, AdColonyAdapterUtils.KEY_ZONE_IDS, this.r.d());
        JSONObject jSONObjectB2 = com.adcolony.sdk.x.b();
        com.adcolony.sdk.x.a(jSONObjectB2, "options", jSONObjectB);
        c0Var.a(jSONObjectB2).d();
    }

    void d(c0 c0Var) {
        this.s = c0Var;
    }

    void e(boolean z) {
        this.B = z;
    }

    void d(boolean z) {
        this.F = z;
    }

    long e() {
        return this.U;
    }

    Context a() {
        return com.adcolony.sdk.a.b();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x00f8  */
    void a(AdColonyAppOptions adColonyAppOptions, boolean z) {
        boolean z2;
        this.D = z;
        this.r = adColonyAppOptions;
        this.b = new d0();
        this.a = new com.adcolony.sdk.j();
        com.adcolony.sdk.n nVar = new com.adcolony.sdk.n();
        this.k = nVar;
        nVar.I();
        com.adcolony.sdk.q qVar = new com.adcolony.sdk.q();
        this.c = qVar;
        qVar.b();
        n0 n0Var = new n0();
        this.d = n0Var;
        n0Var.c();
        com.adcolony.sdk.d dVar = new com.adcolony.sdk.d();
        this.e = dVar;
        dVar.e();
        this.f = new com.adcolony.sdk.o();
        com.adcolony.sdk.u uVar = new com.adcolony.sdk.u();
        this.g = uVar;
        uVar.b();
        b0 b0Var = new b0();
        this.j = b0Var;
        b0Var.b();
        o0 o0Var = new o0();
        this.i = o0Var;
        o0Var.e();
        q0 q0Var = new q0();
        this.h = q0Var;
        q0Var.a();
        g0 g0Var = new g0();
        this.l = g0Var;
        this.w = g0Var.a();
        AdColony.a(com.adcolony.sdk.a.b(), adColonyAppOptions);
        if (!z) {
            this.H = new File(this.i.a() + W).exists();
            boolean zExists = new File(this.i.a() + X).exists();
            this.I = zExists;
            if (this.H && zExists) {
                if (com.adcolony.sdk.x.i(com.adcolony.sdk.x.c(this.i.a() + W), GeneralPropertiesWorker.SDK_VERSION).equals(this.k.D())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            this.G = z2;
            com.adcolony.sdk.s.b().a(new k());
            if (this.H) {
                JSONObject jSONObjectC = com.adcolony.sdk.x.c(this.i.a() + W);
                this.t = jSONObjectC;
                b(jSONObjectC);
            }
            a(this.G);
            L();
        }
        com.adcolony.sdk.a.a("Module.load", new r());
        com.adcolony.sdk.a.a("Module.unload", new s());
        com.adcolony.sdk.a.a("AdColony.on_configured", new t());
        com.adcolony.sdk.a.a("AdColony.get_app_info", new u());
        com.adcolony.sdk.a.a("AdColony.v4vc_reward", new v());
        com.adcolony.sdk.a.a("AdColony.zone_info", new w());
        com.adcolony.sdk.a.a("AdColony.probe_launch_server", new x());
        com.adcolony.sdk.a.a("Crypto.sha1", new y());
        com.adcolony.sdk.a.a("Crypto.crc32", new a());
        com.adcolony.sdk.a.a("Crypto.uuid", new b());
        com.adcolony.sdk.a.a("Device.query_advertiser_info", new c());
        com.adcolony.sdk.a.a("AdColony.controller_version", new d());
        com.adcolony.sdk.a.a("AdColony.provide_signals", new e());
        com.adcolony.sdk.a.a("AdColony.odt_calculate", new f());
        com.adcolony.sdk.a.a("AdColony.odt_cache", new g());
        int iA = s0.a(this.i);
        this.K = iA == 1;
        this.L = iA == 2;
        s0.a(new h());
    }

    private void b(JSONObject jSONObject) {
        if (!u0.O) {
            JSONObject jSONObjectG = com.adcolony.sdk.x.g(jSONObject, "logging");
            b0.n = com.adcolony.sdk.x.a(jSONObjectG, "send_level", 1);
            b0.e = com.adcolony.sdk.x.c(jSONObjectG, "log_private");
            b0.m = com.adcolony.sdk.x.a(jSONObjectG, "print_level", 3);
            this.j.b(com.adcolony.sdk.x.b(jSONObjectG, "modules"));
        }
        JSONObject jSONObjectG2 = com.adcolony.sdk.x.g(jSONObject, "metadata");
        j().a(jSONObjectG2);
        w().a(com.adcolony.sdk.x.e(jSONObjectG2, "session_timeout"));
        this.A = com.adcolony.sdk.x.i(com.adcolony.sdk.x.g(jSONObject, "controller"), MediationMetaData.KEY_VERSION);
        this.T = com.adcolony.sdk.x.a(jSONObjectG2, "signals_timeout", this.T);
        this.U = com.adcolony.sdk.x.a(jSONObjectG2, "calculate_odt_timeout", this.U);
        this.V = com.adcolony.sdk.x.a(jSONObjectG2, "async_odt_query", this.V);
        com.adcolony.sdk.s.b().a(jSONObjectG2.optJSONObject("odt_config"), new o());
    }

    AdColonyInterstitial f() {
        return this.o;
    }

    void b(AdColonyAppOptions adColonyAppOptions) {
        this.r = adColonyAppOptions;
    }

    com.adcolony.sdk.d b() {
        if (this.e == null) {
            com.adcolony.sdk.d dVar = new com.adcolony.sdk.d();
            this.e = dVar;
            dVar.e();
        }
        return this.e;
    }

    void b(String str) {
        this.w = str;
    }

    private boolean c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            try {
                JSONObject jSONObjectG = com.adcolony.sdk.x.g(jSONObject, "controller");
                this.x = com.adcolony.sdk.x.i(jSONObjectG, "url");
                this.y = com.adcolony.sdk.x.i(jSONObjectG, "sha1");
                this.z = com.adcolony.sdk.x.i(jSONObject, "status");
                Z = com.adcolony.sdk.x.i(jSONObject, "pie");
                if (AdColonyEventTracker.a()) {
                    AdColonyEventTracker.b();
                }
                b(jSONObject);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            new File(this.i.a() + W).delete();
        }
        if (this.z.equals("disable") && !u0.O) {
            try {
                new File(this.i.a() + X).delete();
            } catch (Exception unused3) {
            }
            new z.a().a("Launch server response with disabled status. Disabling AdColony ").a("until next launch.").a(z.h);
            AdColony.disable();
            return false;
        }
        if ((!this.x.equals("") && !this.z.equals("")) || u0.O) {
            return true;
        }
        new z.a().a("Missing controller status or URL. Disabling AdColony until next ").a("launch.").a(z.j);
        return false;
    }

    void c(boolean z) {
        this.C = z;
    }

    JSONObject c() {
        return this.S;
    }

    private boolean a(boolean z) {
        return a(z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, boolean z2) {
        if (!com.adcolony.sdk.a.d()) {
            return false;
        }
        this.J = z2;
        this.G = z;
        if (z && !z2 && !J()) {
            return false;
        }
        I();
        return true;
    }

    private boolean a(JSONObject jSONObject) {
        if (!this.G) {
            return true;
        }
        JSONObject jSONObject2 = this.t;
        if (jSONObject2 != null && com.adcolony.sdk.x.i(com.adcolony.sdk.x.g(jSONObject2, "controller"), "sha1").equals(com.adcolony.sdk.x.i(com.adcolony.sdk.x.g(jSONObject, "controller"), "sha1"))) {
            return false;
        }
        new z.a().a("Controller sha1 does not match, downloading new controller.").a(z.h);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c0 c0Var) {
        a(com.adcolony.sdk.x.e(c0Var.b(), "id"));
    }

    @Override // com.adcolony.sdk.p.a
    public void a(com.adcolony.sdk.p pVar, c0 c0Var, Map<String, List<String>> map) {
        if (pVar.n.equals(Y)) {
            if (pVar.p) {
                JSONObject jSONObjectA = com.adcolony.sdk.x.a(pVar.o, "Parsing launch response");
                com.adcolony.sdk.x.a(jSONObjectA, GeneralPropertiesWorker.SDK_VERSION, j().D());
                com.adcolony.sdk.x.j(jSONObjectA, this.i.a() + W);
                if (!c(jSONObjectA)) {
                    if (this.G) {
                        return;
                    }
                    new z.a().a("Incomplete or disabled launch server response. ").a("Disabling AdColony until next launch.").a(z.i);
                    b(true);
                    return;
                }
                if (a(jSONObjectA)) {
                    JSONObject jSONObjectB = com.adcolony.sdk.x.b();
                    com.adcolony.sdk.x.a(jSONObjectB, "url", this.x);
                    com.adcolony.sdk.x.a(jSONObjectB, "filepath", this.i.a() + X);
                    this.c.a(new com.adcolony.sdk.p(new c0("WebServices.download", 0, jSONObjectB), this));
                }
                this.t = jSONObjectA;
                return;
            }
            M();
            return;
        }
        if (pVar.n.equals(this.x)) {
            if (!a(this.y) && !u0.O) {
                new z.a().a("Downloaded controller sha1 does not match, retrying.").a(z.g);
                M();
            } else {
                if (this.G || this.J) {
                    return;
                }
                s0.a(new m());
            }
        }
    }

    private boolean a(String str) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        File file = new File(contextB.getFilesDir().getAbsolutePath() + "/adc3/" + X);
        if (file.exists()) {
            return s0.a(str, file);
        }
        return false;
    }

    boolean a(Context context, c0 c0Var) {
        boolean zD;
        if (context == null) {
            return false;
        }
        String strC = "";
        AdvertisingIdClient.Info advertisingIdInfo = null;
        m0 m0VarA = o().a();
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
        } catch (Exception e2) {
            e2.printStackTrace();
            if (!Build.MANUFACTURER.equals("Amazon")) {
                new z.a().a("Advertising ID is not available. Collecting Android ID instead of").a(" Advertising ID.").a(z.g);
                return false;
            }
            strC = j().c();
            zD = j().d();
        } catch (NoClassDefFoundError unused) {
            new z.a().a("Google Play Services ads dependencies are missing. Collecting ").a("Android ID instead of Advertising ID.").a(z.g);
            return false;
        } catch (NoSuchMethodError unused2) {
            new z.a().a("Google Play Services is out of date, please update to GPS 4.0+. ").a("Collecting Android ID instead of Advertising ID.").a(z.g);
        }
        zD = false;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && advertisingIdInfo == null) {
            return false;
        }
        if (!str.equals("Amazon")) {
            strC = advertisingIdInfo.getId();
            zD = advertisingIdInfo.isLimitAdTrackingEnabled();
        }
        j().a(strC);
        if (m0VarA != null) {
            m0VarA.e.put(TokenConstants.ADVERTISING_ID, j().b());
        }
        j().b(zD);
        j().a(true);
        if (c0Var != null) {
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            com.adcolony.sdk.x.a(jSONObjectB, "advertiser_id", j().b());
            com.adcolony.sdk.x.b(jSONObjectB, "limit_ad_tracking", j().v());
            c0Var.a(jSONObjectB).d();
        }
        return true;
    }

    void a(AdColonyAppOptions adColonyAppOptions) {
        synchronized (this.e.a()) {
            Iterator<Map.Entry<String, AdColonyInterstitial>> it = this.e.a().entrySet().iterator();
            while (it.hasNext()) {
                AdColonyInterstitial value = it.next().getValue();
                AdColonyInterstitialListener listener = value.getListener();
                value.a(true);
                if (listener != null) {
                    listener.onExpiring(value);
                }
            }
            this.e.a().clear();
        }
        this.E = false;
        AdColony.a(com.adcolony.sdk.a.b(), adColonyAppOptions);
        a(1);
        this.u.clear();
        this.r = adColonyAppOptions;
        this.b.a();
        a(true, true);
    }

    boolean a(int i) {
        f0 f0VarA = this.b.a(i);
        u0 u0VarRemove = this.v.remove(Integer.valueOf(i));
        boolean z = false;
        if (f0VarA == null) {
            return false;
        }
        if (u0VarRemove != null && u0VarRemove.z()) {
            z = true;
        }
        n nVar = new n(u0VarRemove);
        if (z) {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            new Handler().postDelayed(nVar, 1000L);
        } else {
            nVar.run();
        }
        return true;
    }

    void a(AdColonyRewardListener adColonyRewardListener) {
        this.p = adColonyRewardListener;
    }

    void a(com.adcolony.sdk.c cVar) {
        this.m = cVar;
    }

    void a(AdColonyAdView adColonyAdView) {
        this.n = adColonyAdView;
    }

    void a(AdColonyInterstitial adColonyInterstitial) {
        this.o = adColonyInterstitial;
    }
}
