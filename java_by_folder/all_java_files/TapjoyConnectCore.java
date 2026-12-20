package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.inmobi.unification.sdk.InitializationStatus;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.internal.bc;
import com.tapjoy.internal.bi;
import com.tapjoy.internal.cf;
import com.tapjoy.internal.ev;
import com.tapjoy.internal.fb;
import com.tapjoy.internal.fc;
import com.tapjoy.internal.fi;
import com.tapjoy.internal.fp;
import com.tapjoy.internal.ft;
import com.tapjoy.internal.gc;
import com.tapjoy.internal.gg;
import com.tapjoy.internal.hb;
import com.tapjoy.internal.he;
import com.tapjoy.internal.hp;
import com.tapjoy.internal.js;
import com.tapjoy.internal.kb;
import com.tapjoy.internal.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TapjoyConnectCore {
    public static final float DEFAULT_CURRENCY_MULTIPLIER = 1.0f;
    private static Set<String> aA = null;
    private static Integer aB = null;
    private static Integer aC = null;
    private static Integer aD = null;
    private static Long aE = null;
    private static Long aF = null;
    private static Long aG = null;
    private static String aH = null;
    private static Integer aI = null;
    private static Double aJ = null;
    private static Double aK = null;
    private static Long aL = null;
    private static Integer aM = null;
    private static Integer aN = null;
    private static Integer aO = null;
    private static String aP = null;
    private static String aQ = null;
    private static String aR = null;
    private static boolean af = false;
    private static PackageManager ag = null;
    private static TapjoyGpsHelper ah = null;
    private static String ak = null;
    private static String al = null;
    private static String am = null;
    private static String an = null;
    private static Integer ao = null;
    private static String ap = null;
    private static String aq = null;
    private static Long ar = null;
    private static String as = null;
    private static Integer at = null;
    private static Integer au = null;
    private static String av = null;
    private static String aw = null;
    private static String ax = null;
    private static String ay = null;
    private static String az = null;
    protected static boolean d = false;
    private static Context g = null;
    private static String h = null;
    private static TapjoyConnectCore i = null;
    private static TapjoyURLConnection j = null;
    private static TJConnectListener k = null;
    private static TJSetUserIDListener l = null;
    private static boolean m = false;
    private static boolean n = false;
    private long ab = 0;
    private boolean ac = false;
    private boolean ae = false;
    private static Vector<String> o = new Vector<>(Arrays.asList(TapjoyConstants.dependencyClassNames));
    private static String p = "";
    private static String q = "";
    private static String r = "";
    private static String s = "";
    private static String t = "";
    private static String u = "";
    private static String v = "";
    private static String w = "";
    private static String x = "";
    private static String y = "";
    private static String z = "";
    private static String A = "";
    private static int B = 1;
    private static float C = 1.0f;
    private static int D = 1;
    private static String E = "";
    private static String F = "";
    private static String G = "";
    private static String H = "";
    private static String I = "";
    private static String J = "";
    private static String K = "";
    private static String L = "";
    private static String M = "";
    private static String N = "";
    private static String O = "";
    private static String P = "";
    private static String Q = TapjoyConstants.TJC_PLUGIN_NATIVE;
    private static String R = "";
    private static String S = "";
    private static float T = 1.0f;
    private static boolean U = false;
    private static String V = "";
    private static String W = "";
    private static String X = "";
    private static String Y = "";
    private static Map<String, Object> Z = new HashMap();
    private static String aa = null;
    private static long ad = 0;
    protected static int a = 0;
    protected static int b = 0;
    protected static String c = "";
    protected static String e = "";
    protected static String f = "";
    private static Hashtable<String, Object> ai = TapjoyConnectFlag.CONNECT_FLAG_DEFAULTS;
    private static Map<String, Integer> aj = new ConcurrentHashMap();
    private static String aS = "";
    private static String aT = "";
    private static String aU = "";
    private static boolean aV = false;
    private static TJConnectListener aW = null;
    private static boolean aX = false;

    public static String getConnectURL() {
        return TapjoyConfig.TJC_CONNECT_SERVICE_URL;
    }

    static /* synthetic */ boolean e() {
        n = true;
        return true;
    }

    public static TapjoyConnectCore getInstance() {
        return i;
    }

    public static void requestTapjoyConnect(Context context, String str) throws TapjoyIntegrationException {
        requestTapjoyConnect(context, str, null);
    }

    public static void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable) throws TapjoyIntegrationException {
        requestTapjoyConnect(context, str, hashtable, null);
    }

    public static void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) throws TapjoyIntegrationException {
        try {
            fp fpVar = new fp(str);
            if (fpVar.a != fp.a.SDK_ANDROID) {
                throw new IllegalArgumentException("The given API key was not for Android.");
            }
            h = str;
            x = fpVar.b;
            O = fpVar.c;
            P = fpVar.d;
            if (hashtable != null) {
                ai.putAll(hashtable);
                gc.b().a(hashtable);
            }
            hb.a(context).i = str;
            k = tJConnectListener;
            if (i == null) {
                i = new TapjoyConnectCore();
            }
            TapjoyConnectCore tapjoyConnectCore = i;
            try {
                a(context);
                new Thread(new Runnable() { // from class: com.tapjoy.TapjoyConnectCore.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TapjoyConnectCore.a();
                        TapjoyConnectCore.this.completeConnectCall();
                    }
                }).start();
                tapjoyConnectCore.ae = true;
            } catch (TapjoyIntegrationException e2) {
                TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e2.getMessage()));
                g();
                ft.b.notifyObservers(Boolean.FALSE);
            } catch (TapjoyException e3) {
                TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e3.getMessage()));
                g();
                ft.b.notifyObservers(Boolean.FALSE);
            }
        } catch (IllegalArgumentException e4) {
            throw new TapjoyIntegrationException(e4.getMessage());
        }
    }

    public static void requestLimitedTapjoyConnect(Context context, String str, TJConnectListener tJConnectListener) throws TapjoyIntegrationException {
        try {
            fp fpVar = new fp(str);
            if (fpVar.a != fp.a.SDK_ANDROID) {
                throw new IllegalArgumentException("The given API key was not for Android.");
            }
            aS = fpVar.b;
            aT = fpVar.c;
            if (i == null) {
                i = new TapjoyConnectCore();
            }
            aW = tJConnectListener;
            TapjoyConnectCore tapjoyConnectCore = i;
            try {
                a(context);
                new Thread(new Runnable() { // from class: com.tapjoy.TapjoyConnectCore.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        TapjoyConnectCore.a();
                        TapjoyConnectCore.this.completeLimitedConnectCall();
                    }
                }).start();
            } catch (TapjoyIntegrationException e2) {
                TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e2.getMessage()));
                h();
                ft.b.notifyObservers(Boolean.FALSE);
            } catch (TapjoyException e3) {
                TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e3.getMessage()));
                h();
                ft.b.notifyObservers(Boolean.FALSE);
            }
            TapjoyLog.d("TapjoyConnect", "requestTapjoyConnect function complete");
        } catch (IllegalArgumentException e4) {
            TapjoyLog.d("TapjoyConnect", e4.getMessage());
            throw new TapjoyIntegrationException(e4.getMessage());
        }
    }

    private static void g() {
        if (!js.c(P)) {
            hb.a().a(g, h, "12.8.1", TapjoyConfig.TJC_ANALYTICS_SERVICE_URL, P, O);
        }
        TJConnectListener tJConnectListener = k;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure();
        }
    }

    private static void h() {
        TJConnectListener tJConnectListener = aW;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure();
        }
    }

    public void appPause() {
        this.ac = true;
    }

    public void appResume() {
        if (this.ac) {
            J();
            this.ac = false;
        }
    }

    public static Map<String, String> getURLParams() {
        Map<String, String> genericURLParams = getGenericURLParams();
        genericURLParams.putAll(getTimeStampAndVerifierParams());
        return genericURLParams;
    }

    public static Map<String, String> getLimitedURLParams() {
        Map<String, String> limitedGenericURLParams = getLimitedGenericURLParams();
        limitedGenericURLParams.putAll(getLimitedTimeStampAndVerifierParams());
        return limitedGenericURLParams;
    }

    public static Map<String, String> getGenericURLParams() {
        Map<String, String> mapI = i();
        TapjoyUtil.safePut(mapI, "app_id", x, true);
        return mapI;
    }

    public static Map<String, String> getLimitedGenericURLParams() {
        Map<String, String> mapI = i();
        TapjoyUtil.safePut(mapI, "app_id", aS, true);
        TapjoyUtil.safePut(mapI, TapjoyConstants.TJC_APP_GROUP_ID, aU, true);
        TapjoyUtil.safePut(mapI, TapjoyConstants.TJC_LIMITED, "true", true);
        return mapI;
    }

    private static Map<String, String> i() {
        HashMap map = new HashMap();
        map.putAll(j());
        map.putAll(o());
        return map;
    }

    private static Map<String, String> j() {
        HashMap map = new HashMap();
        map.putAll(k());
        map.putAll(l());
        map.putAll(m());
        map.putAll(n());
        map.putAll(gg.a().b());
        if (TapjoyCache.getInstance() != null && TapjoyCache.getInstance().getCachedOfferIDs() != null && TapjoyCache.getInstance().getCachedOfferIDs().length() > 0) {
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_CACHED_OFFERS, TapjoyCache.getInstance().getCachedOfferIDs(), true);
        }
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_CURRENCY_MULTIPLIER, Float.toString(T), true);
        return map;
    }

    public static Map<String, String> getTimeStampAndVerifierParams() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strA = a(jCurrentTimeMillis);
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, "timestamp", String.valueOf(jCurrentTimeMillis), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_VERIFIER, strA, true);
        return map;
    }

    public static Map<String, String> getLimitedTimeStampAndVerifierParams() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strB = b(jCurrentTimeMillis);
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, "timestamp", String.valueOf(jCurrentTimeMillis), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_VERIFIER, strB, true);
        return map;
    }

    private static Map<String, String> k() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PLUGIN, Q, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SDK_TYPE, R, true);
        TapjoyUtil.safePut(map, "app_id", x, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_LIBRARY_VERSION, z, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_LIBRARY_REVISION, TapjoyRevision.GIT_REVISION, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_BRIDGE_VERSION, A, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_OMSDK_VERSION, cf.a(), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_APP_VERSION_NAME, y, true);
        return map;
    }

    private static Map<String, String> l() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_NAME, t, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PLATFORM, G, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, w, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_MANUFACTURER, u, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_TYPE_NAME, v, true);
        StringBuilder sb = new StringBuilder();
        sb.append(D);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_SCREEN_LAYOUT_SIZE, sb.toString(), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_STORE_NAME, N, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_STORE_VIEW, String.valueOf(U), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_CARRIER_NAME, H, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_CARRIER_COUNTRY_CODE, I, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_MOBILE_NETWORK_CODE, K, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_MOBILE_COUNTRY_CODE, J, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, Locale.getDefault().getCountry(), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_LANGUAGE, Locale.getDefault().getLanguage(), true);
        String connectionType = getConnectionType();
        L = connectionType;
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_CONNECTION_TYPE, connectionType, true);
        String connectionSubType = getConnectionSubType();
        M = connectionSubType;
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_CONNECTION_SUBTYPE, connectionSubType, true);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(B);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_SCREEN_DENSITY, sb2.toString(), true);
        return map;
    }

    private static Map<String, String> m() {
        HashMap map = new HashMap();
        if (G()) {
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_ADVERTISING_ID, c, true);
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_AD_TRACKING_ENABLED, String.valueOf(d), true);
        }
        if ((H() && !G()) || !I()) {
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_ANDROID_ID, p, true);
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_MAC_ADDRESS, r, true);
        }
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_INSTALL_ID, s, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_ID, E, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_ADVERTISING_ID_CHECK_DISABLED, e, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_LEGACY_ID_FALLBACK_ALLOWED, f, true);
        int i2 = a;
        if (i2 != 0) {
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_PACKAGED_GOOGLE_PLAY_SERVICES_VERSION, Integer.toString(i2), true);
        }
        int i3 = b;
        if (i3 != 0) {
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_GOOGLE_PLAY_SERVICES_VERSION, Integer.toString(i3), true);
        }
        String str = q;
        if (str == null || str.length() == 0 || System.currentTimeMillis() - ad > TapjoyConstants.SESSION_ID_INACTIVITY_TIME) {
            q = J();
        } else {
            ad = System.currentTimeMillis();
        }
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_ID, q, true);
        return map;
    }

    private static Map<String, String> n() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_APP_GROUP_ID, V, true);
        TapjoyUtil.safePut(map, "store", W, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_ANALYTICS_API_KEY, X, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_MANAGED_DEVICE_ID, Y, true);
        return map;
    }

    private static Map<String, String> o() {
        HashMap map = new HashMap();
        s();
        map.putAll(p());
        map.putAll(q());
        map.putAll(r());
        return map;
    }

    private static Map<String, String> p() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_ANALYTICS_ID, ak, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PACKAGE_ID, al, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PACKAGE_SIGN, am, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_DISPLAY_DENSITY, aM);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_DISPLAY_WIDTH, aN);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_DISPLAY_HEIGHT, aO);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_COUNTRY_SIM, aP, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_DEVICE_TIMEZONE, aQ, true);
        return map;
    }

    private static Map<String, String> q() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PACKAGE_VERSION, an, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PACKAGE_REVISION, ao);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PACKAGE_DATA_VERSION, ap, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_INSTALLER, aq, true);
        if (js.c(N)) {
            TapjoyUtil.safePut(map, TapjoyConstants.TJC_STORE_NAME, aR, true);
        }
        return map;
    }

    private static Map<String, String> r() {
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_INSTALLED, ar);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_REFERRER, as, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_LEVEL, at);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_FRIEND_COUNT, au);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_1, av, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_2, aw, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_3, ax, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_4, ay, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_VARIABLE_5, az, true);
        Iterator<String> it = aA.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            TapjoyUtil.safePut(map, "user_tags[" + i2 + Constants.RequestParameters.RIGHT_BRACKETS, it.next(), true);
            i2++;
        }
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_WEEKLY_FREQUENCY, aB);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_USER_MONTHLY_FREQUENCY, aC);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_TOTAL_COUNT, aD);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_TOTAL_LENGTH, aE);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_LAST_AT, aF);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_SESSION_LAST_LENGTH, aG);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_CURRENCY, aH, true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_TOTAL_COUNT, aI);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_TOTAL_PRICE, aJ);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_LAST_PRICE, aK);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_PURCHASE_LAST_AT, aL);
        return map;
    }

    private static boolean a(Context context) throws TapjoyException {
        g = context;
        ag = context.getPackageManager();
        gg.a().a(context);
        gc.a().a(context);
        ah = new TapjoyGpsHelper(g);
        if (j == null) {
            j = new TapjoyURLConnection();
        }
        A();
        if (js.c(getConnectFlagValue("unit_test_mode"))) {
            D();
        }
        u();
        s();
        if (getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK).length() > 0) {
            f = getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK);
        }
        if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).length() > 0) {
            e = getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
        }
        if (getConnectFlagValue(TapjoyConnectFlag.USER_ID) != null && getConnectFlagValue(TapjoyConnectFlag.USER_ID).length() > 0) {
            TapjoyLog.i("TapjoyConnect", "Setting userID to: " + getConnectFlagValue(TapjoyConnectFlag.USER_ID));
            setUserID(getConnectFlagValue(TapjoyConnectFlag.USER_ID), null);
        }
        S = TapjoyUtil.getRedirectDomain(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
        if (ai == null) {
            return true;
        }
        t();
        return true;
    }

    private static void s() {
        fc fcVarA = hb.a(g).a(true);
        fb fbVar = fcVarA.d;
        ak = fbVar.h;
        al = fbVar.r;
        am = fbVar.s;
        aM = fbVar.m;
        aN = fbVar.n;
        aO = fbVar.o;
        aP = fbVar.u;
        aQ = fbVar.q;
        ev evVar = fcVarA.e;
        an = evVar.e;
        ao = evVar.f;
        ap = evVar.g;
        aq = evVar.h;
        aR = evVar.i;
        fi fiVar = fcVarA.f;
        ar = fiVar.s;
        as = fiVar.t;
        at = fiVar.J;
        au = fiVar.K;
        av = fiVar.L;
        aw = fiVar.M;
        ax = fiVar.N;
        ay = fiVar.O;
        az = fiVar.P;
        aA = new HashSet(fiVar.Q);
        aB = fiVar.u;
        aC = fiVar.v;
        aD = fiVar.x;
        aE = fiVar.y;
        aF = fiVar.z;
        aG = fiVar.A;
        aH = fiVar.B;
        aI = fiVar.C;
        aJ = fiVar.D;
        aK = fiVar.F;
        aL = fiVar.E;
    }

    private static void t() {
        TapjoyLog.i("TapjoyConnect", "Connect Flags:");
        TapjoyLog.i("TapjoyConnect", "--------------------");
        for (Map.Entry<String, Object> entry : ai.entrySet()) {
            TapjoyLog.i("TapjoyConnect", "key: " + entry.getKey() + ", value: " + Uri.encode(entry.getValue().toString()));
        }
        TapjoyLog.i("TapjoyConnect", "hostURL: [" + getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL) + Constants.RequestParameters.RIGHT_BRACKETS);
        TapjoyLog.i("TapjoyConnect", "redirectDomain: [" + S + Constants.RequestParameters.RIGHT_BRACKETS);
        TapjoyLog.i("TapjoyConnect", "--------------------");
    }

    private static void u() throws TapjoyException {
        String string = Settings.Secure.getString(g.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
        p = string;
        if (string != null) {
            p = string.toLowerCase();
        }
        try {
            y = ag.getPackageInfo(g.getPackageName(), 0).versionName;
            v = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
            G = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
            t = Build.MODEL;
            u = Build.MANUFACTURER;
            w = Build.VERSION.RELEASE;
            z = "12.8.1";
            A = TapjoyConstants.TJC_BRIDGE_VERSION_NUMBER;
            v();
            w();
            x();
            y();
            z();
        } catch (PackageManager.NameNotFoundException e2) {
            throw new TapjoyException(e2.getMessage());
        }
    }

    private static void v() {
        try {
            if (Build.VERSION.SDK_INT > 3) {
                TapjoyDisplayMetricsUtil tapjoyDisplayMetricsUtil = new TapjoyDisplayMetricsUtil(g);
                B = tapjoyDisplayMetricsUtil.getScreenDensityDPI();
                C = tapjoyDisplayMetricsUtil.getScreenDensityScale();
                D = tapjoyDisplayMetricsUtil.getScreenLayoutSize();
            }
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "Error getting screen density/dimensions/layout: " + e2.toString());
        }
    }

    private static void w() {
        WifiInfo connectionInfo;
        if (f("android.permission.ACCESS_WIFI_STATE")) {
            try {
                WifiManager wifiManager = (WifiManager) g.getSystemService("wifi");
                if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
                    return;
                }
                String macAddress = connectionInfo.getMacAddress();
                r = macAddress;
                if (macAddress != null) {
                    r = macAddress.replace(":", "").toLowerCase();
                    return;
                }
                return;
            } catch (Exception e2) {
                TapjoyLog.e("TapjoyConnect", "Error getting device mac address: " + e2.toString());
                return;
            }
        }
        TapjoyLog.d("TapjoyConnect", "*** ignore macAddress");
    }

    private static void x() {
        TelephonyManager telephonyManager = (TelephonyManager) g.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                H = telephonyManager.getNetworkOperatorName();
                I = telephonyManager.getNetworkCountryIso();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null) {
                    if (networkOperator.length() == 5 || networkOperator.length() == 6) {
                        J = networkOperator.substring(0, 3);
                        K = networkOperator.substring(3);
                    }
                }
            } catch (SecurityException unused) {
                TapjoyLog.i("TapjoyConnect", "Error accessing network operator info");
            }
        }
    }

    private static void y() {
        SharedPreferences sharedPreferences = g.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        String string = sharedPreferences.getString(TapjoyConstants.PREF_INSTALL_ID, "");
        s = string;
        if (string == null || string.length() == 0) {
            try {
                s = TapjoyUtil.SHA256(UUID.randomUUID().toString() + System.currentTimeMillis());
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(TapjoyConstants.PREF_INSTALL_ID, s);
                editorEdit.apply();
            } catch (Exception e2) {
                TapjoyLog.e("TapjoyConnect", "Error generating install id: " + e2.toString());
            }
        }
    }

    private static void z() {
        if (getConnectFlagValue(TapjoyConnectFlag.STORE_NAME) != null && getConnectFlagValue(TapjoyConnectFlag.STORE_NAME).length() > 0) {
            N = getConnectFlagValue(TapjoyConnectFlag.STORE_NAME);
            if (!new ArrayList(Arrays.asList(TapjoyConnectFlag.STORE_ARRAY)).contains(N)) {
                TapjoyLog.w("TapjoyConnect", "Warning -- undefined STORE_NAME: " + N);
            }
        }
        try {
            U = e(N);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "Error trying to detect store intent on devicee: " + e2.toString());
        }
    }

    private static void A() {
        if (ai == null) {
            ai = new Hashtable<>();
        }
        B();
        C();
    }

    private static void B() {
        try {
            if (ag != null) {
                ApplicationInfo applicationInfo = ag.getApplicationInfo(g.getPackageName(), 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    for (String str : TapjoyConnectFlag.FLAG_ARRAY) {
                        String string = applicationInfo.metaData.getString("tapjoy.".concat(String.valueOf(str)));
                        if (string != null) {
                            TapjoyLog.d("TapjoyConnect", "Found manifest flag: " + str + ", " + string);
                            a(str, string);
                        }
                    }
                    TapjoyLog.d("TapjoyConnect", "Metadata successfully loaded");
                    return;
                }
                TapjoyLog.d("TapjoyConnect", "No metadata present.");
            }
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error reading manifest meta-data -- " + e2.toString()));
        }
    }

    private static void C() {
        int identifier = g.getResources().getIdentifier("raw/tapjoy_config", null, g.getPackageName());
        Properties properties = new Properties();
        try {
            properties.load(g.getResources().openRawResource(identifier));
            a(properties);
        } catch (Exception unused) {
        }
    }

    private static void a(Properties properties) {
        Enumeration enumerationKeys = properties.keys();
        while (enumerationKeys.hasMoreElements()) {
            try {
                String str = (String) enumerationKeys.nextElement();
                a(str, (String) properties.get(str));
            } catch (ClassCastException unused) {
                TapjoyLog.e("TapjoyConnect", "Error parsing configuration properties in tapjoy_config.txt");
            }
        }
    }

    private static void D() throws TapjoyIntegrationException {
        try {
            List listAsList = Arrays.asList(ag.getPackageInfo(g.getPackageName(), 1).activities);
            if (listAsList != null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    a((ActivityInfo) it.next());
                }
            }
            if (o.size() != 0) {
                if (o.size() == 1) {
                    throw new TapjoyIntegrationException("Missing " + o.size() + " dependency class in manifest: " + o.toString());
                }
                throw new TapjoyIntegrationException("Missing " + o.size() + " dependency classes in manifest: " + o.toString());
            }
            E();
            F();
            if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).equals("true")) {
                TapjoyLog.i("TapjoyConnect", "Skipping integration check for Google Play Services and Advertising ID. Do this only if you do not have access to Google Play Services.");
            } else {
                ah.checkGooglePlayIntegration();
            }
        } catch (Exception unused) {
            throw new TapjoyIntegrationException("Error while getting package info.");
        }
    }

    private static void E() throws TapjoyIntegrationException {
        Vector vector = new Vector();
        for (String str : TapjoyConstants.dependencyPermissions) {
            if (!f(str)) {
                vector.add(str);
            }
        }
        if (vector.size() != 0) {
            if (vector.size() == 1) {
                throw new TapjoyIntegrationException("Missing 1 permission in manifest: " + vector.toString());
            }
            throw new TapjoyIntegrationException("Missing " + vector.size() + " permissions in manifest: " + vector.toString());
        }
        Vector vector2 = new Vector();
        for (String str2 : TapjoyConstants.optionalPermissions) {
            if (!f(str2)) {
                vector2.add(str2);
            }
        }
        if (vector2.size() != 0) {
            if (vector2.size() == 1) {
                TapjoyLog.w("TapjoyConnect", "WARNING -- " + vector2.toString() + " permission was not found in manifest. The exclusion of this permission could cause problems.");
                return;
            }
            TapjoyLog.w("TapjoyConnect", "WARNING -- " + vector2.toString() + " permissions were not found in manifest. The exclusion of these permissions could cause problems.");
        }
    }

    private static void F() throws TapjoyIntegrationException {
        try {
            try {
                Class.forName("com.tapjoy.TJAdUnitJSBridge").getMethod(TJAdUnitConstants.String.CLOSE_REQUESTED, Boolean.class);
            } catch (NoSuchMethodException unused) {
                throw new TapjoyIntegrationException("Try configuring Proguard or other code obfuscators to ignore com.tapjoy classes. Visit http://dev.tapjoy.comfor more information.");
            }
        } catch (ClassNotFoundException unused2) {
            throw new TapjoyIntegrationException("ClassNotFoundException: com.tapjoy.TJAdUnitJSBridge was not found.");
        }
    }

    private static boolean G() {
        String str = c;
        return str != null && str.length() > 0;
    }

    private static boolean H() {
        return getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK).equals("true");
    }

    private static boolean I() {
        return (ah.isGooglePlayServicesAvailable() && ah.isGooglePlayManifestConfigured()) || getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) == null || !getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).equals("true");
    }

    private static void a(ActivityInfo activityInfo) throws TapjoyIntegrationException {
        if (o.contains(activityInfo.name)) {
            int iIndexOf = o.indexOf(activityInfo.name);
            try {
                Class.forName(o.get(iIndexOf));
                Vector vector = new Vector();
                if ((activityInfo.configChanges & 128) != 128) {
                    vector.add("orientation");
                }
                if ((activityInfo.configChanges & 32) != 32) {
                    vector.add("keyboardHidden");
                }
                if (vector.size() != 0) {
                    if (vector.size() == 1) {
                        throw new TapjoyIntegrationException(vector.toString() + " property is not specified in manifest configChanges for " + o.get(iIndexOf));
                    }
                    throw new TapjoyIntegrationException(vector.toString() + " properties are not specified in manifest configChanges for " + o.get(iIndexOf));
                }
                if (Build.VERSION.SDK_INT >= 13 && (activityInfo.configChanges & 1024) != 1024) {
                    TapjoyLog.w("TapjoyConnect", "WARNING -- screenSize property is not specified in manifest configChanges for " + o.get(iIndexOf));
                }
                if (Build.VERSION.SDK_INT >= 11 && activityInfo.name.equals("com.tapjoy.TJAdUnitActivity") && (activityInfo.flags & 512) != 512) {
                    throw new TapjoyIntegrationException("'hardwareAccelerated' property not specified in manifest for " + o.get(iIndexOf));
                }
                o.remove(iIndexOf);
            } catch (ClassNotFoundException unused) {
                throw new TapjoyIntegrationException("[ClassNotFoundException] Could not find dependency class " + o.get(iIndexOf));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00dd A[Catch: all -> 0x0151, RuntimeException -> 0x0154, IOException -> 0x015e, TRY_ENTER, TryCatch #7 {IOException -> 0x015e, RuntimeException -> 0x0154, all -> 0x0151, blocks: (B:3:0x0004, B:23:0x00ba, B:26:0x00c0, B:35:0x00dd, B:37:0x00fb, B:39:0x0107, B:42:0x0125, B:36:0x00e5, B:28:0x00cc, B:30:0x00d0), top: B:73:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5 A[Catch: all -> 0x0151, RuntimeException -> 0x0154, IOException -> 0x015e, TryCatch #7 {IOException -> 0x015e, RuntimeException -> 0x0154, all -> 0x0151, blocks: (B:3:0x0004, B:23:0x00ba, B:26:0x00c0, B:35:0x00dd, B:37:0x00fb, B:39:0x0107, B:42:0x0125, B:36:0x00e5, B:28:0x00cc, B:30:0x00d0), top: B:73:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0125 A[Catch: all -> 0x0151, RuntimeException -> 0x0154, IOException -> 0x015e, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x015e, RuntimeException -> 0x0154, all -> 0x0151, blocks: (B:3:0x0004, B:23:0x00ba, B:26:0x00c0, B:35:0x00dd, B:37:0x00fb, B:39:0x0107, B:42:0x0125, B:36:0x00e5, B:28:0x00cc, B:30:0x00d0), top: B:73:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static boolean a(String str, boolean z2) throws Throwable {
        bi biVar;
        long jLongValue;
        gc gcVarA;
        Object obj;
        try {
            try {
                bi biVarB = bi.b(str);
                try {
                    Map<String, Object> mapD = biVarB.d();
                    String strA = js.a((String) mapD.get("override_service_url"));
                    if (!js.c(strA)) {
                        getInstance();
                        a(TapjoyConnectFlag.SERVICE_URL, strA);
                    }
                    String strA2 = js.a((String) mapD.get(TapjoyConstants.TJC_APP_GROUP_ID));
                    String strA3 = js.a((String) mapD.get("store"));
                    String strA4 = js.a((String) mapD.get(TapjoyConstants.TJC_ANALYTICS_API_KEY));
                    Object obj2 = mapD.get("user_token_config");
                    String strA5 = js.a((String) mapD.get(TapjoyConstants.TJC_MANAGED_DEVICE_ID));
                    Object obj3 = mapD.get("cache_max_age");
                    fp fpVar = new fp(strA4);
                    if (fpVar.a != fp.a.RPC_ANALYTICS) {
                        throw new IOException("Invalid analytics_api_key");
                    }
                    String strA6 = fp.a(fpVar.b);
                    String str2 = fpVar.c;
                    if (strA2 == null) {
                        strA2 = strA6;
                    }
                    hb.a().a(g, strA4, "12.8.1", TapjoyConfig.TJC_ANALYTICS_SERVICE_URL, strA6, str2);
                    V = strA2;
                    W = strA3;
                    X = strA4;
                    Y = strA5;
                    if (obj2 instanceof Map) {
                        Z = (Map) obj2;
                    }
                    if (!js.c(strA) && m) {
                        setUserID(E, null);
                    }
                    biVarB.close();
                    if (!z2) {
                        try {
                            if (obj3 instanceof String) {
                                jLongValue = Long.parseLong(((String) obj3).trim());
                            } else {
                                if (obj3 instanceof Number) {
                                    jLongValue = ((Number) obj3).longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (jLongValue <= 0) {
                                    TapjoyAppSettings.getInstance().removeConnectResult();
                                } else {
                                    TapjoyAppSettings.getInstance().saveConnectResultAndParams(str, L(), (jLongValue * 1000) + u.b());
                                }
                                gcVarA = gc.a();
                                obj = mapD.get(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS);
                                if (obj instanceof Map) {
                                    try {
                                        gcVarA.a.a((Map) obj);
                                        gcVarA.c().edit().putString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, bc.a(obj)).apply();
                                    } catch (Exception unused) {
                                    }
                                } else if (obj == null) {
                                    gcVarA.a.a((Map) null);
                                    gcVarA.c().edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                                }
                            }
                        } catch (NumberFormatException unused2) {
                        }
                        if (jLongValue <= 0) {
                            TapjoyAppSettings.getInstance().removeConnectResult();
                        } else {
                            TapjoyAppSettings.getInstance().saveConnectResultAndParams(str, L(), (jLongValue * 1000) + u.b());
                        }
                        gcVarA = gc.a();
                        obj = mapD.get(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS);
                        if (obj instanceof Map) {
                            gcVarA.a.a((Map) obj);
                            gcVarA.c().edit().putString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, bc.a(obj)).apply();
                        } else if (obj == null) {
                            gcVarA.a.a((Map) null);
                            gcVarA.c().edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                        }
                    }
                    kb.a(null);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    biVar = biVarB;
                    TapjoyLog.v("TapjoyConnect", e.getMessage());
                    kb.a(biVar);
                    return false;
                } catch (RuntimeException e3) {
                    e = e3;
                    biVar = biVarB;
                    TapjoyLog.v("TapjoyConnect", e.getMessage());
                    kb.a(biVar);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    biVar = biVarB;
                    kb.a(biVar);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e = e4;
            biVar = null;
        } catch (RuntimeException e5) {
            e = e5;
            biVar = null;
        } catch (Throwable th3) {
            th = th3;
            biVar = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    private static boolean c(String str) throws Throwable {
        RuntimeException e2;
        bi biVarB;
        IOException e3;
        ?? r1 = 0;
        try {
            try {
                biVarB = bi.b(str);
                try {
                    Map<String, Object> mapD = biVarB.d();
                    String strA = js.a((String) mapD.get("override_service_url"));
                    if (!js.c(strA)) {
                        getInstance();
                        a(TapjoyConnectFlag.SERVICE_URL, strA);
                    }
                    String strA2 = js.a((String) mapD.get(TapjoyConstants.TJC_APP_GROUP_ID));
                    String strA3 = js.a((String) mapD.get("store"));
                    String strA4 = js.a((String) mapD.get(TapjoyConstants.TJC_ANALYTICS_API_KEY));
                    Object obj = mapD.get("user_token_config");
                    String strA5 = js.a((String) mapD.get(TapjoyConstants.TJC_MANAGED_DEVICE_ID));
                    fp fpVar = new fp(strA4);
                    if (fpVar.a != fp.a.RPC_ANALYTICS) {
                        throw new IOException("Invalid analytics_api_key");
                    }
                    String strA6 = fp.a(fpVar.b);
                    if (strA2 == null) {
                        strA2 = strA6;
                    }
                    aU = strA2;
                    W = strA3;
                    Y = strA5;
                    if (obj instanceof Map) {
                        Z = (Map) obj;
                    }
                    biVarB.close();
                    kb.a(null);
                    return true;
                } catch (IOException e4) {
                    e3 = e4;
                    TapjoyLog.v("TapjoyConnect", e3.getMessage());
                    kb.a(biVarB);
                    return false;
                } catch (RuntimeException e5) {
                    e2 = e5;
                    TapjoyLog.v("TapjoyConnect", e2.getMessage());
                    kb.a(biVarB);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                r1 = str;
                kb.a(r1);
                throw th;
            }
        } catch (IOException e6) {
            e3 = e6;
            biVarB = null;
        } catch (RuntimeException e7) {
            e2 = e7;
            biVarB = null;
        } catch (Throwable th2) {
            th = th2;
            kb.a(r1);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static boolean d(String str) throws Throwable {
        RuntimeException e2;
        bi biVarB;
        IOException e3;
        ?? r1 = 0;
        try {
            try {
                biVarB = bi.b(str);
                try {
                    if (!biVarB.a()) {
                        biVarB.close();
                        kb.a(null);
                        TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Completed Pay-Per-Action call failed."));
                        return false;
                    }
                    biVarB.s();
                    TapjoyLog.d("TapjoyConnect", "Successfully sent completed Pay-Per-Action to Tapjoy server.");
                    biVarB.close();
                    kb.a(null);
                    return true;
                } catch (IOException e4) {
                    e3 = e4;
                    TapjoyLog.v("TapjoyConnect", e3.getMessage());
                    kb.a(biVarB);
                } catch (RuntimeException e5) {
                    e2 = e5;
                    TapjoyLog.v("TapjoyConnect", e2.getMessage());
                    kb.a(biVarB);
                }
            } catch (Throwable th) {
                th = th;
                r1 = str;
                kb.a(r1);
                throw th;
            }
        } catch (IOException e6) {
            e3 = e6;
            biVarB = null;
        } catch (RuntimeException e7) {
            e2 = e7;
            biVarB = null;
        } catch (Throwable th2) {
            th = th2;
            kb.a(r1);
            throw th;
        }
    }

    public void release() {
        i = null;
        j = null;
        TapjoyLog.d("TapjoyConnect", "Releasing core static instance.");
    }

    public static String getAppID() {
        return x;
    }

    public static String getLimitedAppID() {
        return aS;
    }

    public static String getUserID() {
        return E;
    }

    public static String getHostURL() {
        return getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL);
    }

    public static String getPlacementURL() {
        return getConnectFlagValue(TapjoyConnectFlag.PLACEMENT_URL);
    }

    public static String getRedirectDomain() {
        return S;
    }

    public static String getCarrierName() {
        return H;
    }

    public static String getConnectionType() {
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g.getSystemService("connectivity");
            if (connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null) {
                int type = connectivityManager.getActiveNetworkInfo().getType();
                str = (type == 1 || type == 6) ? "wifi" : TapjoyConstants.TJC_CONNECTION_TYPE_MOBILE;
                TapjoyLog.d("TapjoyConnect", "connectivity: " + connectivityManager.getActiveNetworkInfo().getType());
                TapjoyLog.d("TapjoyConnect", "connection_type: ".concat(str));
            }
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "getConnectionType error: " + e2.toString());
        }
        return str;
    }

    public static String getConnectionSubType() {
        String subtypeName = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "";
            }
            subtypeName = connectivityManager.getActiveNetworkInfo().getSubtypeName();
            TapjoyLog.d("TapjoyConnect", "connection_sub_type: ".concat(String.valueOf(subtypeName)));
            return subtypeName;
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "getConnectionSubType error: " + e2.toString());
            return subtypeName;
        }
    }

    private static boolean e(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (str.length() > 0) {
            return false;
        }
        intent.setData(Uri.parse("market://details"));
        return ag.queryIntentActivities(intent, 0).size() > 0;
    }

    private static String J() {
        TapjoyLog.i("TapjoyConnect", "generating sessionID...");
        String strSHA256 = null;
        try {
            strSHA256 = TapjoyUtil.SHA256((System.currentTimeMillis() / 1000) + x);
            ad = System.currentTimeMillis();
            return strSHA256;
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "unable to generate session id: " + e2.toString());
            return strSHA256;
        }
    }

    public static Context getContext() {
        return g;
    }

    private static String K() {
        if (G()) {
            return c;
        }
        if (H() || !I()) {
            String str = r;
            if (str != null && str.length() > 0) {
                return r;
            }
            String str2 = p;
            if (str2 != null && str2.length() > 0) {
                return p;
            }
        }
        TapjoyLog.e("TapjoyConnect", "Error -- no valid device identifier");
        return null;
    }

    private static String a(long j2) {
        try {
            return TapjoyUtil.SHA256(x + ":" + K() + ":" + j2 + ":" + O);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error in computing verifier value -- " + e2.toString()));
            return "";
        }
    }

    private static String b(long j2) {
        try {
            return TapjoyUtil.SHA256(aS + ":" + K() + ":" + j2 + ":" + aT);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error in computing verifier value -- " + e2.toString()));
            return "";
        }
    }

    public static String getAwardCurrencyVerifier(long j2, int i2, String str) {
        try {
            return TapjoyUtil.SHA256(x + ":" + K() + ":" + j2 + ":" + O + ":" + i2 + ":" + str);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error in computing awardCurrencyVerifier -- " + e2.toString()));
            return "";
        }
    }

    public boolean isInitialized() {
        return this.ae;
    }

    public static void setPlugin(String str) {
        Q = str;
    }

    public static void setSDKType(String str) {
        R = str;
    }

    public static void setUserID(String str, TJSetUserIDListener tJSetUserIDListener) {
        E = str;
        l = tJSetUserIDListener;
        TapjoyLog.d("TapjoyConnect", "URL parameters: " + getURLParams());
        new Thread(new Runnable() { // from class: com.tapjoy.TapjoyConnectCore.3
            @Override // java.lang.Runnable
            public final void run() {
                TapjoyLog.i("TapjoyConnect", "Setting userID to " + TapjoyConnectCore.E);
                String hostURL = TapjoyConnectCore.getHostURL();
                TapjoyHttpURLResponse responseFromURL = TapjoyConnectCore.j.getResponseFromURL(hostURL + TapjoyConstants.TJC_USER_ID_URL_PATH, TapjoyConnectCore.getURLParams());
                boolean zA = responseFromURL.response != null ? TapjoyConnectCore.a(responseFromURL.response) : false;
                if (!zA && !TapjoyConnectCore.n && !hostURL.equalsIgnoreCase(TapjoyConnectCore.getHostURL())) {
                    TapjoyConnectCore.e();
                    TapjoyConnectCore.setUserID(TapjoyConnectCore.E, TapjoyConnectCore.l);
                } else {
                    TapjoyConnectCore.a(zA);
                }
            }
        }).start();
    }

    public static void viewDidClose(String str) {
        TapjoyLog.d("TapjoyConnect", "viewDidClose: ".concat(String.valueOf(str)));
        aj.remove(str);
        ft.e.notifyObservers();
    }

    public static void viewWillOpen(String str, int i2) {
        TapjoyLog.d("TapjoyConnect", "viewWillOpen: ".concat(String.valueOf(str)));
        aj.put(str, Integer.valueOf(i2));
    }

    public static boolean isViewOpen() {
        TapjoyLog.d("TapjoyConnect", "isViewOpen: " + aj.size());
        return !aj.isEmpty();
    }

    public static boolean isFullScreenViewOpen() {
        Iterator<Integer> it = aj.values().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                return true;
            }
        }
        return false;
    }

    public static void setViewShowing(boolean z2) {
        if (z2) {
            aj.put("", 1);
        } else {
            aj.clear();
        }
    }

    private static void a(String str, String str2) {
        if ((str.equals(TapjoyConnectFlag.SERVICE_URL) || str.equals(TapjoyConnectFlag.PLACEMENT_URL)) && !str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        ai.put(str, str2);
    }

    private static boolean f(String str) {
        return ag.checkPermission(str, g.getPackageName()) == 0;
    }

    public void actionComplete(String str) {
        TapjoyLog.i("TapjoyConnect", "actionComplete: ".concat(String.valueOf(str)));
        Map<String, String> mapI = i();
        TapjoyUtil.safePut(mapI, "app_id", str, true);
        mapI.putAll(getTimeStampAndVerifierParams());
        TapjoyLog.d("TapjoyConnect", "PPA URL parameters: ".concat(String.valueOf(mapI)));
        new Thread(new PPAThread(mapI)).start();
    }

    public void completeConnectCall() {
        boolean z2;
        String connectResult;
        TapjoyLog.d("TapjoyConnect", "starting connect call...");
        String hostURL = getHostURL() != TapjoyConfig.TJC_SERVICE_URL ? getHostURL() : TapjoyConfig.TJC_CONNECT_SERVICE_URL;
        if (isConnected() || (connectResult = TapjoyAppSettings.getInstance().getConnectResult(L(), u.b())) == null || !a(connectResult, true)) {
            z2 = false;
        } else {
            TapjoyLog.i("TapjoyConnect", "Connect using stored connect result");
            af = true;
            TJConnectListener tJConnectListener = k;
            if (tJConnectListener != null) {
                tJConnectListener.onConnectSuccess();
            }
            ft.a.notifyObservers();
            z2 = true;
        }
        TapjoyHttpURLResponse responseFromURL = j.getResponseFromURL(hostURL + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map<String, String>) null, (Map<String, String>) null, getURLParams());
        if (responseFromURL != null && responseFromURL.statusCode == 200) {
            if (a(responseFromURL.response, false)) {
                TapjoyLog.i("TapjoyConnect", "Successfully connected to Tapjoy");
                af = true;
                for (Map.Entry<String, String> entry : getGenericURLParams().entrySet()) {
                    TapjoyLog.d("TapjoyConnect", entry.getKey() + ": " + entry.getValue());
                }
                if (!z2) {
                    TJConnectListener tJConnectListener2 = k;
                    if (tJConnectListener2 != null) {
                        tJConnectListener2.onConnectSuccess();
                    }
                    ft.a.notifyObservers();
                }
                ft.b.notifyObservers(Boolean.TRUE);
                return;
            }
            if (!z2) {
                g();
            }
            ft.b.notifyObservers(Boolean.FALSE);
            return;
        }
        if (!z2) {
            g();
        }
        ft.b.notifyObservers(Boolean.FALSE);
    }

    public void completeLimitedConnectCall() {
        String hostURL = getHostURL() != TapjoyConfig.TJC_SERVICE_URL ? getHostURL() : TapjoyConfig.TJC_CONNECT_SERVICE_URL;
        Map<String, String> limitedURLParams = getLimitedURLParams();
        TapjoyHttpURLResponse responseFromURL = j.getResponseFromURL(hostURL + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map<String, String>) null, (Map<String, String>) null, limitedURLParams);
        if (responseFromURL != null && responseFromURL.statusCode == 200) {
            if (c(responseFromURL.response)) {
                TapjoyLog.i("TapjoyConnect", "Successfully connected to Tapjoy");
                aV = true;
                for (Map.Entry<String, String> entry : getLimitedGenericURLParams().entrySet()) {
                    TapjoyLog.d("TapjoyConnect", entry.getKey() + ": " + entry.getValue());
                }
                TJConnectListener tJConnectListener = aW;
                if (tJConnectListener != null) {
                    tJConnectListener.onConnectSuccess();
                }
                ft.a.notifyObservers();
                ft.b.notifyObservers(Boolean.TRUE);
                return;
            }
            h();
            ft.b.notifyObservers(Boolean.FALSE);
            return;
        }
        h();
        ft.b.notifyObservers(Boolean.FALSE);
    }

    public class PPAThread implements Runnable {
        private Map<String, String> b;

        public PPAThread(Map<String, String> map) {
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            TapjoyHttpURLResponse responseFromURL = TapjoyConnectCore.j.getResponseFromURL(TapjoyConnectCore.getHostURL() + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map<String, String>) null, (Map<String, String>) null, this.b);
            if (responseFromURL.response != null) {
                TapjoyConnectCore.d(responseFromURL.response);
            }
        }
    }

    public void setCurrencyMultiplier(float f2) {
        TapjoyLog.i("TapjoyConnect", "setVirtualCurrencyMultiplier: ".concat(String.valueOf(f2)));
        T = f2;
    }

    public float getCurrencyMultiplier() {
        return T;
    }

    public static String getConnectFlagValue(String str) {
        Hashtable<String, Object> hashtable = ai;
        return (hashtable == null || hashtable.get(str) == null) ? "" : ai.get(str).toString();
    }

    public static String getSecretKey() {
        return O;
    }

    public static String getAndroidID() {
        return p;
    }

    public static String getSha1MacAddress() {
        try {
            return TapjoyUtil.SHA1(r);
        } catch (Exception e2) {
            TapjoyLog.e("TapjoyConnect", "Error generating sha1 of macAddress: " + e2.toString());
            return null;
        }
    }

    public static String getMacAddress() {
        return r;
    }

    public static float getDeviceScreenDensityScale() {
        return C;
    }

    public static String getSupportURL(String str) {
        if (str == null) {
            str = x;
        }
        return getHostURL() + "support_requests/new?currency_id=" + str + "&app_id=" + x + "&udid=" + Y + "&language_code=" + Locale.getDefault().getLanguage();
    }

    public static String getUserToken() {
        Map<String, Object> map = Z;
        if (map == null || map.isEmpty()) {
            if (!js.c(E)) {
                return Y + ":" + E;
            }
            return Y;
        }
        Map<String, Object> map2 = Z;
        HashMap map3 = new HashMap();
        for (String str : map2.keySet()) {
            TapjoyUtil.safePut(map3, str, String.valueOf(map2.get(str)), true);
        }
        if (!js.c(E)) {
            TapjoyUtil.safePut(map3, TapjoyConstants.TJC_TOKEN_PARAM_USER_ID, E, true);
        }
        return Base64.encodeToString(TapjoyUtil.convertURLParams((Map<String, String>) map3, false).getBytes(), 2);
    }

    public static boolean isConnected() {
        return af;
    }

    public static boolean isLimitedConnected() {
        return aV;
    }

    public static boolean isUnitTestMode() {
        return getConnectFlagValue("unit_test_mode") == "true";
    }

    private static String L() {
        String str = x + y + z + c + s;
        try {
            return TapjoyUtil.SHA1(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static void setCustomParameter(String str) {
        F = str;
    }

    public static String getCustomParameter() {
        return F;
    }

    static /* synthetic */ void a() {
        if (aX) {
            return;
        }
        try {
            ah.loadAdvertisingId(!H());
            if (ah.isGooglePlayServicesAvailable() && ah.isGooglePlayManifestConfigured()) {
                b = ah.getDeviceGooglePlayServicesVersion();
                a = ah.getPackagedGooglePlayServicesVersion();
            }
            if (ah.isAdIdAvailable()) {
                d = ah.isAdTrackingEnabled();
                c = ah.getAdvertisingId();
                hb hbVarA = hb.a();
                String str = c;
                boolean z2 = !d;
                he heVar = hbVarA.f;
                String strA = heVar.c.A.a();
                heVar.b.q = str;
                heVar.b.r = Boolean.valueOf(z2);
                heVar.c.A.a(str);
                heVar.c.B.a(z2);
                hp.a(str, z2);
                if (!js.c(strA) && !str.equals(strA)) {
                    heVar.c.a(false);
                }
            }
        } catch (Exception e2) {
            TapjoyLog.i("TapjoyConnect", "Error fetching advertising id: " + e2.toString());
            e2.printStackTrace();
        }
        aX = true;
    }

    static /* synthetic */ boolean a(String str) {
        Document documentBuildDocument = TapjoyUtil.buildDocument(str);
        if (documentBuildDocument == null) {
            return true;
        }
        String nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName(InitializationStatus.SUCCESS));
        return nodeTrimValue != null && nodeTrimValue.equals("true");
    }

    static /* synthetic */ void a(boolean z2) {
        if (z2) {
            TapjoyLog.i("TapjoyConnect", "Set userID is successful");
            TJSetUserIDListener tJSetUserIDListener = l;
            if (tJSetUserIDListener != null) {
                tJSetUserIDListener.onSetUserIDSuccess();
                return;
            }
            return;
        }
        TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Failed to set userID"));
        TJSetUserIDListener tJSetUserIDListener2 = l;
        if (tJSetUserIDListener2 != null) {
            tJSetUserIDListener2.onSetUserIDFailure("Failed to set userID");
        }
        m = true;
    }
}
