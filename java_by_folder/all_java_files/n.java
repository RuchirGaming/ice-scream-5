package com.adcolony.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Build;
import android.provider.Settings;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.sdk.AppLovinEventTypes;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.ReportDBAdapter;
import com.yodo1.mas.mediation.adcolony.BuildConfig;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class n {
    static final String i = "Production";
    static final int j = 2000;
    private static int k = 2;
    private String b;
    private boolean d;
    private String a = "";
    private final e c = new e();
    private JSONObject e = x.b();
    private String f = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
    private String g = "android_native";
    private String h = "";

    class a implements e0 {

        /* JADX INFO: renamed from: com.adcolony.sdk.n$a$a, reason: collision with other inner class name */
        class RunnableC0013a implements Runnable {
            final /* synthetic */ c0 a;

            RunnableC0013a(c0 c0Var) {
                this.a = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (n.this.f() < 14) {
                        new c(this.a, false).execute(new Void[0]);
                    } else {
                        new c(this.a, false).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                    }
                } catch (RuntimeException unused) {
                    new z.a().a("Error retrieving device info, disabling AdColony.").a(z.j);
                    AdColony.disable();
                } catch (StackOverflowError unused2) {
                    new z.a().a("StackOverflowError on info AsyncTask execution, disabling AdColony").a(z.j);
                    AdColony.disable();
                }
            }
        }

        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            s0.a(new RunnableC0013a(c0Var));
        }
    }

    class b implements Runnable {

        class a implements Runnable {
            final /* synthetic */ WebSettings a;

            a(WebSettings webSettings) {
                this.a = webSettings;
            }

            @Override // java.lang.Runnable
            public void run() {
                n.this.b = this.a.getUserAgentString();
                com.adcolony.sdk.a.c().l().a(n.this.b);
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextB;
            if (n.this.b != null || (contextB = com.adcolony.sdk.a.b()) == null) {
                return;
            }
            try {
                s0.b.execute(new a(new WebView(contextB).getSettings()));
            } catch (RuntimeException e) {
                new z.a().a(e.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(z.i);
                n.this.b = "";
                AdColony.disable();
            }
        }
    }

    n() {
    }

    String A() {
        return Build.MODEL;
    }

    int B() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 2;
        }
        int i2 = contextB.getResources().getConfiguration().orientation;
        if (i2 != 1) {
            return i2 != 2 ? 2 : 1;
        }
        return 0;
    }

    String C() {
        return Build.VERSION.RELEASE;
    }

    String D() {
        return BuildConfig.SDK_VERSION_NAME;
    }

    String E() {
        TelephonyManager telephonyManager;
        Context contextB = com.adcolony.sdk.a.b();
        return (contextB == null || (telephonyManager = (TelephonyManager) contextB.getSystemService("phone")) == null) ? "" : telephonyManager.getSimCountryIso();
    }

    int F() {
        return TimeZone.getDefault().getOffset(15L) / 60000;
    }

    String G() {
        return TimeZone.getDefault().getID();
    }

    String H() {
        return this.b;
    }

    void I() {
        this.c.a(false);
        com.adcolony.sdk.a.a("Device.get_info", new a());
    }

    boolean J() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        DisplayMetrics displayMetrics = contextB.getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((double) ((f * f) + (f2 * f2))) >= 6.0d;
    }

    void K() {
        s0.a(new b());
    }

    String b() {
        return this.a;
    }

    String c() {
        Context contextB = com.adcolony.sdk.a.b();
        return contextB == null ? "" : Settings.Secure.getString(contextB.getContentResolver(), TapjoyConstants.TJC_ADVERTISING_ID);
    }

    boolean d() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        try {
            return Settings.Secure.getInt(contextB.getContentResolver(), "limit_ad_tracking") != 0;
        } catch (Settings.SettingNotFoundException unused) {
            return false;
        }
    }

    String e() {
        Context contextB = com.adcolony.sdk.a.b();
        return contextB == null ? "" : Settings.Secure.getString(contextB.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
    }

    int f() {
        return Build.VERSION.SDK_INT;
    }

    double g() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 0.0d;
        }
        try {
            Intent intentRegisterReceiver = contextB.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return 0.0d;
            }
            int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra < 0 || intExtra2 < 0) {
                return 0.0d;
            }
            double d = intExtra;
            double d2 = intExtra2;
            Double.isNaN(d);
            Double.isNaN(d2);
            return d / d2;
        } catch (IllegalArgumentException unused) {
            return 0.0d;
        }
    }

    String h() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) contextB.getSystemService("phone");
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
        return networkOperatorName.length() == 0 ? "unknown" : networkOperatorName;
    }

    boolean i() {
        return Build.VERSION.SDK_INT < 23 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    String j() {
        return this.h;
    }

    String k() {
        return Locale.getDefault().getCountry();
    }

    int l() {
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone.inDaylightTime(new Date())) {
            return timeZone.getDSTSavings() / 60000;
        }
        return 0;
    }

    boolean m() {
        int i2;
        Context contextB = com.adcolony.sdk.a.b();
        return contextB != null && Build.VERSION.SDK_INT >= 29 && (i2 = contextB.getResources().getConfiguration().uiMode & 48) != 16 && i2 == 32;
    }

    float n() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 0.0f;
        }
        return contextB.getResources().getDisplayMetrics().density;
    }

    JSONObject o() {
        return a(-1L);
    }

    String p() {
        return J() ? "tablet" : "phone";
    }

    int q() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) contextB.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.densityDpi;
    }

    int r() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) contextB.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    int s() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) contextB.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    String t() {
        return Locale.getDefault().getLanguage();
    }

    JSONObject u() {
        return this.e;
    }

    boolean v() {
        return this.d;
    }

    String w() {
        return "";
    }

    String x() {
        return Build.MANUFACTURER;
    }

    int y() {
        ActivityManager activityManager;
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null || (activityManager = (ActivityManager) contextB.getSystemService("activity")) == null) {
            return 0;
        }
        return activityManager.getMemoryClass();
    }

    long z() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / ((long) 1048576);
    }

    void b(boolean z) {
        this.d = z;
    }

    void a(JSONObject jSONObject) {
        this.e = jSONObject;
    }

    void b(String str) {
        this.h = str;
    }

    private static class c extends AsyncTask<Void, Void, JSONObject> {
        private c0 a;
        private boolean b;

        c(c0 c0Var, boolean z) {
            this.a = c0Var;
            this.b = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONObject doInBackground(Void... voidArr) {
            if (Build.VERSION.SDK_INT < 14) {
                return null;
            }
            return com.adcolony.sdk.a.c().j().a(2000L);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(JSONObject jSONObject) {
            if (this.b) {
                new c0("Device.update_info", 1, jSONObject).d();
            } else {
                this.a.a(jSONObject).d();
            }
        }
    }

    void a(String str) {
        this.a = str;
    }

    void a(boolean z) {
        this.c.a(z);
    }

    String a() {
        return System.getProperty("os.arch").toLowerCase(Locale.ENGLISH);
    }

    String a(Context context) {
        return s0.c(context);
    }

    JSONObject a(long j2) {
        JSONObject jSONObjectB = x.b();
        i iVarC = com.adcolony.sdk.a.c();
        x.a(jSONObjectB, TapjoyConstants.TJC_CARRIER_NAME, h());
        x.a(jSONObjectB, "data_path", com.adcolony.sdk.a.c().y().b());
        x.b(jSONObjectB, "device_api", f());
        x.b(jSONObjectB, "display_width", s());
        x.b(jSONObjectB, "display_height", r());
        x.b(jSONObjectB, "screen_width", s());
        x.b(jSONObjectB, "screen_height", r());
        x.b(jSONObjectB, "display_dpi", q());
        x.a(jSONObjectB, TapjoyConstants.TJC_DEVICE_TYPE_NAME, p());
        x.a(jSONObjectB, "locale_language_code", t());
        x.a(jSONObjectB, "ln", t());
        x.a(jSONObjectB, "locale_country_code", k());
        x.a(jSONObjectB, "locale", k());
        x.a(jSONObjectB, TapjoyConstants.TJC_DEVICE_MAC_ADDRESS, w());
        x.a(jSONObjectB, "manufacturer", x());
        x.a(jSONObjectB, "device_brand", x());
        x.a(jSONObjectB, "media_path", com.adcolony.sdk.a.c().y().c());
        x.a(jSONObjectB, "temp_storage_path", com.adcolony.sdk.a.c().y().d());
        x.b(jSONObjectB, "memory_class", y());
        x.b(jSONObjectB, "network_speed", 20);
        x.b(jSONObjectB, "memory_used_mb", z());
        x.a(jSONObjectB, "model", A());
        x.a(jSONObjectB, "device_model", A());
        x.a(jSONObjectB, TapjoyConstants.TJC_SDK_TYPE, this.g);
        x.a(jSONObjectB, "sdk_version", D());
        x.a(jSONObjectB, "network_type", iVarC.q().a());
        x.a(jSONObjectB, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, C());
        x.a(jSONObjectB, "os_name", this.f);
        x.a(jSONObjectB, TapjoyConstants.TJC_PLATFORM, this.f);
        x.a(jSONObjectB, "arch", a());
        x.a(jSONObjectB, ReportDBAdapter.ReportColumns.COLUMN_USER_ID, x.i(iVarC.t().b(), ReportDBAdapter.ReportColumns.COLUMN_USER_ID));
        x.a(jSONObjectB, "app_id", iVarC.t().a());
        x.a(jSONObjectB, "app_bundle_name", s0.b());
        x.a(jSONObjectB, "app_bundle_version", s0.c());
        x.a(jSONObjectB, "battery_level", g());
        x.a(jSONObjectB, "cell_service_country_code", E());
        x.a(jSONObjectB, "timezone_ietf", G());
        x.b(jSONObjectB, "timezone_gmt_m", F());
        x.b(jSONObjectB, "timezone_dst_m", l());
        x.a(jSONObjectB, "launch_metadata", u());
        x.a(jSONObjectB, "controller_version", iVarC.d());
        int iB = B();
        k = iB;
        x.b(jSONObjectB, "current_orientation", iB);
        x.b(jSONObjectB, "cleartext_permitted", i());
        x.a(jSONObjectB, "density", n());
        x.b(jSONObjectB, "dark_mode", m());
        JSONArray jSONArrayA = x.a();
        if (s0.c("com.android.vending")) {
            jSONArrayA.put("google");
        }
        if (s0.c("com.amazon.venezia")) {
            jSONArrayA.put("amazon");
        }
        x.a(jSONObjectB, "available_stores", jSONArrayA);
        x.a(jSONObjectB, "permissions", s0.d(com.adcolony.sdk.a.b()));
        if (!this.c.a() && j2 > 0) {
            this.c.a(j2);
        }
        x.a(jSONObjectB, "advertiser_id", b());
        x.b(jSONObjectB, "limit_tracking", v());
        if (b() == null || b().equals("")) {
            x.a(jSONObjectB, "android_id_sha1", s0.b(e()));
        }
        return jSONObjectB;
    }
}
