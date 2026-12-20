package com.fyber.inneractive.sdk.config;

import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.fyber.inneractive.sdk.config.enums.Vendor;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.h.ac;
import com.fyber.inneractive.sdk.h.ai;
import com.fyber.inneractive.sdk.h.aj;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.ab;
import com.fyber.inneractive.sdk.util.ae;
import com.fyber.inneractive.sdk.util.ag;
import com.fyber.inneractive.sdk.util.an;
import com.fyber.inneractive.sdk.util.ao;
import com.fyber.inneractive.sdk.util.l;
import com.fyber.inneractive.sdk.util.m;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class IAConfigManager {
    private static long F;
    public static final IAConfigManager n = new IAConfigManager();
    private com.fyber.inneractive.sdk.h.y<a> B;
    private com.fyber.inneractive.sdk.h.y<com.fyber.inneractive.sdk.config.a.l> C;
    private d D;
    private final com.fyber.inneractive.sdk.dv.c.a E;
    private final com.fyber.inneractive.sdk.a.d G;
    private final com.fyber.inneractive.sdk.h.c H;
    private final Map<com.fyber.inneractive.sdk.util.r.b, com.fyber.inneractive.sdk.util.r.a> I;
    public String d;
    String f;
    String g;
    InneractiveUserConfig i;
    public String k;
    public List<String> l;
    private String p;
    private String q;
    private Context r;
    private List<OnConfigurationReadyAndValidListener> s;
    private j v;
    private k w;
    private an y;
    private com.fyber.inneractive.sdk.config.a.a z;
    String a = null;
    Map<String, s> b = new HashMap();
    Map<String, t> c = new HashMap();
    private c o = new c();
    boolean e = false;
    public final m h = new m();
    boolean j = true;
    private boolean t = false;
    private final com.fyber.inneractive.sdk.h.t u = new com.fyber.inneractive.sdk.h.t();
    public String m = "";
    private final y x = new y();
    private final ab A = new ab();

    public interface OnConfigurationReadyAndValidListener {
        void onConfigurationReadyAndValid(IAConfigManager iAConfigManager, boolean z, Exception exc);
    }

    public static class a {
        String a;
        String b;
        String c;
        String d;
        Map<String, s> e = new HashMap();
        Map<String, t> f = new HashMap();
        c g = new c();
    }

    IAConfigManager() {
        this.E = com.fyber.inneractive.sdk.util.l.a("com.google.android.gms.ads.MobileAds", "com.google.android.gms.ads.query.QueryInfoGenerationCallback") ? new com.fyber.inneractive.sdk.dv.c.b() : new com.fyber.inneractive.sdk.dv.c.c();
        this.G = new com.fyber.inneractive.sdk.a.d();
        this.H = new com.fyber.inneractive.sdk.h.c();
        this.I = new HashMap();
        this.s = new CopyOnWriteArrayList();
    }

    public static void a(Context context, String str, String str2, String str3) {
        IAConfigManager iAConfigManager = n;
        if (iAConfigManager.e) {
            return;
        }
        com.fyber.inneractive.sdk.h.t tVar = iAConfigManager.u;
        if (!tVar.b) {
            tVar.b = true;
            for (int i = 0; i < 4; i++) {
                tVar.c.submit(tVar.d);
            }
        }
        com.fyber.inneractive.sdk.m.i.a();
        com.fyber.inneractive.sdk.m.i.b();
        final an anVar = new an();
        iAConfigManager.y = anVar;
        anVar.b = context.getApplicationContext();
        com.fyber.inneractive.sdk.util.m.a.execute(new Runnable() { // from class: com.fyber.inneractive.sdk.util.an.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (an.this.b != null) {
                    SharedPreferences sharedPreferences = an.this.b.getSharedPreferences("fyber.ua", 0);
                    an.this.a = sharedPreferences.getString("ua", null);
                    if (!TextUtils.isEmpty(an.this.a)) {
                        IAlog.b("UserAgentProvider | populated user agent form shared prefs", new Object[0]);
                        an.this.c.compareAndSet(false, true);
                    }
                    an.a(an.this);
                }
            }
        });
        iAConfigManager.D = new d();
        j jVar = new j(context);
        iAConfigManager.v = jVar;
        iAConfigManager.w = new k(jVar);
        iAConfigManager.v.a();
        final com.fyber.inneractive.sdk.h.c cVar = iAConfigManager.H;
        Application application = (Application) context.getApplicationContext();
        if (!cVar.f) {
            cVar.f = true;
            cVar.b.start();
            cVar.c = new ag(cVar.b.getLooper(), cVar);
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.fyber.inneractive.sdk.h.c.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
            }

            public AnonymousClass1() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                if (c.this.c != null) {
                    c.this.c.removeMessages(20150330);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                if (c.this.c != null) {
                    c.this.c.sendEmptyMessageDelayed(20150330, 3500L);
                }
            }
        });
        iAConfigManager.v.a(new j.a() { // from class: com.fyber.inneractive.sdk.config.IAConfigManager.1
            @Override // com.fyber.inneractive.sdk.config.j.a
            public final void onGlobalConfigChanged(j jVar2, i iVar) {
                IAConfigManager.this.G.a();
                com.fyber.inneractive.sdk.h.c cVar2 = IAConfigManager.this.H;
                int iA = IAConfigManager.c().a.a("send_events_batch_interval", 30, -1);
                int i2 = iA >= 0 ? iA : 30;
                cVar2.e = true;
                cVar2.d = i2;
                cVar2.a();
                if (cVar2.c != null) {
                    cVar2.c.sendEmptyMessageDelayed(12312329, cVar2.d * 1000);
                }
            }
        });
        iAConfigManager.z = new com.fyber.inneractive.sdk.config.a.a(new com.fyber.inneractive.sdk.config.a.r());
        IAlog.b("Initializing config manager", new Object[0]);
        IAlog.b("Config manager: lib name = %s", str2);
        IAlog.b("Config manager: app version = %s", str3);
        final com.fyber.inneractive.sdk.util.s sVar = com.fyber.inneractive.sdk.util.s.a.a;
        sVar.a = context.getApplicationContext();
        if (sVar.a != null) {
            sVar.c = new com.fyber.inneractive.sdk.util.h.a() { // from class: com.fyber.inneractive.sdk.util.s.1
                public AnonymousClass1() {
                }

                @Override // com.fyber.inneractive.sdk.util.h.a
                public final void a(Location location) {
                    s.this.b = location;
                }
            };
            com.fyber.inneractive.sdk.util.h.a(sVar.a, sVar.c);
        }
        l lVar = l.a.a;
        if (lVar.a == null) {
            lVar.a = context;
            new Thread(new Runnable() { // from class: com.fyber.inneractive.sdk.config.p.1
                final /* synthetic */ Context a;
                final /* synthetic */ a b;

                AnonymousClass1() {
                    context = context;
                    aVar = lVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient") != null) {
                            Context context2 = context;
                            a aVar = aVar;
                            try {
                                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context2);
                                String id = advertisingIdInfo.getId();
                                IAlog.a("advertising id: %s", id);
                                boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                                IAlog.a("limit ad tracking: %s", Boolean.valueOf(zIsLimitAdTrackingEnabled));
                                aVar.a(id, zIsLimitAdTrackingEnabled, false);
                            } catch (Exception e) {
                                IAlog.a("Handled Exception:", new Object[0]);
                                IAlog.a(com.fyber.inneractive.sdk.util.q.a(e), new Object[0]);
                                IAlog.c("Advertising ID is not available. Please add Google Play Services library (v 4.0+) to improve your ad targeting. (relevant for devices running Android API 2.3 and above)", new Object[0]);
                            }
                        }
                        if (TextUtils.isEmpty(l.a())) {
                            Context context3 = context;
                            a aVar2 = aVar;
                            try {
                                ContentResolver contentResolver = context3.getContentResolver();
                                aVar2.a(Settings.Secure.getString(contentResolver, TapjoyConstants.TJC_ADVERTISING_ID), Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 0, true);
                            } catch (Settings.SettingNotFoundException unused) {
                            }
                        }
                    } catch (ClassNotFoundException e2) {
                        IAlog.e("SDK internal error: Make sure that Google Play Services for Mobile Ads is added to the compile dependencies of your project" + e2.toString(), new Object[0]);
                    }
                }
            }).start();
        }
        if (!str.matches("[0-9]+")) {
            IAlog.e("************************************************************************************************************************", new Object[0]);
            IAlog.e("*************************************** APP ID Must contain only numbers ***********************************************", new Object[0]);
            IAlog.e("*************************************** Are you sure that you are using the correct APP ID *****************************", new Object[0]);
            IAlog.e("************************************************************************************************************************", new Object[0]);
        }
        iAConfigManager.r = context;
        iAConfigManager.d = str;
        iAConfigManager.f = str2;
        iAConfigManager.g = str3;
        iAConfigManager.i = new InneractiveUserConfig();
        iAConfigManager.e = true;
        y yVar = iAConfigManager.x;
        yVar.b = new com.fyber.inneractive.sdk.config.b(yVar);
        com.fyber.inneractive.sdk.config.b bVar = yVar.b;
        if (!n.v.c) {
            n.v.a(bVar);
        }
        bVar.c = new ao(TimeUnit.MINUTES, n.v.a.a("session_duration", 30, 1));
        bVar.c.b = bVar.f;
        yVar.b("SESSION_STAMP", Long.toString(SystemClock.elapsedRealtime()));
        yVar.a = new com.fyber.inneractive.sdk.a.a.a((byte) 0);
        final com.fyber.inneractive.sdk.a.a.a aVar = yVar.a;
        com.fyber.inneractive.sdk.util.m.a(new Runnable() { // from class: com.fyber.inneractive.sdk.a.a.a.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Application applicationP = l.p();
                String strA = l.a("session_details.json", applicationP);
                if (!TextUtils.isEmpty(strA)) {
                    JSONObject jSONObject = null;
                    try {
                        jSONObject = new JSONObject(strA);
                    } catch (Throwable unused) {
                        IAlog.d("Failed parsing SessionCache", new Object[0]);
                    }
                    if (jSONObject != null) {
                        m.a().post(new Runnable() { // from class: com.fyber.inneractive.sdk.a.a.a.2.1
                            final /* synthetic */ JSONObject a;

                            AnonymousClass1() {
                                jSONObject = jSONObject;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                a aVar2 = a.this;
                                JSONObject jSONObject2 = jSONObject;
                                for (com.fyber.inneractive.sdk.a.a.a.b bVar2 : com.fyber.inneractive.sdk.a.a.a.b.values()) {
                                    if (bVar2 != com.fyber.inneractive.sdk.a.a.a.b.NONE) {
                                        JSONArray jSONArrayA = ae.a(jSONObject2, bVar2.name());
                                        for (int i2 = 0; i2 < jSONArrayA.length(); i2++) {
                                            b bVarA = b.a(jSONArrayA.optJSONObject(i2));
                                            if (bVarA != null && bVarA.a != 0) {
                                                aVar2.a(bVar2, bVarA);
                                            }
                                        }
                                    }
                                }
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("currentSession");
                                if (jSONObjectOptJSONObject != null) {
                                    c cVar2 = new c();
                                    JSONArray jSONArrayA2 = ae.a(jSONObjectOptJSONObject, AppLovinEventTypes.USER_VIEWED_CONTENT);
                                    for (int i3 = 0; i3 < jSONArrayA2.length(); i3++) {
                                        JSONObject jSONObjectA = ae.a(jSONArrayA2, i3);
                                        com.fyber.inneractive.sdk.a.a.a.b bVarA2 = com.fyber.inneractive.sdk.a.a.a.b.a(jSONObjectA.optString("type"), jSONObjectA.optString("subType"));
                                        b bVarA3 = b.a(jSONObjectA.optJSONObject("session_data"));
                                        if (bVarA3 != null) {
                                            cVar2.a.put(bVarA2, bVarA3);
                                        }
                                    }
                                    aVar2.a(cVar2);
                                }
                                a.this.d = true;
                            }
                        });
                        return;
                    } else {
                        applicationP.deleteFile("session_details.json");
                        a.this.d = true;
                        return;
                    }
                }
                a.this.d = true;
            }

            /* JADX INFO: renamed from: com.fyber.inneractive.sdk.a.a.a$2$1 */
            final class AnonymousClass1 implements Runnable {
                final /* synthetic */ JSONObject a;

                AnonymousClass1() {
                    jSONObject = jSONObject;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a aVar2 = a.this;
                    JSONObject jSONObject2 = jSONObject;
                    for (com.fyber.inneractive.sdk.a.a.a.b bVar2 : com.fyber.inneractive.sdk.a.a.a.b.values()) {
                        if (bVar2 != com.fyber.inneractive.sdk.a.a.a.b.NONE) {
                            JSONArray jSONArrayA = ae.a(jSONObject2, bVar2.name());
                            for (int i2 = 0; i2 < jSONArrayA.length(); i2++) {
                                b bVarA = b.a(jSONArrayA.optJSONObject(i2));
                                if (bVarA != null && bVarA.a != 0) {
                                    aVar2.a(bVar2, bVarA);
                                }
                            }
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("currentSession");
                    if (jSONObjectOptJSONObject != null) {
                        c cVar2 = new c();
                        JSONArray jSONArrayA2 = ae.a(jSONObjectOptJSONObject, AppLovinEventTypes.USER_VIEWED_CONTENT);
                        for (int i3 = 0; i3 < jSONArrayA2.length(); i3++) {
                            JSONObject jSONObjectA = ae.a(jSONArrayA2, i3);
                            com.fyber.inneractive.sdk.a.a.a.b bVarA2 = com.fyber.inneractive.sdk.a.a.a.b.a(jSONObjectA.optString("type"), jSONObjectA.optString("subType"));
                            b bVarA3 = b.a(jSONObjectA.optJSONObject("session_data"));
                            if (bVarA3 != null) {
                                cVar2.a.put(bVarA2, bVarA3);
                            }
                        }
                        aVar2.a(cVar2);
                    }
                    a.this.d = true;
                }
            }
        });
        ac acVar = new ac(new com.fyber.inneractive.sdk.h.r<a>() { // from class: com.fyber.inneractive.sdk.config.IAConfigManager.2
            @Override // com.fyber.inneractive.sdk.h.r
            public final /* synthetic */ void a(a aVar2, Exception exc, boolean z) {
                a aVar3 = aVar2;
                if (IAConfigManager.this.l == null) {
                    IAConfigManager iAConfigManager2 = IAConfigManager.this;
                    Context context2 = iAConfigManager2.r;
                    HashSet hashSet = new HashSet();
                    e.a(context2, hashSet);
                    if (hashSet.isEmpty()) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            hashSet.addAll(Arrays.asList(LocaleList.getDefault().toLanguageTags().split(",")));
                        } else {
                            Locale locale = Locale.getDefault();
                            if (locale != null) {
                                hashSet.add(locale.toString().replace("_", "-"));
                            }
                        }
                    }
                    iAConfigManager2.l = new ArrayList(hashSet);
                }
                if (aVar3 != null) {
                    if (aVar3.d != null) {
                        IAConfigManager.this.a = aVar3.d;
                    }
                    if (z) {
                        IAConfigManager.this.a(aVar3);
                    } else {
                        long unused = IAConfigManager.F = System.currentTimeMillis();
                        IAConfigManager.b(IAConfigManager.this, aVar3);
                    }
                } else if (exc instanceof com.fyber.inneractive.sdk.h.d) {
                    long unused2 = IAConfigManager.F = System.currentTimeMillis();
                }
                if (z) {
                    return;
                }
                IAConfigManager.a(IAConfigManager.this, IAConfigManager.v(), exc);
                if (IAConfigManager.v()) {
                    IAConfigManager.d(IAConfigManager.this);
                }
            }
        }, iAConfigManager.r, new com.fyber.inneractive.sdk.config.c());
        iAConfigManager.B = acVar;
        iAConfigManager.u.a(acVar);
        iAConfigManager.k = e.a();
        iAConfigManager.E.a();
    }

    public static void a() {
        n.e = false;
        com.fyber.inneractive.sdk.util.s sVar = com.fyber.inneractive.sdk.util.s.a.a;
        IAlog.b("%sdestroy called", "Location Manager: ");
        sVar.b();
        sVar.a(sVar.e);
        sVar.a(sVar.f);
        sVar.e = null;
        sVar.f = null;
        sVar.a = null;
        sVar.c = null;
    }

    public static void addListener(OnConfigurationReadyAndValidListener onConfigurationReadyAndValidListener) {
        n.s.add(onConfigurationReadyAndValidListener);
    }

    public static void removeListener(OnConfigurationReadyAndValidListener onConfigurationReadyAndValidListener) {
        n.s.remove(onConfigurationReadyAndValidListener);
    }

    private void b(Exception exc) {
        for (OnConfigurationReadyAndValidListener onConfigurationReadyAndValidListener : this.s) {
            if (onConfigurationReadyAndValidListener != null) {
                boolean zV = v();
                IAlog.a("notifying listener configuration state has been resolved", new Object[0]);
                onConfigurationReadyAndValidListener.onConfigurationReadyAndValid(this, zV, !zV ? exc : null);
            }
        }
    }

    public static an b() {
        return n.y;
    }

    public static j c() {
        return n.v;
    }

    public static com.fyber.inneractive.sdk.dv.c.a d() {
        return n.E;
    }

    public static com.fyber.inneractive.sdk.config.a.a e() {
        return n.z;
    }

    public static k f() {
        return n.w;
    }

    public static d g() {
        return n.D;
    }

    public static com.fyber.inneractive.sdk.h.s h() {
        return n.u;
    }

    public static void i() {
        IAConfigManager iAConfigManager = n;
        com.fyber.inneractive.sdk.h.y<a> yVar = iAConfigManager.B;
        if (yVar != null) {
            iAConfigManager.u.a(yVar);
        }
        if (n.v.c) {
            return;
        }
        n.v.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        this.q = aVar.c;
        this.p = aVar.b;
        this.b = aVar.e;
        this.c = aVar.f;
        this.o = aVar.g;
    }

    public static void a(InneractiveUserConfig inneractiveUserConfig) {
        n.i = inneractiveUserConfig;
        IAlog.b("config manager: setUserParams called with: age:" + inneractiveUserConfig.getAge() + " gender: " + inneractiveUserConfig.getGender() + " zip: " + inneractiveUserConfig.getZipCode(), new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022 A[DONT_INVERT] */
    public static boolean j() {
        boolean zV = v();
        boolean zBooleanValue = f.j().booleanValue();
        if (zV) {
            if (!(System.currentTimeMillis() - F <= 3600000)) {
                if (zBooleanValue) {
                    j jVar = n.v;
                    jVar.c = false;
                    com.fyber.inneractive.sdk.util.l.a(jVar.d);
                }
                i();
                n.G.a();
                final com.fyber.inneractive.sdk.m.i iVarA = com.fyber.inneractive.sdk.m.i.a();
                com.fyber.inneractive.sdk.util.m.a(new Runnable() { // from class: com.fyber.inneractive.sdk.m.i.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            i.this.c.evictAll();
                        } catch (Throwable unused) {
                        }
                    }
                });
            } else if (zBooleanValue) {
                if (zBooleanValue) {
                    j jVar2 = n.v;
                    jVar2.c = false;
                    com.fyber.inneractive.sdk.util.l.a(jVar2.d);
                }
                i();
                n.G.a();
                final com.fyber.inneractive.sdk.m.i iVarA2 = com.fyber.inneractive.sdk.m.i.a();
                com.fyber.inneractive.sdk.util.m.a(new Runnable() { // from class: com.fyber.inneractive.sdk.m.i.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            i.this.c.evictAll();
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } else if (zBooleanValue) {
            if (zBooleanValue) {
                j jVar3 = n.v;
                jVar3.c = false;
                com.fyber.inneractive.sdk.util.l.a(jVar3.d);
            }
            i();
            n.G.a();
            final com.fyber.inneractive.sdk.m.i iVarA3 = com.fyber.inneractive.sdk.m.i.a();
            com.fyber.inneractive.sdk.util.m.a(new Runnable() { // from class: com.fyber.inneractive.sdk.m.i.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        i.this.c.evictAll();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
        return zV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v() {
        return n.q != null;
    }

    public static String k() {
        return n.p;
    }

    public static void a(boolean z) {
        n.t = z;
        IAlog.b("config manager: useSecureConnections called with: isSecured: + %s", Boolean.valueOf(z));
        if (com.fyber.inneractive.sdk.util.p.a() || z) {
            return;
        }
        IAlog.d("************************************************************************************************************************", new Object[0]);
        IAlog.d("*** useSecureConnections was set to false while secure traffic is enabled in the network security config", new Object[0]);
        IAlog.d("***  The traffic will be Secured  ", new Object[0]);
        IAlog.d("************************************************************************************************************************", new Object[0]);
    }

    public static boolean l() {
        return n.t;
    }

    public static void a(String str) {
        n.m = str;
    }

    public static ab m() {
        return n.A;
    }

    public static y n() {
        return n.x;
    }

    public static class b extends Exception {
        /* synthetic */ b(byte b) {
            this();
        }

        private b() {
        }
    }

    static class c {
        Set<Vendor> a = new HashSet();

        c() {
        }

        final void a(Set<Vendor> set) {
            if (set != null) {
                for (Vendor vendor : set) {
                    if (vendor != null && !this.a.contains(vendor)) {
                        this.a.add(vendor);
                    }
                }
            }
        }
    }

    public static void b(String str) {
        if (com.fyber.inneractive.sdk.util.l.p() == null) {
            IAlog.d("setUsedId() was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        d dVar = n.D;
        if (com.fyber.inneractive.sdk.util.l.p() != null) {
            dVar.a();
            dVar.d = str;
            if (dVar.f != null) {
                if (!TextUtils.isEmpty(str)) {
                    dVar.f.edit().putString("keyUserID", str).apply();
                } else {
                    dVar.f.edit().remove("keyUserID").apply();
                }
            }
        }
    }

    public static String o() {
        return n.D.d;
    }

    public static String p() {
        return n.d;
    }

    public static void c(String str) {
        IAConfigManager iAConfigManager = n;
        iAConfigManager.d = str;
        iAConfigManager.a = "";
        Map<String, s> map = iAConfigManager.b;
        if (map != null) {
            map.clear();
        }
        Map<String, t> map2 = n.c;
        if (map2 != null) {
            map2.clear();
        }
        IAConfigManager iAConfigManager2 = n;
        iAConfigManager2.q = null;
        iAConfigManager2.p = "";
    }

    public static com.fyber.inneractive.sdk.a.d q() {
        return n.G;
    }

    public static com.fyber.inneractive.sdk.h.c r() {
        return n.H;
    }

    public static void a(com.fyber.inneractive.sdk.util.r.a aVar) {
        n.I.put(aVar.a(), aVar);
    }

    public static boolean a(com.fyber.inneractive.sdk.util.r.b bVar, String str) {
        com.fyber.inneractive.sdk.util.r.a aVar = n.I.get(bVar);
        if (aVar != null) {
            return aVar.a(str);
        }
        return false;
    }

    public static boolean s() {
        SharedPreferences sharedPreferences = com.fyber.inneractive.sdk.util.l.p().getSharedPreferences("IAConfigurationPreferences", 0);
        return sharedPreferences != null && sharedPreferences.contains("IAConfigFQE");
    }

    public static void t() {
        SharedPreferences sharedPreferences = com.fyber.inneractive.sdk.util.l.p().getSharedPreferences("IAConfigurationPreferences", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean("IAConfigFQE", true).apply();
        }
    }

    static /* synthetic */ void b(IAConfigManager iAConfigManager, a aVar) {
        if (aVar != null) {
            IAlog.b("Got new remote configuration from server:", new Object[0]);
            iAConfigManager.a(aVar);
        }
    }

    static /* synthetic */ void a(IAConfigManager iAConfigManager, boolean z, Exception exc) {
        int i;
        if (z) {
            iAConfigManager.b((Exception) null);
            return;
        }
        byte b2 = 0;
        boolean z2 = true;
        if (!(exc instanceof InvalidAppIdException) && !(exc instanceof FileNotFoundException) && (!(exc instanceof aj) ? !TextUtils.isEmpty(iAConfigManager.d.trim()) : (i = ((aj) exc).a) < 400 || i >= 500)) {
            z2 = false;
        }
        if (z2) {
            iAConfigManager.b(new InvalidAppIdException());
        } else {
            iAConfigManager.b(new b(b2));
        }
    }

    static /* synthetic */ void d(IAConfigManager iAConfigManager) {
        if (iAConfigManager.C == null) {
            iAConfigManager.C = new ac(new com.fyber.inneractive.sdk.h.r<com.fyber.inneractive.sdk.config.a.l>() { // from class: com.fyber.inneractive.sdk.config.IAConfigManager.3
                @Override // com.fyber.inneractive.sdk.h.r
                public final /* synthetic */ void a(com.fyber.inneractive.sdk.config.a.l lVar, Exception exc, boolean z) {
                    com.fyber.inneractive.sdk.config.a.l lVar2 = lVar;
                    if (lVar2 != null) {
                        IAlog.b("calling mergeRemoteFeaturesConfig fromCache: %b", Boolean.valueOf(z));
                        IAConfigManager.this.z.b = lVar2;
                    } else if (exc != null) {
                        if (exc instanceof com.fyber.inneractive.sdk.h.d) {
                            IAlog.b("remote features config not modified", new Object[0]);
                        } else {
                            IAlog.b("Config manager: Error getting or parsing remote config. Resetting configurable features", new Object[0]);
                            IAConfigManager.a(exc);
                        }
                    }
                }
            }, iAConfigManager.r, new com.fyber.inneractive.sdk.config.a.m());
        }
        int iP = iAConfigManager.C.p();
        if (iP == ai.c || iP == ai.b) {
            return;
        }
        iAConfigManager.u.a(iAConfigManager.C);
    }

    static /* synthetic */ void a(Exception exc) {
        new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.l.FATAL_FEATURES_CONFIG_ERROR).a("exception", exc.getClass().getName(), TJAdUnitConstants.String.MESSAGE, exc.getLocalizedMessage()).b(null);
    }
}
