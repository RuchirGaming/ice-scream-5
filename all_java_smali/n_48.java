package com.applovin.impl.sdk.e;

import android.app.Activity;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class n extends a {
    private final com.applovin.impl.sdk.k a;

    public n(com.applovin.impl.sdk.k kVar) {
        super("TaskInitializeSdk", kVar);
        this.a = kVar;
    }

    private void a() {
        if (this.a.B().a()) {
            return;
        }
        Activity activityAl = this.a.al();
        if (activityAl != null) {
            this.a.B().a(activityAl);
        } else {
            this.a.Q().a(new y(this.a, true, new Runnable() { // from class: com.applovin.impl.sdk.e.n.2
                @Override // java.lang.Runnable
                public void run() {
                    n.this.a.B().a(n.this.a.ad().a());
                }
            }), o.a.MAIN, TimeUnit.SECONDS.toMillis(1L));
        }
    }

    private void b() {
        String str;
        if (this.a.e()) {
            return;
        }
        boolean zD = this.a.I().d();
        if (zD) {
            str = this.a.T().j().b + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        Map<String, Object> mapD = this.a.T().d();
        Map<String, Object> mapC = this.a.T().c();
        com.applovin.impl.sdk.utils.j jVar = new com.applovin.impl.sdk.utils.j();
        jVar.a().a("=====AppLovin SDK=====");
        jVar.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.a.a(com.applovin.impl.sdk.c.b.dy)).a("Ad Review Version", Utils.getSafedkVersion());
        jVar.a("===Device Info===").a("OS", Utils.getAndroidOSInfo()).a(IronSourceConstants.TYPE_GAID, str).a(ExifInterface.TAG_MODEL, mapD.get("model")).a("Locale", mapD.get("locale")).a("Emulator", mapD.get("sim")).a("WVVC", mapD.get("wvvc"));
        jVar.a("===App Info===").a("Application ID", mapC.get("package_name")).a("Target SDK", mapC.get("target_sdk")).a("ExoPlayer Version", Integer.valueOf(Utils.tryToGetExoPlayerVersionCode()));
        jVar.a("===SDK Settings===").a("SDK Key", this.a.x()).a("Mediation Provider", this.a.s()).a("TG", com.applovin.impl.sdk.utils.n.a(this.a)).a("Test Mode On", Boolean.valueOf(this.a.H().a())).a("Verbose Logging On", Boolean.valueOf(zD));
        jVar.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(com.applovin.impl.sdk.h.a(f()));
        jVar.a();
        com.applovin.impl.sdk.r.f("AppLovinSdk", jVar.toString());
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb;
        String str = "succeeded";
        long jCurrentTimeMillis = System.currentTimeMillis();
        a("Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
        try {
            this.a.R().d();
            this.a.R().c(com.applovin.impl.sdk.d.f.b);
            this.a.Y().a(f());
            this.a.Y().b(f());
            this.a.aa().a();
            this.a.Q().a(new b(this.a), o.a.MAIN);
            this.a.T().e();
            this.a.ag().a();
            this.a.aj().b();
            this.a.h();
            b();
            if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dT)).booleanValue()) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.e.n.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.applovin.impl.sdk.y.a(n.this.a);
                    }
                });
            }
            a();
            this.a.a(true);
            this.a.S().a();
            ((EventServiceImpl) this.a.u()).maybeTrackAppOpenEvent();
            if ((this.a.E().b() && !this.a.e()) || (((Boolean) this.a.a(com.applovin.impl.sdk.c.a.h)).booleanValue() && Utils.isPubInDebugMode(this.a.J()) && this.a.f())) {
                this.a.E().a();
            }
            if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.au)).booleanValue()) {
                this.a.a(((Long) this.a.a(com.applovin.impl.sdk.c.b.av)).longValue());
            }
            sb = new StringBuilder();
            sb.append("AppLovin SDK ");
            sb.append(AppLovinSdk.VERSION);
            sb.append(" initialization ");
            if (!this.a.d()) {
                str = Constants.ParametersKeys.FAILED;
            }
        } catch (Throwable th) {
            try {
                com.applovin.impl.sdk.r.c("AppLovinSdk", "Failed to initialize SDK!", th);
                this.a.a(false);
                if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.au)).booleanValue()) {
                    this.a.a(((Long) this.a.a(com.applovin.impl.sdk.c.b.av)).longValue());
                }
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (!this.a.d()) {
                }
            } finally {
                if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.au)).booleanValue()) {
                    this.a.a(((Long) this.a.a(com.applovin.impl.sdk.c.b.av)).longValue());
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("AppLovin SDK ");
                sb2.append(AppLovinSdk.VERSION);
                sb2.append(" initialization ");
                sb2.append(this.a.d() ? "succeeded" : Constants.ParametersKeys.FAILED);
                sb2.append(" in ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb2.append("ms");
                a(sb2.toString());
            }
        }
        sb.append(str);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        String string = sb.toString();
    }
}
