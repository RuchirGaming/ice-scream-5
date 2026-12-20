package com.inmobi.sdk;

import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import android.util.Base64;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.inmobi.media.cm;
import com.inmobi.media.cn;
import com.inmobi.media.ez;
import com.inmobi.media.fb;
import com.inmobi.media.fn;
import com.inmobi.media.gr;
import com.inmobi.media.gu;
import com.inmobi.media.gv;
import com.inmobi.media.ha;
import com.inmobi.media.hc;
import com.inmobi.media.he;
import com.inmobi.media.hi;
import com.inmobi.media.hl;
import com.inmobi.media.hn;
import com.inmobi.media.hy;
import com.inmobi.media.im;
import com.inmobi.media.ip;
import com.inmobi.media.ir;
import com.inmobi.media.is;
import com.inmobi.unification.sdk.InitializationStatus;
import com.ironsource.environment.TokenConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiSdk {
    public static final String IM_GDPR_CONSENT_AVAILABLE = "gdpr_consent_available";
    public static final String IM_GDPR_CONSENT_GDPR_APPLIES = "gdpr";
    public static final String IM_GDPR_CONSENT_IAB = "gdpr_consent";
    private static final String a = InMobiSdk.class.getSimpleName();

    public enum LogLevel {
        NONE,
        ERROR,
        DEBUG
    }

    public enum Education {
        HIGH_SCHOOL_OR_LESS("highschoolorless"),
        COLLEGE_OR_GRADUATE("collegeorgraduate"),
        POST_GRADUATE_OR_ABOVE("postgraduateorabove");

        private String value;

        Education(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.value;
        }
    }

    public enum Gender {
        FEMALE(InneractiveMediationDefs.GENDER_FEMALE),
        MALE(InneractiveMediationDefs.GENDER_MALE);

        private String value;

        Gender(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.value;
        }
    }

    public enum AgeGroup {
        BELOW_18("below18"),
        BETWEEN_18_AND_24("between18and24"),
        BETWEEN_25_AND_29("between25and29"),
        BETWEEN_30_AND_34("between30and34"),
        BETWEEN_35_AND_44("between35and44"),
        BETWEEN_45_AND_54("between45and54"),
        BETWEEN_55_AND_65("between55and65"),
        ABOVE_65("above65");

        private String value;

        AgeGroup(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.value;
        }
    }

    @InitializationStatus
    @Deprecated
    public static String init(Context context, String str) {
        return init(context, str, null);
    }

    @InitializationStatus
    @Deprecated
    public static String init(final Context context, String str, JSONObject jSONObject) {
        he.a();
        final String strTrim = str.trim();
        try {
            hl.a(jSONObject);
            if (strTrim.length() == 0) {
                return "Account id cannot be empty. Please provide a valid account id.";
            }
            if (!hc.a(context, "android.permission.ACCESS_COARSE_LOCATION") && !hc.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                ha.a((byte) 1, a, "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
            }
            if (strTrim.length() != 32 && strTrim.length() != 36) {
                ha.a((byte) 2, a, "Invalid account id passed to init. Please provide a valid account id.");
            }
            if (gu.b()) {
                return InitializationStatus.SUCCESS;
            }
            gu.a(context, strTrim);
            im.b(context);
            gu.a(new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        im.a(context);
                        gu.k();
                        gu.b(strTrim);
                        fb.a(strTrim);
                        im.c(context);
                    } catch (Exception unused) {
                        String unused2 = InMobiSdk.a;
                    }
                }
            });
            ha.a((byte) 2, a, "InMobi SDK initialized with account id: ".concat(String.valueOf(strTrim)));
            b();
            return InitializationStatus.SUCCESS;
        } catch (Exception unused) {
            gu.a((Context) null);
            ha.a((byte) 1, a, "SDK could not be initialized; an unexpected error was encountered.");
            return "SDK could not be initialized; an unexpected error was encountered.";
        }
    }

    public static void init(final Context context, String str, JSONObject jSONObject, final SdkInitializationListener sdkInitializationListener) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        he.a();
        final String strTrim = str.trim();
        try {
            hl.a(jSONObject);
            if (strTrim.length() == 0) {
                c(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
                return;
            }
            if (!hc.a(context, "android.permission.ACCESS_COARSE_LOCATION") && !hc.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                ha.a((byte) 1, a, "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
            }
            if (gu.b()) {
                c(sdkInitializationListener, null);
                return;
            }
            gu.a(context, strTrim);
            im.b(context);
            b();
            gu.a(new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        im.a(context);
                        gu.k();
                        gu.b(strTrim);
                        fb.a(strTrim);
                        im.c(context);
                        InMobiSdk.c(sdkInitializationListener, null);
                        gr.a().a("SdkInitialized", InMobiSdk.a(jElapsedRealtime));
                    } catch (Exception unused) {
                        String unused2 = InMobiSdk.a;
                        InMobiSdk.c(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
                    }
                }
            });
        } catch (Exception unused) {
            gu.a((Context) null);
            c(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(final SdkInitializationListener sdkInitializationListener, final String str) {
        if (sdkInitializationListener != null) {
            ip.a().a(new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.3
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiSdk.fireListener(sdkInitializationListener, str);
                }
            });
        }
        if (str == null) {
            ha.a((byte) 2, a, "InMobi SDK initialized with account id: " + gu.g());
            return;
        }
        ha.a((byte) 1, a, str);
    }

    public static void fireListener(SdkInitializationListener sdkInitializationListener, String str) {
        sdkInitializationListener.onInitializationComplete(str == null ? null : new Error(str));
    }

    public static void updateGDPRConsent(JSONObject jSONObject) {
        hl.a(jSONObject);
    }

    public static void setApplicationMuted(boolean z) {
        gu.a(z);
    }

    private static void b() {
        gu.a(new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.4
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"};
                StringBuilder sb = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
                for (int i = 0; i < 4; i++) {
                    String str = strArr[i];
                    if (hc.a(gu.c(), str)) {
                        sb.append("\n");
                        sb.append(str);
                    }
                }
                ha.a((byte) 2, InMobiSdk.a, sb.toString());
            }
        });
    }

    public static String getVersion() {
        return gv.b();
    }

    /* JADX INFO: renamed from: com.inmobi.sdk.InMobiSdk$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            a = iArr;
            try {
                iArr[LogLevel.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LogLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LogLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void setLogLevel(LogLevel logLevel) {
        int i = AnonymousClass6.a[logLevel.ordinal()];
        if (i == 1) {
            ha.a((byte) 0);
        } else if (i == 2) {
            ha.a((byte) 1);
        } else {
            ha.a((byte) 2);
        }
    }

    public static void setAge(int i) {
        hn.a(i);
    }

    public static void setAgeGroup(AgeGroup ageGroup) {
        hn.a(ageGroup.toString().toLowerCase(Locale.ENGLISH));
    }

    public static void setAreaCode(String str) {
        hn.b(str);
    }

    public static void setPostalCode(String str) {
        hn.c(str);
    }

    public static void setLocationWithCityStateCountry(String str, String str2, String str3) {
        hn.d(str);
        hn.e(str2);
        hn.f(str3);
    }

    public static void setYearOfBirth(int i) {
        hn.b(i);
    }

    public static void setGender(Gender gender) {
        hn.g(gender.toString().toLowerCase(Locale.ENGLISH));
    }

    public static void setEducation(Education education) {
        hn.h(education.toString().toLowerCase(Locale.ENGLISH));
    }

    public static void setLanguage(String str) {
        hn.i(str);
    }

    public static void setInterests(String str) {
        hn.j(str);
    }

    public static void setLocation(Location location) {
        hn.a(location);
    }

    public static String getToken() {
        return getToken(null, null);
    }

    public static String getToken(Map<String, String> map, String str) {
        cm.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            gv.a(map.get("tp"));
            gv.b(map.get("tp-ver"));
        }
        HashMap map2 = new HashMap();
        map2.put("networkType", hi.b());
        map2.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, "AB");
        gr.a().a("AdGetSignalsCalled", map2);
        if (!gu.a()) {
            ha.a((byte) 1, cm.a, "InMobi SDK is not initialised. Cannot fetch a token.");
            cm.a(90, jCurrentTimeMillis);
            return null;
        }
        if (((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
            cm.a(9, jCurrentTimeMillis);
            return null;
        }
        cn cnVar = new cn(new hy(((ez) fb.a("ads", gu.f(), null)).f()));
        cnVar.b = map;
        cnVar.a = str;
        HashMap map3 = new HashMap();
        map3.put("h-user-agent", gu.i());
        cnVar.c(map3);
        cnVar.a();
        if (!cnVar.t) {
            cm.a(21, jCurrentTimeMillis);
            return null;
        }
        HashMap map4 = new HashMap();
        map4.put("latency", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        map4.put("networkType", hi.b());
        map4.put(TokenConstants.MINIMIZED_SDK_PLUGIN_TYPE, "AB");
        gr.a().a("AdGetSignalsSucceeded", map4);
        return new String(Base64.encode(cnVar.g().getBytes(), 8));
    }

    public static void setPublisherProvidedUnifiedId(final JSONObject jSONObject) {
        gu.a(new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.5
            @Override // java.lang.Runnable
            public final void run() {
                if (is.b()) {
                    return;
                }
                ir.b(jSONObject);
            }
        });
    }

    static /* synthetic */ Map a(long j) {
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("networkType", hi.b());
        map.put("integrationType", "InMobi");
        return map;
    }
}
