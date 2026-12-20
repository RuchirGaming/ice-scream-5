package com.adcolony.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class b extends Activity {
    static final int k = 0;
    static final int l = 1;
    c a;
    String b;
    int c = -1;
    int d;
    boolean e;
    boolean f;
    boolean g;
    boolean h;
    boolean i;
    boolean j;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b.this.a(c0Var);
        }
    }

    b() {
    }

    void a(boolean z) {
        Iterator<Map.Entry<Integer, t0>> it = this.a.m().entrySet().iterator();
        while (it.hasNext() && !isFinishing()) {
            t0 value = it.next().getValue();
            if (!value.f() && value.b().isPlaying()) {
                value.h();
            }
        }
        AdColonyInterstitial adColonyInterstitialF = com.adcolony.sdk.a.c().f();
        if (adColonyInterstitialF != null && adColonyInterstitialF.h() && adColonyInterstitialF.f().c() != null && z && this.i) {
            adColonyInterstitialF.f().a(Tracker.Events.CREATIVE_PAUSE);
        }
    }

    void b(boolean z) {
        Iterator<Map.Entry<Integer, t0>> it = this.a.m().entrySet().iterator();
        while (it.hasNext()) {
            t0 value = it.next().getValue();
            if (!value.f() && !value.b().isPlaying() && !com.adcolony.sdk.a.c().k().b()) {
                value.i();
            }
        }
        AdColonyInterstitial adColonyInterstitialF = com.adcolony.sdk.a.c().f();
        if (adColonyInterstitialF == null || !adColonyInterstitialF.h() || adColonyInterstitialF.f().c() == null) {
            return;
        }
        if (!(z && this.i) && this.j) {
            adColonyInterstitialF.f().a(Tracker.Events.CREATIVE_RESUME);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", this.a.a());
        new c0("AdSession.on_back_button", this.a.k(), jSONObjectB).d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this instanceof AdColonyInterstitialActivity) {
            a();
        } else {
            ((AdColonyAdViewActivity) this).c();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!com.adcolony.sdk.a.e() || com.adcolony.sdk.a.c().h() == null) {
            finish();
            return;
        }
        i iVarC = com.adcolony.sdk.a.c();
        this.g = false;
        c cVarH = iVarC.h();
        this.a = cVarH;
        cVarH.c(false);
        if (s0.f()) {
            this.a.c(true);
        }
        this.b = this.a.a();
        this.d = this.a.k();
        boolean multiWindowEnabled = iVarC.t().getMultiWindowEnabled();
        this.h = multiWindowEnabled;
        if (multiWindowEnabled) {
            getWindow().addFlags(2048);
            getWindow().clearFlags(1024);
        } else {
            getWindow().addFlags(1024);
            getWindow().clearFlags(2048);
        }
        requestWindowFeature(1);
        getWindow().getDecorView().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        if (iVarC.t().getKeepScreenOn()) {
            getWindow().addFlags(128);
        }
        ViewParent parent = this.a.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.a);
        }
        setContentView(this.a);
        this.a.i().add(com.adcolony.sdk.a.a("AdSession.finish_fullscreen_ad", (e0) new a(), true));
        this.a.j().add("AdSession.finish_fullscreen_ad");
        a(this.c);
        if (this.a.o()) {
            a();
            return;
        }
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", this.a.a());
        x.b(jSONObjectB, "screen_width", this.a.d());
        x.b(jSONObjectB, "screen_height", this.a.b());
        new c0("AdSession.on_fullscreen_ad_started", this.a.k(), jSONObjectB).d();
        this.a.d(true);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!com.adcolony.sdk.a.e() || this.a == null || this.e) {
            return;
        }
        if ((Build.VERSION.SDK_INT < 24 || !s0.f()) && !this.a.q()) {
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "id", this.a.a());
            new c0("AdSession.on_error", this.a.k(), jSONObjectB).d();
            this.g = true;
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        a(this.f);
        this.f = false;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        a();
        b(this.f);
        this.f = true;
        this.j = true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z && this.f) {
            com.adcolony.sdk.a.c().w().b(true);
            b(this.f);
            this.i = true;
        } else {
            if (z || !this.f) {
                return;
            }
            com.adcolony.sdk.a.c().w().a(true);
            a(this.f);
            this.i = false;
        }
    }

    void a() {
        int iR;
        i iVarC = com.adcolony.sdk.a.c();
        if (this.a == null) {
            this.a = iVarC.h();
        }
        c cVar = this.a;
        if (cVar == null) {
            return;
        }
        cVar.c(false);
        if (s0.f()) {
            this.a.c(true);
        }
        int iS = iVarC.j().s();
        if (this.h) {
            iR = iVarC.j().r() - s0.e(com.adcolony.sdk.a.b());
        } else {
            iR = iVarC.j().r();
        }
        if (iS <= 0 || iR <= 0) {
            return;
        }
        JSONObject jSONObjectB = x.b();
        JSONObject jSONObjectB2 = x.b();
        float fN = iVarC.j().n();
        x.b(jSONObjectB2, "width", (int) (iS / fN));
        x.b(jSONObjectB2, "height", (int) (iR / fN));
        x.b(jSONObjectB2, "app_orientation", s0.d(s0.e()));
        x.b(jSONObjectB2, "x", 0);
        x.b(jSONObjectB2, "y", 0);
        x.a(jSONObjectB2, "ad_session_id", this.a.a());
        x.b(jSONObjectB, "screen_width", iS);
        x.b(jSONObjectB, "screen_height", iR);
        x.a(jSONObjectB, "ad_session_id", this.a.a());
        x.b(jSONObjectB, "id", this.a.c());
        this.a.setLayoutParams(new FrameLayout.LayoutParams(iS, iR));
        this.a.b(iS);
        this.a.a(iR);
        new c0("MRAID.on_size_change", this.a.k(), jSONObjectB2).d();
        new c0("AdContainer.on_orientation_change", this.a.k(), jSONObjectB).d();
    }

    void a(c0 c0Var) {
        int iE = x.e(c0Var.b(), "status");
        if ((iE == 5 || iE == 0 || iE == 6 || iE == 1) && !this.e) {
            i iVarC = com.adcolony.sdk.a.c();
            o oVarK = iVarC.k();
            iVarC.d(c0Var);
            if (oVarK.a() != null) {
                oVarK.a().dismiss();
                oVarK.a((AlertDialog) null);
            }
            if (!this.g) {
                finish();
            }
            this.e = true;
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            iVarC.e(false);
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "id", this.a.a());
            new c0("AdSession.on_close", this.a.k(), jSONObjectB).d();
            iVarC.a((c) null);
            iVarC.a((AdColonyInterstitial) null);
            iVarC.a((AdColonyAdView) null);
            com.adcolony.sdk.a.c().b().a().remove(this.a.a());
        }
    }

    void a(int i) {
        if (i == 0) {
            setRequestedOrientation(7);
        } else if (i != 1) {
            setRequestedOrientation(4);
        } else {
            setRequestedOrientation(6);
        }
        this.c = i;
    }
}
