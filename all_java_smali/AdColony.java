package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.exoplayer2.C;
import com.ironsource.environment.TokenConstants;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColony {
    static ExecutorService a = Executors.newSingleThreadExecutor();

    static class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ AdColonyInterstitialListener b;

        a(String str, AdColonyInterstitialListener adColonyInterstitialListener) {
            this.a = str;
            this.b = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyZone adColonyZone = com.adcolony.sdk.a.c().B().get(this.a);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(this.a);
            }
            this.b.onRequestNotFilled(adColonyZone);
        }
    }

    static class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ AdColonyAdViewListener b;

        b(String str, AdColonyAdViewListener adColonyAdViewListener) {
            this.a = str;
            this.b = adColonyAdViewListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyZone adColonyZone = !com.adcolony.sdk.a.e() ? null : com.adcolony.sdk.a.c().B().get(this.a);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(this.a);
            }
            this.b.onRequestNotFilled(adColonyZone);
        }
    }

    static class c implements Runnable {
        final /* synthetic */ AdColonyInterstitial a;

        c(AdColonyInterstitial adColonyInterstitial) {
            this.a = adColonyInterstitial;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyInterstitialListener listener = this.a.getListener();
            this.a.a(true);
            if (listener != null) {
                listener.onExpiring(this.a);
            }
        }
    }

    static class d implements Runnable {
        final /* synthetic */ com.adcolony.sdk.i a;

        d(com.adcolony.sdk.i iVar) {
            this.a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<f0> arrayList = new ArrayList();
            Iterator<f0> it = this.a.p().b().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            for (f0 f0Var : arrayList) {
                this.a.a(f0Var.d());
                if (f0Var instanceof u0) {
                    u0 u0Var = (u0) f0Var;
                    if (!u0Var.y()) {
                        u0Var.loadUrl("about:blank");
                        u0Var.clearCache(true);
                        u0Var.removeAllViews();
                        u0Var.a(true);
                    }
                }
            }
        }
    }

    static class e implements Runnable {
        final /* synthetic */ com.adcolony.sdk.i a;
        final /* synthetic */ n0 b;
        final /* synthetic */ AdColonySignalsListener c;

        class a implements Runnable {
            final /* synthetic */ String a;

            a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.isEmpty()) {
                    e.this.c.onFailure();
                } else {
                    e.this.c.onSuccess(this.a);
                }
            }
        }

        e(com.adcolony.sdk.i iVar, n0 n0Var, AdColonySignalsListener adColonySignalsListener) {
            this.a = iVar;
            this.b = n0Var;
            this.c = adColonySignalsListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.i iVar = this.a;
            s0.a(new a(AdColony.b(iVar, this.b, iVar.x())));
        }
    }

    static class f implements Callable<JSONObject> {
        final /* synthetic */ com.adcolony.sdk.i a;
        final /* synthetic */ long b;

        f(com.adcolony.sdk.i iVar, long j) {
            this.a = iVar;
            this.b = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JSONObject call() {
            return this.a.j().a(this.b);
        }
    }

    static class g implements Callable<JSONObject> {
        final /* synthetic */ com.adcolony.sdk.i a;
        final /* synthetic */ long b;

        g(com.adcolony.sdk.i iVar, long j) {
            this.a = iVar;
            this.b = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JSONObject call() {
            return this.a.F() ? AdColony.b(this.b) : AdColony.d();
        }
    }

    static class h implements Runnable {
        final /* synthetic */ double a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        h(double d, String str, String str2, String str3) {
            this.a = d;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColony.c();
            JSONObject jSONObjectB = x.b();
            double d = this.a;
            if (d >= 0.0d) {
                x.a(jSONObjectB, "price", d);
            }
            String str = this.b;
            if (str != null && str.length() <= 3) {
                x.a(jSONObjectB, "currency_code", this.b);
            }
            x.a(jSONObjectB, "product_id", this.c);
            x.a(jSONObjectB, AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, this.d);
            new c0("AdColony.on_iap_report", 1, jSONObjectB).d();
        }
    }

    static class i implements Runnable {
        final /* synthetic */ AdColonyAdViewListener a;
        final /* synthetic */ String b;
        final /* synthetic */ AdColonyAdSize c;
        final /* synthetic */ AdColonyAdOptions d;

        i(AdColonyAdViewListener adColonyAdViewListener, String str, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions) {
            this.a = adColonyAdViewListener;
            this.b = str;
            this.c = adColonyAdSize;
            this.d = adColonyAdOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
            if (iVarC.D() || iVarC.E()) {
                AdColony.f();
                AdColony.a(this.a, this.b);
            }
            if (!AdColony.c() && com.adcolony.sdk.a.d()) {
                AdColony.a(this.a, this.b);
            }
            iVarC.b().a(this.b, this.a, this.c, this.d);
        }
    }

    static class j implements Runnable {
        final /* synthetic */ AdColonyAppOptions a;

        j(AdColonyAppOptions adColonyAppOptions) {
            this.a = adColonyAppOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColony.c();
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "options", this.a.b());
            new c0("Options.set_options", 1, jSONObjectB).d();
        }
    }

    static class k implements Runnable {
        final /* synthetic */ AdColonyInterstitialListener a;
        final /* synthetic */ String b;
        final /* synthetic */ AdColonyAdOptions c;

        class a implements Runnable {
            final /* synthetic */ AdColonyZone a;

            a(AdColonyZone adColonyZone) {
                this.a = adColonyZone;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.a.onRequestNotFilled(this.a);
            }
        }

        k(AdColonyInterstitialListener adColonyInterstitialListener, String str, AdColonyAdOptions adColonyAdOptions) {
            this.a = adColonyInterstitialListener;
            this.b = str;
            this.c = adColonyAdOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
            if (iVarC.D() || iVarC.E()) {
                AdColony.f();
                AdColony.a(this.a, this.b);
                return;
            }
            if (!AdColony.c() && com.adcolony.sdk.a.d()) {
                AdColony.a(this.a, this.b);
                return;
            }
            AdColonyZone adColonyZone = iVarC.B().get(this.b);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(this.b);
            }
            if (adColonyZone.getZoneType() == 2 || adColonyZone.getZoneType() == 1) {
                s0.a(new a(adColonyZone));
            } else {
                iVarC.b().a(this.b, this.a, this.c);
            }
        }
    }

    public static boolean addCustomMessageListener(AdColonyCustomMessageListener adColonyCustomMessageListener, String str) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to AdColony.addCustomMessageListener as AdColony ").a("has not yet been configured.").a(z.g);
            return false;
        }
        if (s0.e(str)) {
            com.adcolony.sdk.a.c().i().put(str, adColonyCustomMessageListener);
            return true;
        }
        new z.a().a("Ignoring call to AdColony.addCustomMessageListener.").a(z.g);
        return false;
    }

    static boolean c() {
        s0.b bVar = new s0.b(15.0d);
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        while (!iVarC.G() && !bVar.a()) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
        return iVarC.G();
    }

    public static boolean clearCustomMessageListeners() {
        if (com.adcolony.sdk.a.f()) {
            com.adcolony.sdk.a.c().i().clear();
            return true;
        }
        new z.a().a("Ignoring call to AdColony.clearCustomMessageListeners as AdColony").a(" has not yet been configured.").a(z.g);
        return false;
    }

    public static void collectSignals(AdColonySignalsListener adColonySignalsListener) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to AdColony.collectSignals() as AdColony has not yet been configured.").a(z.g);
            adColonySignalsListener.onFailure();
            return;
        }
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        try {
            a.execute(new e(iVarC, iVarC.w(), adColonySignalsListener));
        } catch (RejectedExecutionException unused) {
            adColonySignalsListener.onFailure();
        }
    }

    public static boolean configure(Activity activity, String str, String... strArr) {
        return a(activity, null, str, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject d() {
        return b(-1L);
    }

    public static boolean disable() {
        if (!com.adcolony.sdk.a.f()) {
            return false;
        }
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB != null && (contextB instanceof com.adcolony.sdk.b)) {
            ((Activity) contextB).finish();
        }
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        Iterator<AdColonyInterstitial> it = iVarC.b().a().values().iterator();
        while (it.hasNext()) {
            s0.a(new c(it.next()));
        }
        s0.a(new d(iVarC));
        com.adcolony.sdk.a.c().b(true);
        return true;
    }

    private static boolean e() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        return s0.b(s0.a(contextB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        new z.a().a("The AdColony API is not available while AdColony is disabled.").a(z.i);
    }

    public static AdColonyAppOptions getAppOptions() {
        if (com.adcolony.sdk.a.f()) {
            return com.adcolony.sdk.a.c().t();
        }
        return null;
    }

    public static AdColonyCustomMessageListener getCustomMessageListener(String str) {
        if (com.adcolony.sdk.a.f()) {
            return com.adcolony.sdk.a.c().i().get(str);
        }
        return null;
    }

    public static AdColonyRewardListener getRewardListener() {
        if (com.adcolony.sdk.a.f()) {
            return com.adcolony.sdk.a.c().v();
        }
        return null;
    }

    public static String getSDKVersion() {
        return !com.adcolony.sdk.a.f() ? "" : com.adcolony.sdk.a.c().j().D();
    }

    public static AdColonyZone getZone(String str) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to AdColony.getZone() as AdColony has not yet been ").a("configured.").a(z.g);
            return null;
        }
        HashMap<String, AdColonyZone> mapB = com.adcolony.sdk.a.c().B();
        if (mapB.containsKey(str)) {
            return mapB.get(str);
        }
        AdColonyZone adColonyZone = new AdColonyZone(str);
        com.adcolony.sdk.a.c().B().put(str, adColonyZone);
        return adColonyZone;
    }

    public static boolean notifyIAPComplete(String str, String str2) {
        return notifyIAPComplete(str, str2, null, 0.0d);
    }

    public static boolean removeCustomMessageListener(String str) {
        if (com.adcolony.sdk.a.f()) {
            com.adcolony.sdk.a.c().i().remove(str);
            return true;
        }
        new z.a().a("Ignoring call to AdColony.removeCustomMessageListener as AdColony").a(" has not yet been configured.").a(z.g);
        return false;
    }

    public static boolean removeRewardListener() {
        if (com.adcolony.sdk.a.f()) {
            com.adcolony.sdk.a.c().a((AdColonyRewardListener) null);
            return true;
        }
        new z.a().a("Ignoring call to AdColony.removeRewardListener() as AdColony has ").a("not yet been configured.").a(z.g);
        return false;
    }

    public static boolean requestAdView(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize) {
        return requestAdView(str, adColonyAdViewListener, adColonyAdSize, null);
    }

    public static boolean requestInterstitial(String str, AdColonyInterstitialListener adColonyInterstitialListener) {
        return requestInterstitial(str, adColonyInterstitialListener, null);
    }

    public static boolean setAppOptions(AdColonyAppOptions adColonyAppOptions) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to AdColony.setAppOptions() as AdColony has not yet").a(" been configured.").a(z.g);
            return false;
        }
        com.adcolony.sdk.a.c().b(adColonyAppOptions);
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB != null) {
            adColonyAppOptions.b(contextB);
        }
        try {
            a.execute(new j(adColonyAppOptions));
            return true;
        } catch (RejectedExecutionException unused) {
            return false;
        }
    }

    public static boolean setRewardListener(AdColonyRewardListener adColonyRewardListener) {
        if (com.adcolony.sdk.a.f()) {
            com.adcolony.sdk.a.c().a(adColonyRewardListener);
            return true;
        }
        new z.a().a("Ignoring call to AdColony.setRewardListener() as AdColony has not").a(" yet been configured.").a(z.g);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(com.adcolony.sdk.i iVar, n0 n0Var, long j2) {
        JSONObject jSONObjectA;
        if (j2 > 0) {
            k0 k0Var = new k0();
            k0Var.a(new f(iVar, j2));
            k0Var.a(new g(iVar, j2));
            List listA = k0Var.a();
            jSONObjectA = listA.isEmpty() ? x.b() : x.a((JSONObject[]) listA.toArray(new JSONObject[0]));
        } else {
            jSONObjectA = x.a(iVar.j().o(), d());
        }
        JSONObject jSONObjectA2 = x.a(jSONObjectA, iVar.t().b(), iVar.c());
        n0Var.b();
        x.b(jSONObjectA2, "signals_count", n0Var.a());
        x.b(jSONObjectA2, "device_audio", e());
        jSONObjectA2.remove("launch_metadata");
        try {
            return Base64.encodeToString(jSONObjectA2.toString().getBytes(C.UTF8_NAME), 0);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static boolean configure(Activity activity, AdColonyAppOptions adColonyAppOptions, String str, String... strArr) {
        return a(activity, adColonyAppOptions, str, strArr);
    }

    public static boolean notifyIAPComplete(String str, String str2, String str3, double d2) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to notifyIAPComplete as AdColony has not yet been ").a("configured.").a(z.g);
            return false;
        }
        if (!s0.e(str) || !s0.e(str2)) {
            new z.a().a("Ignoring call to notifyIAPComplete as one of the passed Strings ").a("is greater than ").a(128).a(" characters.").a(z.g);
            return false;
        }
        if (str3 != null && str3.length() > 3) {
            new z.a().a("You are trying to report an IAP event with a currency String ").a("containing more than 3 characters.").a(z.g);
        }
        try {
            a.execute(new h(d2, str3, str, str2));
            return true;
        } catch (RejectedExecutionException e2) {
            new z.a().a("AdColony.notifyIAPComplete failed with error: " + e2.toString()).a(z.j);
            return false;
        }
    }

    public static boolean requestAdView(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to requestAdView as AdColony has not yet been").a(" configured.").a(z.g);
            a(adColonyAdViewListener, str);
            return false;
        }
        if (adColonyAdSize.getHeight() <= 0 || adColonyAdSize.getWidth() <= 0) {
            new z.a().a("Ignoring call to requestAdView as you've provided an AdColonyAdSize").a(" object with an invalid width or height.").a(z.g);
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("zone_id", str);
        if (l0.a(1, bundle)) {
            a(adColonyAdViewListener, str);
            return false;
        }
        try {
            a.execute(new i(adColonyAdViewListener, str, adColonyAdSize, adColonyAdOptions));
            return true;
        } catch (RejectedExecutionException unused) {
            a(adColonyAdViewListener, str);
            return false;
        }
    }

    public static boolean requestInterstitial(String str, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions) {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to AdColony.requestInterstitial as AdColony has not").a(" yet been configured.").a(z.g);
            adColonyInterstitialListener.onRequestNotFilled(new AdColonyZone(str));
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("zone_id", str);
        if (l0.a(1, bundle)) {
            AdColonyZone adColonyZone = com.adcolony.sdk.a.c().B().get(str);
            if (adColonyZone == null) {
                adColonyZone = new AdColonyZone(str);
            }
            adColonyInterstitialListener.onRequestNotFilled(adColonyZone);
            return false;
        }
        try {
            a.execute(new k(adColonyInterstitialListener, str, adColonyAdOptions));
            return true;
        } catch (RejectedExecutionException unused) {
            a(adColonyInterstitialListener, str);
            return false;
        }
    }

    public static boolean configure(Application application, String str, String... strArr) {
        return configure(application, (AdColonyAppOptions) null, str, strArr);
    }

    private static String a(com.adcolony.sdk.i iVar, n0 n0Var) {
        return b(iVar, n0Var, -1L);
    }

    public static boolean configure(Application application, AdColonyAppOptions adColonyAppOptions, String str, String... strArr) {
        return a(application, adColonyAppOptions, str, strArr);
    }

    private static boolean a(Context context, AdColonyAppOptions adColonyAppOptions, String str, String... strArr) {
        if (l0.a(0, null)) {
            new z.a().a("Cannot configure AdColony; configuration mechanism requires 5 ").a("seconds between attempts.").a(z.g);
            return false;
        }
        if (context == null) {
            context = com.adcolony.sdk.a.b();
        }
        if (context == null) {
            new z.a().a("Ignoring call to AdColony.configure() as the provided Activity or ").a("Application context is null and we do not currently hold a ").a("reference to either for our use.").a(z.g);
            return false;
        }
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        if (adColonyAppOptions == null) {
            adColonyAppOptions = new AdColonyAppOptions();
        }
        if (com.adcolony.sdk.a.e() && !x.c(com.adcolony.sdk.a.c().t().b(), "reconfigurable")) {
            com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
            if (!iVarC.t().a().equals(str)) {
                new z.a().a("Ignoring call to AdColony.configure() as the app id does not ").a("match what was used during the initial configuration.").a(z.g);
                return false;
            }
            if (s0.a(strArr, iVarC.t().c())) {
                new z.a().a("Ignoring call to AdColony.configure() as the same zone ids ").a("were used during the previous configuration.").a(z.g);
                return true;
            }
        }
        new SimpleDateFormat("HH:mm:ss:SSS", Locale.US).format(new Date(System.currentTimeMillis()));
        boolean z = true;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2] != null && !strArr[i2].equals("")) {
                z = false;
            }
        }
        if (!str.equals("") && !z) {
            com.adcolony.sdk.a.c = true;
            adColonyAppOptions.a(str);
            adColonyAppOptions.a(strArr);
            if (Build.VERSION.SDK_INT < 14) {
                new z.a().a("The minimum API level for the AdColony SDK is 14.").a(z.g);
                com.adcolony.sdk.a.a(context, adColonyAppOptions, true);
            } else {
                com.adcolony.sdk.a.a(context, adColonyAppOptions, false);
            }
            String str2 = com.adcolony.sdk.a.c().y().f() + "/adc3/AppInfo";
            JSONObject jSONObjectB = x.b();
            if (new File(str2).exists()) {
                jSONObjectB = x.c(str2);
            }
            JSONObject jSONObjectB2 = x.b();
            if (x.i(jSONObjectB, "appId").equals(str)) {
                x.a(jSONObjectB2, "zoneIds", x.a(x.b(jSONObjectB, "zoneIds"), strArr, true));
                x.a(jSONObjectB2, "appId", str);
            } else {
                x.a(jSONObjectB2, "zoneIds", x.a(strArr));
                x.a(jSONObjectB2, "appId", str);
            }
            x.j(jSONObjectB2, str2);
            return true;
        }
        new z.a().a("AdColony.configure() called with an empty app or zone id String.").a(z.i);
        return false;
    }

    @Deprecated
    public static String collectSignals() {
        if (!com.adcolony.sdk.a.f()) {
            new z.a().a("Ignoring call to AdColony.collectSignals() as AdColony has not yet been configured.").a(z.g);
            return "";
        }
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        return a(iVarC, iVarC.w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject b(long j2) {
        l.b bVarC;
        JSONObject jSONObjectB = x.b();
        if (j2 > 0) {
            bVarC = i0.d().a(j2);
        } else {
            bVarC = i0.d().c();
        }
        if (bVarC != null) {
            x.a(jSONObjectB, "odt_payload", bVarC.c());
        }
        return jSONObjectB;
    }

    static boolean a(AdColonyInterstitialListener adColonyInterstitialListener, String str) {
        if (adColonyInterstitialListener == null || !com.adcolony.sdk.a.d()) {
            return false;
        }
        s0.a(new a(str, adColonyInterstitialListener));
        return false;
    }

    static boolean a(AdColonyAdViewListener adColonyAdViewListener, String str) {
        if (adColonyAdViewListener == null || !com.adcolony.sdk.a.d()) {
            return false;
        }
        s0.a(new b(str, adColonyAdViewListener));
        return false;
    }

    static void a(Context context, AdColonyAppOptions adColonyAppOptions) {
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        n nVarJ = iVarC.j();
        if (adColonyAppOptions == null || context == null) {
            return;
        }
        String strC = s0.c(context);
        String strC2 = s0.c();
        int iD = s0.d();
        String strH = nVarJ.h();
        String strA = iVarC.q().a();
        HashMap<String, Object> map = new HashMap<>();
        map.put(TokenConstants.SESSION_ID, "unknown");
        map.put("advertiserId", "unknown");
        map.put("countryLocale", Locale.getDefault().getDisplayLanguage() + " (" + Locale.getDefault().getDisplayCountry() + ")");
        map.put("countryLocaleShort", com.adcolony.sdk.a.c().j().k());
        map.put("manufacturer", com.adcolony.sdk.a.c().j().x());
        map.put("model", com.adcolony.sdk.a.c().j().A());
        map.put("osVersion", com.adcolony.sdk.a.c().j().C());
        map.put("carrierName", strH);
        map.put("networkType", strA);
        map.put(TapjoyConstants.TJC_PLATFORM, TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        map.put("appName", strC);
        map.put("appVersion", strC2);
        map.put("appBuildNumber", Integer.valueOf(iD));
        map.put("appId", "" + adColonyAppOptions.a());
        map.put("apiLevel", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put(GeneralPropertiesWorker.SDK_VERSION, com.adcolony.sdk.a.c().j().D());
        map.put("controllerVersion", "unknown");
        map.put("zoneIds", adColonyAppOptions.d());
        JSONObject mediationInfo = adColonyAppOptions.getMediationInfo();
        JSONObject pluginInfo = adColonyAppOptions.getPluginInfo();
        if (!x.i(mediationInfo, "mediation_network").equals("")) {
            map.put("mediationNetwork", x.i(mediationInfo, "mediation_network"));
            map.put("mediationNetworkVersion", x.i(mediationInfo, "mediation_network_version"));
        }
        if (!x.i(pluginInfo, TapjoyConstants.TJC_PLUGIN).equals("")) {
            map.put(TapjoyConstants.TJC_PLUGIN, x.i(pluginInfo, TapjoyConstants.TJC_PLUGIN));
            map.put("pluginVersion", x.i(pluginInfo, "plugin_version"));
        }
        iVarC.o().a(map);
    }
}
