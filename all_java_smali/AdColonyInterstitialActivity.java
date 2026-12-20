package com.adcolony.sdk;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyInterstitialActivity extends b {
    AdColonyInterstitial m;
    private h n;

    public AdColonyInterstitialActivity() {
        this.m = !a.e() ? null : a.c().f();
    }

    @Override // com.adcolony.sdk.b
    void a(c0 c0Var) {
        AdColonyInterstitial adColonyInterstitial;
        super.a(c0Var);
        d dVarB = a.c().b();
        JSONObject jSONObjectG = x.g(c0Var.b(), "v4iap");
        JSONArray jSONArrayB = x.b(jSONObjectG, "product_ids");
        if (jSONObjectG != null && (adColonyInterstitial = this.m) != null && adColonyInterstitial.getListener() != null && jSONArrayB.length() > 0) {
            this.m.getListener().onIAPEvent(this.m, x.d(jSONArrayB, 0), x.e(jSONObjectG, "engagement_type"));
        }
        dVarB.a(this.a);
        if (this.m != null) {
            dVarB.a().remove(this.m.b());
        }
        AdColonyInterstitial adColonyInterstitial2 = this.m;
        if (adColonyInterstitial2 != null && adColonyInterstitial2.getListener() != null) {
            this.m.getListener().onClosed(this.m);
            this.m.a((c) null);
            this.m.setListener(null);
            this.m = null;
        }
        h hVar = this.n;
        if (hVar != null) {
            hVar.a();
            this.n = null;
        }
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public void onCreate(Bundle bundle) {
        AdColonyInterstitial adColonyInterstitial;
        AdColonyInterstitial adColonyInterstitial2 = this.m;
        this.c = adColonyInterstitial2 == null ? -1 : adColonyInterstitial2.g();
        super.onCreate(bundle);
        if (!a.e() || (adColonyInterstitial = this.m) == null) {
            return;
        }
        j0 j0VarF = adColonyInterstitial.f();
        if (j0VarF != null) {
            j0VarF.a(this.a);
        }
        this.n = new h(new Handler(Looper.getMainLooper()), this.m);
        if (this.m.getListener() != null) {
            this.m.getListener().onOpened(this.m);
        }
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onResume() {
        super.onResume();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
