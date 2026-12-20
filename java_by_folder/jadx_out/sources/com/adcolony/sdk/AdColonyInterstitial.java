package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyInterstitial {
    public static final int ADCOLONY_IAP_ENGAGEMENT_END_CARD = 0;
    public static final int ADCOLONY_IAP_ENGAGEMENT_OVERLAY = 1;
    private AdColonyInterstitialListener a;
    private c b;
    private AdColonyAdOptions c;
    private j0 d;
    private int e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private boolean k;
    private boolean l;
    private boolean m;

    AdColonyInterstitial(String str, AdColonyInterstitialListener adColonyInterstitialListener, String str2) {
        this.a = adColonyInterstitialListener;
        this.i = str2;
        this.f = str;
    }

    boolean a(AdColonyZone adColonyZone) {
        if (adColonyZone != null) {
            if (adColonyZone.getPlayFrequency() <= 1) {
                return false;
            }
            if (adColonyZone.a() == 0) {
                adColonyZone.b(adColonyZone.getPlayFrequency() - 1);
                return false;
            }
            adColonyZone.b(adColonyZone.a() - 1);
        }
        return true;
    }

    String b() {
        return this.f;
    }

    void c(String str) {
        this.h = str;
    }

    public boolean cancel() {
        if (this.b == null) {
            return false;
        }
        Context contextB = a.b();
        if (contextB != null && !(contextB instanceof AdColonyInterstitialActivity)) {
            return false;
        }
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "id", this.b.a());
        new c0("AdSession.on_request_close", this.b.k(), jSONObjectB).d();
        return true;
    }

    c d() {
        return this.b;
    }

    public boolean destroy() {
        a.c().b().a().remove(this.f);
        return true;
    }

    String e() {
        String str = this.h;
        return str == null ? "" : str;
    }

    j0 f() {
        return this.d;
    }

    int g() {
        return this.e;
    }

    public AdColonyInterstitialListener getListener() {
        return this.a;
    }

    public String getZoneID() {
        return this.i;
    }

    boolean h() {
        return this.d != null;
    }

    boolean i() {
        return this.m;
    }

    public boolean isExpired() {
        return this.k || this.l;
    }

    boolean j() {
        Context contextB = a.b();
        if (contextB == null || !a.e()) {
            return false;
        }
        a.c().e(true);
        a.c().a(this.b);
        a.c().a(this);
        s0.a(new Intent(contextB, (Class<?>) AdColonyInterstitialActivity.class));
        this.l = true;
        return true;
    }

    public void setListener(AdColonyInterstitialListener adColonyInterstitialListener) {
        this.a = adColonyInterstitialListener;
    }

    public boolean show() {
        boolean z = false;
        if (!a.e()) {
            return false;
        }
        i iVarC = a.c();
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "zone_id", this.i);
        x.b(jSONObjectB, "type", 0);
        x.a(jSONObjectB, "id", this.f);
        if (this.l) {
            x.b(jSONObjectB, "request_fail_reason", 24);
            new z.a().a("This ad object has already been shown. Please request a new ad ").a("via AdColony.requestInterstitial.").a(z.g);
        } else if (this.k) {
            x.b(jSONObjectB, "request_fail_reason", 17);
            new z.a().a("This ad object has expired. Please request a new ad via AdColony").a(".requestInterstitial.").a(z.g);
        } else if (iVarC.H()) {
            x.b(jSONObjectB, "request_fail_reason", 23);
            new z.a().a("Can not show ad while an interstitial is already active.").a(z.g);
        } else if (a(iVarC.B().get(this.i))) {
            x.b(jSONObjectB, "request_fail_reason", 11);
        } else {
            z = true;
        }
        AdColonyAdOptions adColonyAdOptions = this.c;
        if (adColonyAdOptions != null) {
            x.b(jSONObjectB, "pre_popup", adColonyAdOptions.a);
            x.b(jSONObjectB, "post_popup", this.c.b);
        }
        AdColonyZone adColonyZone = iVarC.B().get(this.i);
        if (adColonyZone != null && adColonyZone.isRewarded() && iVarC.v() == null) {
            new z.a().a("Rewarded ad: show() called with no reward listener set.").a(z.g);
        }
        new c0("AdSession.launch_ad_unit", 1, jSONObjectB).d();
        return z;
    }

    void b(boolean z) {
        this.m = z;
    }

    String c() {
        return this.j;
    }

    void b(String str) {
        this.j = str;
    }

    void a(JSONObject jSONObject) {
        if (jSONObject.length() > 0) {
            this.d = new j0(jSONObject, this.f);
        }
    }

    void a(c cVar) {
        this.b = cVar;
    }

    void a(boolean z) {
        this.k = z;
    }

    void a(AdColonyAdOptions adColonyAdOptions) {
        this.c = adColonyAdOptions;
    }

    void a(int i) {
        this.e = i;
    }

    String a() {
        String str = this.g;
        return str == null ? "" : str;
    }

    void a(String str) {
        this.g = str;
    }
}
