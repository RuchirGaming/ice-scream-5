package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.Window;
import android.view.WindowInsets;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class m {
    private static String h;
    private static int i;
    private static final AtomicReference<a> j = new AtomicReference<>();
    private final k a;
    private final r b;
    private final Context c;
    private final Map<String, Object> d;
    private final Map<String, Object> f;
    private boolean g;
    private final Object e = new Object();
    private final AtomicReference<Integer> k = new AtomicReference<>();

    public static class a {
        public boolean a;
        public String b = "";
    }

    public static class b {
        public int a = -1;
        public int b = -1;
    }

    protected m(k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = kVar;
        this.b = kVar.z();
        this.c = kVar.J();
        this.d = n();
        this.f = p();
        H();
    }

    private boolean A() {
        return this.c.getPackageManager().hasSystemFeature(com.applovin.impl.sdk.utils.f.d() ? "android.software.leanback" : "android.hardware.type.television");
    }

    private boolean B() {
        SensorManager sensorManager = (SensorManager) this.c.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    private String C() {
        TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    private String D() {
        TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            this.b.b("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    private boolean E() {
        try {
            return F() || G();
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean F() {
        String str = Build.TAGS;
        return str != null && str.contains(b("lz}$blpz"));
    }

    private boolean G() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i2 = 0; i2 < 9; i2++) {
            if (new File(b(strArr[i2])).exists()) {
                return true;
            }
        }
        return false;
    }

    private void H() {
        this.a.Q().a(new com.applovin.impl.sdk.e.f(this.a, new com.applovin.impl.sdk.e.f.a() { // from class: com.applovin.impl.sdk.m.2
            @Override // com.applovin.impl.sdk.e.f.a
            public void a(a aVar) {
                m.j.set(aVar);
            }
        }), com.applovin.impl.sdk.e.o.a.ADVERTISING_INFO_COLLECTION);
        this.a.Q().a(new com.applovin.impl.sdk.e.y(this.a, true, new Runnable() { // from class: com.applovin.impl.sdk.m.3
            @Override // java.lang.Runnable
            public void run() {
                m.this.k.set(m.this.y());
            }
        }), com.applovin.impl.sdk.e.o.a.CACHING_OTHER);
    }

    private String a(int i2) {
        if (i2 == 1) {
            return "receiver";
        }
        if (i2 == 2) {
            return "speaker";
        }
        if (i2 == 4 || i2 == 3) {
            return "headphones";
        }
        if (i2 == 8) {
            return "bluetootha2dpoutput";
        }
        if (i2 == 13 || i2 == 19 || i2 == 5 || i2 == 6 || i2 == 12 || i2 == 11) {
            return "lineout";
        }
        if (i2 == 9 || i2 == 10) {
            return "hdmioutput";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    private Map<String, Object> a(Map<String, Object> map, boolean z) {
        a aVarJ;
        PowerManager powerManager;
        HashMap map2 = new HashMap(map);
        Point pointA = com.applovin.impl.sdk.utils.f.a(this.c);
        map2.put("dx", Integer.valueOf(pointA.x));
        map2.put("dy", Integer.valueOf(pointA.y));
        if (z) {
            aVarJ = j.get();
            if (aVarJ != null) {
                H();
            } else if (Utils.isMainThread()) {
                aVarJ = new a();
                map2.put("inc", true);
            } else {
                aVarJ = this.a.T().j();
            }
        } else {
            aVarJ = this.a.T().j();
        }
        String str = aVarJ.b;
        if (StringUtils.isValidString(str)) {
            map2.put("idfa", str);
        }
        map2.put("dnt", Boolean.valueOf(aVarJ.a));
        Boolean boolA = h.b().a(this.c);
        if (boolA != null) {
            map2.put("huc", boolA);
        }
        Boolean boolA2 = h.a().a(this.c);
        if (boolA2 != null) {
            map2.put("aru", boolA2);
        }
        Boolean boolA3 = h.c().a(this.c);
        if (boolA3 != null) {
            map2.put("dns", boolA3);
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dz)).booleanValue()) {
            b bVarS = s();
            map2.put("act", Integer.valueOf(bVarS.a));
            map2.put("acm", Integer.valueOf(bVarS.b));
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dI)).booleanValue()) {
            map2.put("adr", Boolean.valueOf(E()));
        }
        Integer numY = z ? this.k.get() : y();
        if (numY != null) {
            map2.put(TapjoyConstants.TJC_VOLUME, numY);
        }
        try {
            map2.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.c.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e) {
            this.b.b("DataCollector", "Unable to collect screen brightness", e);
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dL)).booleanValue()) {
            y.b(this.a);
            String strA = y.a();
            if (StringUtils.isValidString(strA)) {
                map2.put("ua", strA);
            }
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dB)).booleanValue()) {
            try {
                map2.put("fs", Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put("fs", -1);
                map2.put("tds", -1);
                this.b.b("DataCollector", "Unable to collect total & free space.", th);
            }
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dC)).booleanValue()) {
            ActivityManager activityManager = (ActivityManager) this.c.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                map2.put("fm", Long.valueOf(memoryInfo.availMem));
                map2.put("tm", Long.valueOf(memoryInfo.totalMem));
                map2.put("lmt", Long.valueOf(memoryInfo.threshold));
                map2.put("lm", Boolean.valueOf(memoryInfo.lowMemory));
            }
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dD)).booleanValue() && com.applovin.impl.sdk.utils.f.a("android.permission.READ_PHONE_STATE", this.c) && com.applovin.impl.sdk.utils.f.f()) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.c.getSystemService("phone")).getDataNetworkType()));
        }
        String str2 = (String) this.a.I().a(com.applovin.impl.sdk.c.b.dN);
        if (str2.equalsIgnoreCase(h)) {
            map2.put("wvvc", Integer.valueOf(i));
        } else {
            try {
                h = str2;
                PackageInfo packageInfo = this.c.getPackageManager().getPackageInfo(str2, 0);
                map2.put("wvvc", Integer.valueOf(packageInfo.versionCode));
                i = packageInfo.versionCode;
            } catch (Throwable unused) {
                i = 0;
            }
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dA)).booleanValue()) {
            String strV = v();
            if (!TextUtils.isEmpty(strV)) {
                map2.put("so", strV);
            }
        }
        map2.put("orientation_lock", o());
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dE)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(Utils.isVPNConnected()));
        }
        if (com.applovin.impl.sdk.utils.f.d() && (powerManager = (PowerManager) this.c.getSystemService("power")) != null) {
            map2.put("lpm", Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dO)).booleanValue() && this.a.ag() != null) {
            map2.put("da", Float.valueOf(this.a.ag().c()));
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dP)).booleanValue() && this.a.ag() != null) {
            map2.put("dm", Float.valueOf(this.a.ag().b()));
        }
        map2.put("mute_switch", Integer.valueOf(this.a.ah().a()));
        map2.put("network", com.applovin.impl.sdk.utils.g.f(this.a));
        String strW = w();
        if (StringUtils.isValidString(strW)) {
            map2.put("kb", strW);
        }
        return map2;
    }

    public static void a(final Context context) {
        new Thread(new Runnable() { // from class: com.applovin.impl.sdk.m.1
            @Override // java.lang.Runnable
            public void run() {
                m.j.set(m.c(context));
            }
        }).start();
    }

    private void a(Map<String, Object> map) {
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dF)).booleanValue() && !map.containsKey("af")) {
            map.put("af", Long.valueOf(t()));
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dG)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(u()));
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dM)).booleanValue()) {
            y.c(this.a);
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dL)).booleanValue()) {
            y.b(this.a);
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dK)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dH)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(q()));
        }
        map.put("htn", Boolean.valueOf(x()));
    }

    private boolean a(String str) {
        try {
            return Settings.Secure.getInt(this.c.getContentResolver(), str) == 1;
        } catch (Settings.SettingNotFoundException unused) {
            return false;
        }
    }

    private boolean a(String str, String str2) {
        Iterator<String> it = CollectionUtils.explode(str2).iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private String b(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = str.charAt(i2);
            for (int i3 = 9; i3 >= 0; i3--) {
                cArr[i2] = (char) (cArr[i2] ^ iArr[i3]);
            }
        }
        return new String(cArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a c(Context context) {
        if (r()) {
            try {
                a aVar = new a();
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                aVar.a = advertisingIdInfo.isLimitAdTrackingEnabled();
                aVar.b = advertisingIdInfo.getId();
                return aVar;
            } catch (Throwable th) {
                r.c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
            }
        } else {
            r.i("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
        }
        return new a();
    }

    private Map<String, String> m() {
        return Utils.stringifyObjectMap(a(null, true, false));
    }

    private Map<String, Object> n() {
        Map<String, String> metaData;
        HashMap map = new HashMap(32);
        map.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("brand", Build.MANUFACTURER);
        map.put("brand_name", Build.BRAND);
        map.put("hardware", Build.HARDWARE);
        map.put("sim", Boolean.valueOf(k()));
        map.put("aida", Boolean.valueOf(r()));
        map.put("locale", Locale.getDefault().toString());
        map.put("model", Build.MODEL);
        map.put("os", Build.VERSION.RELEASE);
        map.put(TapjoyConstants.TJC_PLATFORM, TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        map.put("revision", Build.DEVICE);
        map.put("tz_offset", Double.valueOf(z()));
        map.put("gy", Boolean.valueOf(B()));
        map.put(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, C());
        map.put("carrier", D());
        map.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.c)));
        map.put("tv", Boolean.valueOf(A()));
        DisplayMetrics displayMetrics = this.c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map.put("adns", Float.valueOf(displayMetrics.density));
            map.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            map.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            map.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            Point pointA = com.applovin.impl.sdk.utils.f.a(this.c);
            double dSqrt = Math.sqrt(Math.pow(pointA.x, 2.0d) + Math.pow(pointA.y, 2.0d));
            double d = displayMetrics.xdpi;
            Double.isNaN(d);
            map.put("screen_size_in", Double.valueOf(dSqrt / d));
        }
        map.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        if (this.a.g() && (metaData = Utils.getMetaData(this.a.p())) != null) {
            String str = metaData.get("GraphicsMemorySizeMegabytes");
            if (StringUtils.isValidString(str)) {
                try {
                    map.put("gms_mb", Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException unused) {
                    this.b.e("DataCollector", "Graphics memory size megabytes couldn't be parsed to an integer: " + str);
                }
            }
        }
        a(map);
        return map;
    }

    private String o() {
        int orientation = Utils.getOrientation(this.c);
        if (orientation == 1) {
            return "portrait";
        }
        return orientation == 2 ? "landscape" : "none";
    }

    private Map<String, Object> p() {
        PackageInfo packageInfo;
        HashMap map = new HashMap(20);
        PackageManager packageManager = this.c.getPackageManager();
        ApplicationInfo applicationInfo = this.c.getApplicationInfo();
        long jLastModified = new File(applicationInfo.sourceDir).lastModified();
        String installerPackageName = null;
        try {
            packageInfo = packageManager.getPackageInfo(this.c.getPackageName(), 0);
            try {
                installerPackageName = packageManager.getInstallerPackageName(applicationInfo.packageName);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            packageInfo = null;
        }
        map.put("app_name", packageManager.getApplicationLabel(applicationInfo));
        map.put(TapjoyConstants.TJC_APP_VERSION_NAME, packageInfo != null ? packageInfo.versionName : "");
        map.put("app_version_code", Integer.valueOf(packageInfo != null ? packageInfo.versionCode : -1));
        map.put("package_name", applicationInfo.packageName);
        map.put("vz", StringUtils.toShortSHA1Hash(applicationInfo.packageName));
        if (installerPackageName == null) {
            installerPackageName = "";
        }
        map.put("installer_name", installerPackageName);
        map.put("tg", com.applovin.impl.sdk.utils.n.a(this.a));
        map.put("debug", Boolean.valueOf(Utils.isPubInDebugMode(this.a.J())));
        map.put("ia", Long.valueOf(jLastModified));
        Long l = (Long) this.a.a(com.applovin.impl.sdk.c.d.d);
        if (l != null) {
            map.put("ia_v2", l);
        } else {
            this.a.a(com.applovin.impl.sdk.c.d.d, Long.valueOf(jLastModified));
        }
        map.put("sdk_version", AppLovinSdk.VERSION);
        String userEngagementSdkVersion = Utils.getUserEngagementSdkVersion();
        if (StringUtils.isValidString(userEngagementSdkVersion)) {
            map.put("ue_sdk_version", userEngagementSdkVersion);
        }
        map.put("api_did", this.a.a(com.applovin.impl.sdk.c.b.V));
        map.put("first_install", Boolean.valueOf(this.a.N()));
        map.put("first_install_v2", Boolean.valueOf(!this.a.O()));
        map.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        map.put("epv", Integer.valueOf(Utils.tryToGetExoPlayerVersionCode()));
        return map;
    }

    private boolean q() {
        ConnectivityManager connectivityManager;
        if (com.applovin.impl.sdk.utils.f.f() && (connectivityManager = (ConnectivityManager) this.c.getSystemService("connectivity")) != null) {
            try {
                return connectivityManager.getRestrictBackgroundStatus() == 3;
            } catch (Throwable th) {
                this.a.z().b("DataCollector", "Unable to collect constrained network info.", th);
            }
        }
        return false;
    }

    private static boolean r() {
        return Utils.checkClassExistence("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }

    private b s() {
        b bVar = new b();
        Intent intentRegisterReceiver = this.c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : -1;
        int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra <= 0 || intExtra2 <= 0) {
            bVar.b = -1;
        } else {
            bVar.b = (int) ((intExtra / intExtra2) * 100.0f);
        }
        bVar.a = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
        return bVar;
    }

    private long t() {
        List listAsList = Arrays.asList(StringUtils.emptyIfNull(Settings.Secure.getString(this.c.getContentResolver(), "enabled_accessibility_services")).split(":"));
        long j2 = listAsList.contains("AccessibilityMenuService") ? 256L : 0L;
        if (listAsList.contains("SelectToSpeakService")) {
            j2 |= 512;
        }
        if (listAsList.contains("SoundAmplifierService")) {
            j2 |= 2;
        }
        if (listAsList.contains("SpeechToTextAccessibilityService")) {
            j2 |= 128;
        }
        if (listAsList.contains("SwitchAccessService")) {
            j2 |= 4;
        }
        if ((this.c.getResources().getConfiguration().uiMode & 48) == 32) {
            j2 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        if (a("accessibility_enabled")) {
            j2 |= 8;
        }
        if (a("touch_exploration_enabled")) {
            j2 |= 16;
        }
        if (!com.applovin.impl.sdk.utils.f.d()) {
            return j2;
        }
        if (a("accessibility_display_inversion_enabled")) {
            j2 |= 32;
        }
        return a("skip_first_use_hints") ? j2 | 64 : j2;
    }

    private float u() {
        try {
            return Settings.System.getFloat(this.c.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e) {
            this.b.b("DataCollector", "Error collecting font scale", e);
            return -1.0f;
        }
    }

    private String v() {
        AudioManager audioManager = (AudioManager) this.c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (com.applovin.impl.sdk.utils.f.e()) {
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                String strA = a(audioDeviceInfo.getType());
                if (!TextUtils.isEmpty(strA)) {
                    sb.append(strA);
                    sb.append(",");
                }
            }
        } else {
            if (audioManager.isWiredHeadsetOn()) {
                sb.append("headphones");
                sb.append(",");
            }
            if (audioManager.isBluetoothA2dpOn()) {
                sb.append("bluetootha2dpoutput");
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            this.b.b("DataCollector", "No sound outputs detected");
        }
        return string;
    }

    private String w() {
        if (!com.applovin.impl.sdk.utils.f.f()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            LocaleList locales = this.c.getResources().getConfiguration().getLocales();
            for (int i2 = 0; i2 < locales.size(); i2++) {
                sb.append(locales.get(i2));
                sb.append(",");
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean x() {
        Activity activityAl;
        Window window;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        return (!com.applovin.impl.sdk.utils.f.g() || (activityAl = this.a.al()) == null || (window = activityAl.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || displayCutout.getSafeInsetTop() <= 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer y() {
        AudioManager audioManager = (AudioManager) this.c.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager == null) {
            return null;
        }
        return Integer.valueOf((int) (audioManager.getStreamVolume(3) * ((Float) this.a.a(com.applovin.impl.sdk.c.b.dJ)).floatValue()));
    }

    private double z() {
        double offset = TimeZone.getDefault().getOffset(new Date().getTime());
        Double.isNaN(offset);
        double dRound = Math.round((offset * 10.0d) / 3600000.0d);
        Double.isNaN(dRound);
        return dRound / 10.0d;
    }

    String a() {
        String strEncodeToString = Base64.encodeToString(new JSONObject(m()).toString().getBytes(Charset.defaultCharset()), 2);
        if (!((Boolean) this.a.a(com.applovin.impl.sdk.c.b.en)).booleanValue()) {
            return strEncodeToString;
        }
        return com.applovin.impl.sdk.utils.k.a(strEncodeToString, this.a.x(), Utils.getServerAdjustedUnixTimestampMillis(this.a));
    }

    public Map<String, Object> a(Map<String, String> map, boolean z, boolean z2) {
        HashMap map2 = new HashMap(64);
        Map<String, Object> mapA = a(z);
        Map<String, Object> mapG = g();
        Map<String, Object> mapI = i();
        if (z2) {
            map2.put("device_info", mapA);
            map2.put("app_info", mapG);
            if (mapI != null) {
                map2.put("connection_info", mapI);
            }
            if (map != null) {
                map2.put("ad_info", map);
            }
        } else {
            map2.putAll(mapA);
            map2.putAll(mapG);
            if (mapI != null) {
                map2.putAll(mapI);
            }
            if (map != null) {
                map2.putAll(map);
            }
        }
        map2.put("accept", "custom_size,launch_app,video");
        map2.put("format", "json");
        Utils.putObjectForStringIfValid("mediation_provider", this.a.s(), map2);
        Utils.putObjectForStringIfValid("plugin_version", (String) this.a.a(com.applovin.impl.sdk.c.b.dy), map2);
        if (!((Boolean) this.a.a(com.applovin.impl.sdk.c.b.em)).booleanValue()) {
            map2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.x());
        }
        map2.putAll(h());
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dV)).booleanValue()) {
            com.applovin.impl.sdk.d.g gVarR = this.a.R();
            map2.put("li", Long.valueOf(gVarR.b(com.applovin.impl.sdk.d.f.b)));
            map2.put("si", Long.valueOf(gVarR.b(com.applovin.impl.sdk.d.f.d)));
            map2.put("pf", Long.valueOf(gVarR.b(com.applovin.impl.sdk.d.f.h)));
            map2.put("mpf", Long.valueOf(gVarR.b(com.applovin.impl.sdk.d.f.o)));
            map2.put("gpf", Long.valueOf(gVarR.b(com.applovin.impl.sdk.d.f.i)));
            map2.put("asoac", Long.valueOf(gVarR.b(com.applovin.impl.sdk.d.f.m)));
        }
        map2.put("rid", UUID.randomUUID().toString());
        return map2;
    }

    public Map<String, Object> a(boolean z) {
        HashMap map;
        synchronized (this.e) {
            map = new HashMap(this.d);
        }
        return a(map, z);
    }

    public Map<String, Object> b() {
        return new HashMap(this.d);
    }

    public Map<String, Object> c() {
        return new HashMap(this.f);
    }

    public Map<String, Object> d() {
        return a(false);
    }

    public void e() {
        synchronized (this.e) {
            a(this.d);
        }
    }

    public boolean f() {
        return this.g;
    }

    public Map<String, Object> g() {
        HashMap map = new HashMap(this.f);
        map.put("test_ads", Boolean.valueOf(this.g));
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dr)).booleanValue()) {
            Utils.putObjectForStringIfValid("cuid", this.a.m(), map);
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.du)).booleanValue()) {
            map.put("compass_random_token", this.a.n());
        }
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dw)).booleanValue()) {
            map.put("applovin_random_token", this.a.o());
        }
        String name = this.a.q().getName();
        if (StringUtils.isValidString(name)) {
            map.put("user_segment_name", name);
        }
        return map;
    }

    public Map<String, Object> h() {
        HashMap map = new HashMap(5);
        map.put("sc", this.a.a(com.applovin.impl.sdk.c.b.aa));
        map.put("sc2", this.a.a(com.applovin.impl.sdk.c.b.ab));
        map.put("sc3", this.a.a(com.applovin.impl.sdk.c.b.ac));
        map.put("server_installed_at", this.a.a(com.applovin.impl.sdk.c.b.ad));
        Utils.putObjectForStringIfValid("persisted_data", (String) this.a.a(com.applovin.impl.sdk.c.d.y), map);
        return map;
    }

    public Map<String, Object> i() {
        com.applovin.impl.sdk.network.b.C0039b c0039bA = this.a.P().a();
        if (c0039bA == null) {
            return null;
        }
        HashMap map = new HashMap(4);
        map.put("lrm_ts_ms", Long.valueOf(c0039bA.a()));
        map.put("lrm_url", c0039bA.b());
        map.put("lrm_ct_ms", Long.valueOf(c0039bA.d()));
        map.put("lrm_rs", Long.valueOf(c0039bA.c()));
        return map;
    }

    public a j() {
        a aVarC = c(this.c);
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dq)).booleanValue()) {
            if (aVarC.a && !((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dp)).booleanValue()) {
                aVarC.b = "";
            }
            j.set(aVarC);
        } else {
            aVarC = new a();
        }
        this.g = StringUtils.isValidString(aVarC.b) ? this.a.p().getTestDeviceAdvertisingIds().contains(aVarC.b) : false;
        return aVarC;
    }

    public boolean k() {
        return a(Build.DEVICE, "goldfish,vbox") || a(Build.HARDWARE, "ranchu,generic,vbox") || a(Build.MANUFACTURER, "Genymotion") || a(Build.MODEL, "Android SDK built for x86");
    }
}
