package com.adcolony.sdk;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TapjoyConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class d {
    private HashMap<String, com.adcolony.sdk.c> a;
    private ConcurrentHashMap<String, AdColonyInterstitial> b;
    private HashMap<String, AdColonyAdViewListener> c;
    private HashMap<String, AdColonyAdView> d;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.a(c0Var);
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.e(c0Var);
        }
    }

    class c implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) d.this.b.get(com.adcolony.sdk.x.i(this.a.b(), "id"));
                if (adColonyInterstitial == null || adColonyInterstitial.getListener() == null) {
                    return;
                }
                adColonyInterstitial.getListener().onAudioStopped(adColonyInterstitial);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            s0.a(new a(c0Var));
        }
    }

    /* JADX INFO: renamed from: com.adcolony.sdk.d$d, reason: collision with other inner class name */
    class C0010d implements e0 {

        /* JADX INFO: renamed from: com.adcolony.sdk.d$d$a */
        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) d.this.b.get(com.adcolony.sdk.x.i(this.a.b(), "id"));
                if (adColonyInterstitial == null || adColonyInterstitial.getListener() == null) {
                    return;
                }
                adColonyInterstitial.getListener().onAudioStarted(adColonyInterstitial);
            }
        }

        C0010d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            s0.a(new a(c0Var));
        }
    }

    class e implements e0 {
        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.i(c0Var);
        }
    }

    class f implements e0 {
        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.h(c0Var);
        }
    }

    class g implements e0 {
        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.g(c0Var);
        }
    }

    class h implements e0 {
        h() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            JSONObject jSONObjectB = com.adcolony.sdk.x.b();
            com.adcolony.sdk.x.b(jSONObjectB, BannerJSAdapter.SUCCESS, true);
            c0Var.a(jSONObjectB).d();
        }
    }

    class i implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c0 c0Var = this.a;
                c0Var.a(c0Var.b()).d();
            }
        }

        i() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            s0.a(new a(c0Var));
        }
    }

    class j implements e0 {
        j() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            i0.d().a(c0Var);
        }
    }

    class k implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ c0 b;
        final /* synthetic */ AdColonyAdViewListener c;
        final /* synthetic */ String d;

        k(Context context, c0 c0Var, AdColonyAdViewListener adColonyAdViewListener, String str) {
            this.a = context;
            this.b = c0Var;
            this.c = adColonyAdViewListener;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyAdView adColonyAdView = new AdColonyAdView(this.a, this.b, this.c);
            d.this.d.put(this.d, adColonyAdView);
            adColonyAdView.setOmidManager(this.c.b());
            adColonyAdView.d();
            this.c.a((j0) null);
            this.c.onRequestFilled(adColonyAdView);
        }
    }

    class l implements Runnable {
        final /* synthetic */ AdColonyInterstitial a;
        final /* synthetic */ AdColonyInterstitialListener b;

        l(AdColonyInterstitial adColonyInterstitial, AdColonyInterstitialListener adColonyInterstitialListener) {
            this.a = adColonyInterstitial;
            this.b = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(true);
            this.b.onExpiring(this.a);
            com.adcolony.sdk.o oVarK = com.adcolony.sdk.a.c().k();
            if (oVarK.a() != null) {
                oVarK.a().dismiss();
                oVarK.a((AlertDialog) null);
            }
        }
    }

    class m implements Runnable {
        final /* synthetic */ AdColonyInterstitial a;
        final /* synthetic */ c0 b;
        final /* synthetic */ AdColonyInterstitialListener c;

        m(AdColonyInterstitial adColonyInterstitial, c0 c0Var, AdColonyInterstitialListener adColonyInterstitialListener) {
            this.a = adColonyInterstitial;
            this.b = c0Var;
            this.c = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.f() == null) {
                this.a.a(com.adcolony.sdk.x.g(this.b.b(), "iab"));
            }
            this.a.a(com.adcolony.sdk.x.i(this.b.b(), "ad_id"));
            this.a.c(com.adcolony.sdk.x.i(this.b.b(), "creative_id"));
            j0 j0VarF = this.a.f();
            if (j0VarF != null && j0VarF.d() != 2) {
                try {
                    j0VarF.a();
                } catch (IllegalArgumentException unused) {
                    new z.a().a("IllegalArgumentException when creating omid session").a(z.j);
                }
            }
            this.c.onRequestFilled(this.a);
        }
    }

    class n implements Runnable {
        final /* synthetic */ AdColonyInterstitial a;
        final /* synthetic */ AdColonyInterstitialListener b;

        n(AdColonyInterstitial adColonyInterstitial, AdColonyInterstitialListener adColonyInterstitialListener) {
            this.a = adColonyInterstitial;
            this.b = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyZone adColonyZone = com.adcolony.sdk.a.c().B().get(this.a.getZoneID());
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(this.a.getZoneID());
                adColonyZone.c(6);
            }
            this.b.onRequestNotFilled(adColonyZone);
        }
    }

    class o implements Runnable {
        final /* synthetic */ AdColonyInterstitialListener a;
        final /* synthetic */ AdColonyInterstitial b;

        o(AdColonyInterstitialListener adColonyInterstitialListener, AdColonyInterstitial adColonyInterstitial) {
            this.a = adColonyInterstitialListener;
            this.b = adColonyInterstitial;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.a.c().e(false);
            this.a.onClosed(this.b);
        }
    }

    class p implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ u0 b;
        final /* synthetic */ com.adcolony.sdk.c c;

        p(String str, u0 u0Var, com.adcolony.sdk.c cVar) {
            this.a = str;
            this.b = u0Var;
            this.c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdColonyInterstitial adColonyInterstitial = d.this.a().get(this.a);
                AdColonyAdView adColonyAdView = d.this.b().get(this.a);
                j0 j0VarF = adColonyInterstitial == null ? null : adColonyInterstitial.f();
                if (j0VarF == null && adColonyAdView != null) {
                    j0VarF = adColonyAdView.getOmidManager();
                }
                int iD = j0VarF == null ? -1 : j0VarF.d();
                if (j0VarF == null || iD != 2) {
                    return;
                }
                j0VarF.a(this.b);
                j0VarF.a(this.c);
            } catch (IllegalArgumentException unused) {
                new z.a().a("IllegalArgumentException when creating omid session").a(z.j);
            }
        }
    }

    class q implements Runnable {
        final /* synthetic */ com.adcolony.sdk.c a;

        q(com.adcolony.sdk.c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.a.i().size(); i++) {
                com.adcolony.sdk.a.b(this.a.j().get(i), this.a.i().get(i));
            }
            this.a.j().clear();
            this.a.i().clear();
            this.a.removeAllViews();
            com.adcolony.sdk.c cVar = this.a;
            cVar.z = null;
            cVar.y = null;
            for (u0 u0Var : cVar.n().values()) {
                if (!u0Var.y()) {
                    int iC = u0Var.c();
                    if (iC <= 0) {
                        iC = u0Var.d();
                    }
                    com.adcolony.sdk.a.c().a(iC);
                    u0Var.loadUrl("about:blank");
                    u0Var.clearCache(true);
                    u0Var.removeAllViews();
                    u0Var.a(true);
                }
            }
            for (t0 t0Var : this.a.m().values()) {
                t0Var.j();
                t0Var.k();
            }
            this.a.m().clear();
            this.a.l().clear();
            this.a.n().clear();
            this.a.h().clear();
            this.a.e().clear();
            this.a.f().clear();
            this.a.g().clear();
            this.a.m = true;
        }
    }

    class r implements Runnable {
        final /* synthetic */ AdColonyAdViewListener a;

        r(AdColonyAdViewListener adColonyAdViewListener) {
            this.a = adColonyAdViewListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strC = this.a.c();
            AdColonyZone adColonyZone = com.adcolony.sdk.a.c().B().get(strC);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(strC);
                adColonyZone.c(6);
            }
            this.a.onRequestNotFilled(adColonyZone);
        }
    }

    class s implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.c(this.a);
            }
        }

        s() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            s0.a(new a(c0Var));
        }
    }

    class t implements e0 {

        class a implements Runnable {
            final /* synthetic */ c0 a;

            a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.d(this.a);
            }
        }

        t() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            s0.a(new a(c0Var));
        }
    }

    class u implements e0 {
        u() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.k(c0Var);
        }
    }

    class v implements e0 {
        v() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.j(c0Var);
        }
    }

    class w implements e0 {
        w() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.f(c0Var);
        }
    }

    class x implements e0 {
        x() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.l(c0Var);
        }
    }

    class y implements e0 {
        y() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            d.this.b(c0Var);
        }
    }

    d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(c0 c0Var) {
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "id");
        JSONObject jSONObjectB = com.adcolony.sdk.x.b();
        com.adcolony.sdk.x.a(jSONObjectB, "id", strI);
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            com.adcolony.sdk.x.b(jSONObjectB, "has_audio", false);
            c0Var.a(jSONObjectB).d();
            return false;
        }
        boolean zB = s0.b(s0.a(contextB));
        double dA = s0.a(s0.a(contextB));
        com.adcolony.sdk.x.b(jSONObjectB, "has_audio", zB);
        com.adcolony.sdk.x.a(jSONObjectB, TapjoyConstants.TJC_VOLUME, dA);
        c0Var.a(jSONObjectB).d();
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strC = c0Var.c();
        String strI = com.adcolony.sdk.x.i(jSONObjectB, "ad_session_id");
        int iE = com.adcolony.sdk.x.e(jSONObjectB, "view_id");
        com.adcolony.sdk.c cVar = this.a.get(strI);
        if (cVar == null) {
            a(strC, strI);
            return false;
        }
        View view = cVar.e().get(Integer.valueOf(iE));
        if (view != null) {
            cVar.removeView(view);
            cVar.addView(view, view.getLayoutParams());
            return true;
        }
        a(strC, "" + iE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strC = c0Var.c();
        String strI = com.adcolony.sdk.x.i(jSONObjectB, "ad_session_id");
        int iE = com.adcolony.sdk.x.e(jSONObjectB, "view_id");
        com.adcolony.sdk.c cVar = this.a.get(strI);
        if (cVar == null) {
            a(strC, strI);
            return false;
        }
        View view = cVar.e().get(Integer.valueOf(iE));
        if (view != null) {
            view.bringToFront();
            return true;
        }
        a(strC, "" + iE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = com.adcolony.sdk.x.i(jSONObjectB, "id");
        AdColonyInterstitial adColonyInterstitial = this.b.get(strI);
        AdColonyAdView adColonyAdView = this.d.get(strI);
        int iA = com.adcolony.sdk.x.a(jSONObjectB, "orientation", -1);
        boolean z = adColonyAdView != null;
        if (adColonyInterstitial == null && !z) {
            a(c0Var.c(), strI);
            return false;
        }
        com.adcolony.sdk.x.a(com.adcolony.sdk.x.b(), "id", strI);
        if (adColonyInterstitial != null) {
            adColonyInterstitial.a(iA);
            adColonyInterstitial.j();
        }
        return true;
    }

    boolean h(c0 c0Var) {
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "id");
        AdColonyInterstitial adColonyInterstitialRemove = this.b.remove(strI);
        AdColonyInterstitialListener listener = adColonyInterstitialRemove == null ? null : adColonyInterstitialRemove.getListener();
        if (listener == null) {
            a(c0Var.c(), strI);
            return false;
        }
        if (!com.adcolony.sdk.a.d()) {
            return false;
        }
        s0.a(new n(adColonyInterstitialRemove, listener));
        return true;
    }

    boolean i(c0 c0Var) {
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "id");
        AdColonyInterstitial adColonyInterstitial = this.b.get(strI);
        AdColonyInterstitialListener listener = adColonyInterstitial == null ? null : adColonyInterstitial.getListener();
        if (listener == null) {
            a(c0Var.c(), strI);
            return false;
        }
        if (!com.adcolony.sdk.a.d()) {
            return false;
        }
        s0.a(new m(adColonyInterstitial, c0Var, listener));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(c0 c0Var) {
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "ad_session_id");
        com.adcolony.sdk.c cVar = this.a.get(strI);
        if (cVar == null) {
            a(c0Var.c(), strI);
            return false;
        }
        a(cVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        int iE = com.adcolony.sdk.x.e(jSONObjectB, "status");
        if (iE == 5 || iE == 1 || iE == 0 || iE == 6) {
            return false;
        }
        String strI = com.adcolony.sdk.x.i(jSONObjectB, "id");
        AdColonyInterstitial adColonyInterstitialRemove = this.b.remove(strI);
        AdColonyInterstitialListener listener = adColonyInterstitialRemove == null ? null : adColonyInterstitialRemove.getListener();
        if (listener == null) {
            a(c0Var.c(), strI);
            return false;
        }
        s0.a(new o(listener, adColonyInterstitialRemove));
        adColonyInterstitialRemove.a((com.adcolony.sdk.c) null);
        return true;
    }

    boolean c(c0 c0Var) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        JSONObject jSONObjectB = c0Var.b();
        String strI = com.adcolony.sdk.x.i(jSONObjectB, "ad_session_id");
        com.adcolony.sdk.c cVar = new com.adcolony.sdk.c(contextB.getApplicationContext(), strI);
        cVar.j(c0Var);
        this.a.put(strI, cVar);
        if (com.adcolony.sdk.x.e(jSONObjectB, "width") == 0) {
            AdColonyInterstitial adColonyInterstitial = this.b.get(strI);
            if (adColonyInterstitial == null) {
                a(c0Var.c(), strI);
                return false;
            }
            adColonyInterstitial.a(cVar);
        } else {
            cVar.b(false);
        }
        JSONObject jSONObjectB2 = com.adcolony.sdk.x.b();
        com.adcolony.sdk.x.b(jSONObjectB2, BannerJSAdapter.SUCCESS, true);
        c0Var.a(jSONObjectB2).d();
        return true;
    }

    void e() {
        this.a = new HashMap<>();
        this.b = new ConcurrentHashMap<>();
        this.c = new HashMap<>();
        this.d = new HashMap<>();
        com.adcolony.sdk.a.a("AdContainer.create", new s());
        com.adcolony.sdk.a.a("AdContainer.destroy", new t());
        com.adcolony.sdk.a.a("AdContainer.move_view_to_index", new u());
        com.adcolony.sdk.a.a("AdContainer.move_view_to_front", new v());
        com.adcolony.sdk.a.a("AdSession.finish_fullscreen_ad", new w());
        com.adcolony.sdk.a.a("AdSession.start_fullscreen_ad", new x());
        com.adcolony.sdk.a.a("AdSession.ad_view_available", new y());
        com.adcolony.sdk.a.a("AdSession.ad_view_unavailable", new a());
        com.adcolony.sdk.a.a("AdSession.expiring", new b());
        com.adcolony.sdk.a.a("AdSession.audio_stopped", new c());
        com.adcolony.sdk.a.a("AdSession.audio_started", new C0010d());
        com.adcolony.sdk.a.a("AdSession.interstitial_available", new e());
        com.adcolony.sdk.a.a("AdSession.interstitial_unavailable", new f());
        com.adcolony.sdk.a.a("AdSession.has_audio", new g());
        com.adcolony.sdk.a.a("WebView.prepare", new h());
        com.adcolony.sdk.a.a("AdSession.expanded", new i());
        com.adcolony.sdk.a.a("AdColony.odt_event", new j());
    }

    boolean a(c0 c0Var) {
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "id");
        AdColonyAdViewListener adColonyAdViewListenerRemove = this.c.remove(strI);
        if (adColonyAdViewListenerRemove == null) {
            a(c0Var.c(), strI);
            return false;
        }
        s0.a(new r(adColonyAdViewListenerRemove));
        return true;
    }

    boolean b(c0 c0Var) {
        String strI = com.adcolony.sdk.x.i(c0Var.b(), "id");
        AdColonyAdViewListener adColonyAdViewListenerRemove = this.c.remove(strI);
        if (adColonyAdViewListenerRemove == null) {
            a(c0Var.c(), strI);
            return false;
        }
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        s0.a(new k(contextB, c0Var, adColonyAdViewListenerRemove, strI));
        return true;
    }

    void a(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions) {
        JSONObject jSONObject;
        String strA = s0.a();
        JSONObject jSONObjectB = com.adcolony.sdk.x.b();
        float fN = com.adcolony.sdk.a.c().j().n();
        com.adcolony.sdk.x.a(jSONObjectB, "zone_id", str);
        com.adcolony.sdk.x.b(jSONObjectB, "type", 1);
        com.adcolony.sdk.x.b(jSONObjectB, "width_pixels", (int) (adColonyAdSize.getWidth() * fN));
        com.adcolony.sdk.x.b(jSONObjectB, "height_pixels", (int) (adColonyAdSize.getHeight() * fN));
        com.adcolony.sdk.x.b(jSONObjectB, "width", adColonyAdSize.getWidth());
        com.adcolony.sdk.x.b(jSONObjectB, "height", adColonyAdSize.getHeight());
        com.adcolony.sdk.x.a(jSONObjectB, "id", strA);
        adColonyAdViewListener.a(str);
        adColonyAdViewListener.a(adColonyAdSize);
        if (adColonyAdOptions != null && (jSONObject = adColonyAdOptions.d) != null) {
            com.adcolony.sdk.x.a(jSONObjectB, "options", jSONObject);
        }
        this.c.put(strA, adColonyAdViewListener);
        new c0("AdSession.on_request", 1, jSONObjectB).d();
    }

    HashMap<String, com.adcolony.sdk.c> d() {
        return this.a;
    }

    HashMap<String, AdColonyAdView> b() {
        return this.d;
    }

    HashMap<String, AdColonyAdViewListener> c() {
        return this.c;
    }

    void a(String str, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions) {
        String strA = s0.a();
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        JSONObject jSONObjectB = com.adcolony.sdk.x.b();
        com.adcolony.sdk.x.a(jSONObjectB, "zone_id", str);
        com.adcolony.sdk.x.b(jSONObjectB, Tracker.Events.CREATIVE_FULLSCREEN, true);
        com.adcolony.sdk.x.b(jSONObjectB, "width", iVarC.j().s());
        com.adcolony.sdk.x.b(jSONObjectB, "height", iVarC.j().r());
        com.adcolony.sdk.x.b(jSONObjectB, "type", 0);
        com.adcolony.sdk.x.a(jSONObjectB, "id", strA);
        AdColonyInterstitial adColonyInterstitial = new AdColonyInterstitial(strA, adColonyInterstitialListener, str);
        this.b.put(strA, adColonyInterstitial);
        if (adColonyAdOptions != null && adColonyAdOptions.d != null) {
            adColonyInterstitial.a(adColonyAdOptions);
            com.adcolony.sdk.x.a(jSONObjectB, "options", adColonyAdOptions.d);
        }
        new c0("AdSession.on_request", 1, jSONObjectB).d();
    }

    void a(Context context, JSONObject jSONObject, String str) {
        c0 c0Var = new c0("AdSession.finish_fullscreen_ad", 0);
        com.adcolony.sdk.x.b(jSONObject, "status", 1);
        new z.a().a(str).a(z.i);
        ((com.adcolony.sdk.b) context).a(c0Var);
    }

    void a(u0 u0Var, String str, com.adcolony.sdk.c cVar) {
        s0.a(new p(str, u0Var, cVar));
    }

    void a(com.adcolony.sdk.c cVar) {
        s0.a(new q(cVar));
        AdColonyAdView adColonyAdView = this.d.get(cVar.a());
        if (adColonyAdView == null || adColonyAdView.c()) {
            this.a.remove(cVar.a());
            cVar.y = null;
        }
    }

    void a(String str, String str2) {
        new z.a().a("Message '").a(str).a("' sent with invalid id: ").a(str2).a(z.i);
    }

    ConcurrentHashMap<String, AdColonyInterstitial> a() {
        return this.b;
    }

    boolean e(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        String strI = com.adcolony.sdk.x.i(jSONObjectB, "id");
        if (com.adcolony.sdk.x.e(jSONObjectB, "type") != 0) {
            return true;
        }
        AdColonyInterstitial adColonyInterstitialRemove = this.b.remove(strI);
        AdColonyInterstitialListener listener = adColonyInterstitialRemove == null ? null : adColonyInterstitialRemove.getListener();
        if (listener == null) {
            a(c0Var.c(), strI);
            return false;
        }
        if (!com.adcolony.sdk.a.d()) {
            return false;
        }
        s0.a(new l(adColonyInterstitialRemove, listener));
        return true;
    }
}
