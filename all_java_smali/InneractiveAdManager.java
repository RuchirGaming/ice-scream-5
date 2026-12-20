package com.fyber.inneractive.sdk.external;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewTreeObserver;
import com.fyber.inneractive.sdk.c.b;
import com.fyber.inneractive.sdk.c.c;
import com.fyber.inneractive.sdk.c.d;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.i;
import com.fyber.inneractive.sdk.config.j;
import com.fyber.inneractive.sdk.h.m;
import com.fyber.inneractive.sdk.h.n;
import com.fyber.inneractive.sdk.j.e;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.af;
import com.fyber.inneractive.sdk.util.k;
import com.fyber.inneractive.sdk.util.l;
import com.fyber.inneractive.sdk.util.t;
import com.fyber.inneractive.sdk.util.w;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.yodo1.mas.mediation.fyber.BuildConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class InneractiveAdManager implements j.a {
    public static final String GLOBAL_CONFIG_PARAM_FIRST_INIT_EVENT = "sdk_first_init";
    private static IAConfigManager.OnConfigurationReadyAndValidListener b;
    private static int d;
    String a;
    private volatile Context c;

    public enum GdprConsentSource {
        Internal,
        External
    }

    @Deprecated
    public static boolean areNativeAdsSupportedForOS() {
        return true;
    }

    public static String getVersion() {
        return BuildConfig.SDK_VERSION_NAME;
    }

    @Deprecated
    public static boolean isCurrentDeviceSupportsVideo() {
        return true;
    }

    /* synthetic */ InneractiveAdManager(byte b2) {
        this();
    }

    static /* synthetic */ IAConfigManager.OnConfigurationReadyAndValidListener a() {
        b = null;
        return null;
    }

    private static class a {
        private static volatile InneractiveAdManager a = new InneractiveAdManager(0);
    }

    private InneractiveAdManager() {
    }

    public static void initialize(Context context, String str) {
        initialize(context, str, null);
    }

    public static void initialize(final Context context, String str, final OnFyberMarketplaceInitializedListener onFyberMarketplaceInitializedListener) {
        if (context == null || str == null) {
            IAlog.e("InneractiveAdManager:initialize. No context or App Id given", new Object[0]);
            Object[] objArr = new Object[1];
            objArr[0] = str == null ? "appid" : "context";
            b(onFyberMarketplaceInitializedListener, (str == null || TextUtils.isEmpty(str.trim())) ? OnFyberMarketplaceInitializedListener.FyberInitStatus.INVALID_APP_ID : OnFyberMarketplaceInitializedListener.FyberInitStatus.FAILED, String.format("%s is null", objArr));
            return;
        }
        boolean z = (IAConfigManager.p() == null || IAConfigManager.p().equalsIgnoreCase(str)) ? false : true;
        if (a.a.c != null && !z) {
            IAlog.b("InneractiveAdManager:initialize called, but manager is already initialized. ignoring", new Object[0]);
            b(onFyberMarketplaceInitializedListener, OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY, null);
            return;
        }
        IAlog.a(context);
        l.a((Application) context.getApplicationContext());
        t tVar = t.a.a;
        Context applicationContext = context.getApplicationContext();
        IAlog.b("%sinit called", IAlog.a(tVar));
        tVar.c = applicationContext;
        tVar.d = new BroadcastReceiver() { // from class: com.fyber.inneractive.sdk.util.t.1
            public AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                IAlog.b("%sonReceive. action = %s", IAlog.a(t.this), intent.getAction());
                t.this.a(context2, intent);
            }
        };
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        tVar.c.registerReceiver(tVar.d, intentFilter);
        Intent intent = new Intent();
        intent.setAction("com.fyber.inneractive.sdk.intent.action.REGISTER_KIT");
        intent.setPackage(k.f());
        int iA = com.fyber.inneractive.sdk.a.a(context.getApplicationContext(), intent);
        d = iA;
        if (iA == 0) {
            IAlog.e("InneractiveAdManager:initialize. please make sure you have added all the required fyber libraries (ia-mraid-kit, ia-video-kit) to your project", new Object[0]);
            b(onFyberMarketplaceInitializedListener, OnFyberMarketplaceInitializedListener.FyberInitStatus.FAILED_NO_KITS_DETECTED, null);
            return;
        }
        IAConfigManager.OnConfigurationReadyAndValidListener onConfigurationReadyAndValidListener = new IAConfigManager.OnConfigurationReadyAndValidListener() { // from class: com.fyber.inneractive.sdk.external.InneractiveAdManager.1
            @Override // com.fyber.inneractive.sdk.config.IAConfigManager.OnConfigurationReadyAndValidListener
            public final void onConfigurationReadyAndValid(IAConfigManager iAConfigManager, boolean z2, Exception exc) {
                if (context.getApplicationContext() != null) {
                    IAConfigManager.removeListener(this);
                    InneractiveAdManager.a();
                    if (z2) {
                        InneractiveAdManager.b(onFyberMarketplaceInitializedListener, OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY, null);
                    } else {
                        InneractiveAdManager.b(onFyberMarketplaceInitializedListener, exc instanceof InvalidAppIdException ? OnFyberMarketplaceInitializedListener.FyberInitStatus.INVALID_APP_ID : OnFyberMarketplaceInitializedListener.FyberInitStatus.FAILED, exc.getLocalizedMessage());
                    }
                }
            }
        };
        b = onConfigurationReadyAndValidListener;
        IAConfigManager.addListener(onConfigurationReadyAndValidListener);
        if (z) {
            IAConfigManager.c(str);
            IAConfigManager.i();
        } else {
            IAConfigManager.a(context.getApplicationContext(), str, Constants.JAVASCRIPT_INTERFACE_NAME, BuildConfig.SDK_VERSION_NAME);
        }
        a.a.c = context.getApplicationContext();
        final SharedPreferences sharedPreferences = context.getSharedPreferences("Fyber_Shared_File", 0);
        String string = sharedPreferences.getString("FyberExceptionKey", "empty");
        String string2 = sharedPreferences.getString("FyberDescriptionKey", "empty");
        String string3 = sharedPreferences.getString("FyberNameKey", "empty");
        String string4 = sharedPreferences.getString("FyberVersionKey", getVersion());
        IAlog.b(" name- %s   description - %s exception - %s", string3, string2, string);
        if (!string.contains("OutOfMemoryError") && !string.equals("empty") && !string2.equals("empty") && !string3.equals("empty")) {
            IAlog.b("Firing Event 999 for %s", string);
            n.a aVar = new n.a(m.IA_UNCAUGHT_EXCEPTION);
            aVar.a(new n.b().a("exception_name", string3).a(InMobiNetworkValues.DESCRIPTION, string2).a("stack_trace", string));
            aVar.b(string4);
            sharedPreferences.edit().remove("FyberExceptionKey").remove("FyberVersionKey").remove("FyberDescriptionKey").remove("FyberNameKey").apply();
        }
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.fyber.inneractive.sdk.external.InneractiveAdManager.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                l.a(th, sharedPreferences);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        });
        IAConfigManager.c().b(a.a);
        IAConfigManager.c().a(a.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(OnFyberMarketplaceInitializedListener onFyberMarketplaceInitializedListener, OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus, String str) {
        if (onFyberMarketplaceInitializedListener != null) {
            onFyberMarketplaceInitializedListener.onFyberMarketplaceInitialized(fyberInitStatus);
        }
        if (a.a.c == null || fyberInitStatus == OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
            return;
        }
        n.a aVar = new n.a(com.fyber.inneractive.sdk.h.l.FMP_SDK_INIT_FAILED, (InneractiveAdRequest) null, (e) null);
        if (!TextUtils.isEmpty(str)) {
            aVar.a(TJAdUnitConstants.String.MESSAGE, str);
        }
        aVar.a("init_status", fyberInitStatus.name());
        aVar.b(null);
    }

    public static void setImpressionDataListener(OnGlobalImpressionDataListener onGlobalImpressionDataListener) {
        IAConfigManager.m().a = onGlobalImpressionDataListener;
    }

    public static void clearImpressionDataListener() {
        IAConfigManager.m().a = null;
    }

    public static void destroy() {
        IAlog.b("InneractiveAdManager:destroy called", new Object[0]);
        if (a.a.c == null) {
            IAlog.b("InneractiveAdManager:destroy called, but manager is not initialized", new Object[0]);
            return;
        }
        a.a.c = null;
        IAConfigManager.removeListener(b);
        b = null;
        IAConfigManager.m().a = null;
        af.a();
        IAConfigManager.a();
        w wVarA = w.a();
        wVarA.c.clear();
        Iterator<Context> it = wVarA.b.keySet().iterator();
        while (it.hasNext()) {
            Pair<ViewTreeObserver, ViewTreeObserver.OnPreDrawListener> pair = wVarA.b.get(it.next());
            if (((ViewTreeObserver) pair.first).isAlive()) {
                ((ViewTreeObserver) pair.first).removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) pair.second);
            }
        }
        wVarA.b.clear();
        t.a.a.a();
        c.a.a.a.clear();
        b.C0086b.a.a.clear();
        d.b.a.a.clear();
        InneractiveAdSpotManager.destroy();
        l.q();
    }

    public static void setLogLevel(int i) {
        IAlog.a = i;
    }

    public static void setUserParams(InneractiveUserConfig inneractiveUserConfig) {
        IAConfigManager.a(inneractiveUserConfig);
    }

    public final Context getAppContext() {
        return this.c;
    }

    public static void setGdprConsent(boolean z) {
        setGdprConsent(z, GdprConsentSource.Internal);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    public static void setGdprConsent(boolean z, GdprConsentSource gdprConsentSource) {
        boolean z2;
        com.fyber.inneractive.sdk.config.d dVarG = IAConfigManager.g();
        if (l.p() == null) {
            IAlog.d("SetGdprConsent(boolean) was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        dVarG.a = Boolean.valueOf(z);
        if (l.p() != null) {
            dVarG.a();
            if (dVarG.f != null) {
                dVarG.f.edit().putBoolean("IAGDPRBool", z).apply();
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            IAlog.d("SetGdprConsent(boolean) was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
        }
        dVarG.c = gdprConsentSource;
        if (dVarG.a("IAGdprSource", gdprConsentSource.name())) {
            return;
        }
        IAlog.d("SetGdprConsent(boolean) was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
    }

    public static GdprConsentSource getGdprStatusSource() {
        return IAConfigManager.g().c;
    }

    public static Boolean getGdprConsent() {
        return IAConfigManager.g().b();
    }

    public static void setGdprConsentString(String str) {
        com.fyber.inneractive.sdk.config.d dVarG = IAConfigManager.g();
        if (l.p() == null) {
            IAlog.d("SetGdprConsentString() was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        dVarG.b = str;
        if (dVarG.a("IAGdprConsentData", dVarG.b)) {
            return;
        }
        IAlog.d("SetGdprConsentString() was invoked, but the Inneractive SDK was not properly initialized, destroyed, or data is empty.", new Object[0]);
    }

    public static void setUSPrivacyString(String str) {
        com.fyber.inneractive.sdk.config.d dVarG = IAConfigManager.g();
        if (l.p() == null) {
            IAlog.d("setUSPrivacyString() was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        dVarG.e = str;
        if (dVarG.a("IACCPAConsentData", dVarG.e)) {
            return;
        }
        IAlog.d("setUSPrivacyString() was invoked, but the Inneractive SDK was not properly initialized, destroyed, or data is empty.", new Object[0]);
    }

    public static void clearGdprConsentData() {
        com.fyber.inneractive.sdk.config.d dVarG = IAConfigManager.g();
        IAlog.b("Clearing GDPR Consent String and status", new Object[0]);
        if (l.p() == null) {
            IAlog.d("ClearGdprConsent was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        dVarG.a();
        dVarG.a = null;
        dVarG.b = null;
        if (dVarG.f != null) {
            dVarG.f.edit().remove("IAGdprConsentData").remove("IAGDPRBool").remove("IAGdprSource").apply();
        }
    }

    public static void clearUSPrivacyString() {
        com.fyber.inneractive.sdk.config.d dVarG = IAConfigManager.g();
        IAlog.b("Clearing CCPA Consent String", new Object[0]);
        if (l.p() == null) {
            IAlog.d("clearUSPrivacyString was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        dVarG.a();
        dVarG.e = null;
        if (dVarG.f != null) {
            dVarG.f.edit().remove("IACCPAConsentData").apply();
        }
    }

    public static void useSecureConnections(boolean z) {
        IAConfigManager.a(z);
    }

    public static void setUserId(String str) {
        IAConfigManager.b(str);
    }

    public static String getUserId() {
        return IAConfigManager.o();
    }

    @Override // com.fyber.inneractive.sdk.config.j.a
    public final void onGlobalConfigChanged(j jVar, i iVar) {
        if (iVar == null || !iVar.a(GLOBAL_CONFIG_PARAM_FIRST_INIT_EVENT, false)) {
            return;
        }
        com.fyber.inneractive.sdk.util.m.a().post(new Runnable() { // from class: com.fyber.inneractive.sdk.external.InneractiveAdManager.3
            @Override // java.lang.Runnable
            public final void run() {
                if (IAConfigManager.s()) {
                    return;
                }
                IAConfigManager.t();
                new n.a(m.FIRST_OPENED, (InneractiveAdRequest) null, (e) null).b(null);
            }
        });
    }

    public static String getAppId() {
        return IAConfigManager.n.d;
    }

    @Deprecated
    public static void setDevPlatform(String str) {
        a.a.a = str;
    }

    @Deprecated
    public static String getDevPlatform() {
        return a.a.a;
    }

    public static boolean wasInitialized() {
        return a.a.c != null;
    }
}
