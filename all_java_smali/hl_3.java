package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.environment.TokenConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GDPRInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hl {
    private static final String a = hl.class.getSimpleName();
    private static JSONObject b;
    private static JSONObject c;
    private static fn d;

    private hl() {
    }

    public static void a() {
        d = (fn) fa.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f());
    }

    public static JSONObject b() {
        Context contextC = gu.c();
        if (contextC != null) {
            SharedPreferences sharedPreferences = contextC.getSharedPreferences(contextC.getPackageName() + "_preferences", 0);
            if (sharedPreferences != null) {
                JSONObject jSONObjectB = b(sharedPreferences);
                if (jSONObjectB != null) {
                    return jSONObjectB;
                }
                JSONObject jSONObjectA = a(sharedPreferences);
                if (jSONObjectA != null) {
                    return jSONObjectA;
                }
            }
        }
        return b;
    }

    private static JSONObject a(SharedPreferences sharedPreferences) {
        String string;
        String string2;
        try {
            string = sharedPreferences.getString("IABConsent_ConsentString", null);
            try {
                string2 = sharedPreferences.getString("IABConsent_SubjectToGDPR", null);
            } catch (Exception unused) {
                string2 = null;
            }
        } catch (Exception unused2) {
            string = null;
        }
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_IAB, string);
                if (string2 != null) {
                    jSONObject.put("gdpr", string2);
                }
                return jSONObject;
            } catch (JSONException unused3) {
            }
        }
        return null;
    }

    private static JSONObject b(SharedPreferences sharedPreferences) {
        String string;
        int i;
        try {
            string = sharedPreferences.getString("IABTCF_TCString", null);
            try {
                i = sharedPreferences.getInt("IABTCF_gdprApplies", -1);
            } catch (Exception unused) {
                i = -1;
            }
        } catch (Exception unused2) {
            string = null;
        }
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_IAB, string);
                if (-1 != i) {
                    jSONObject.put("gdpr", String.valueOf(i));
                }
                return jSONObject;
            } catch (JSONException unused3) {
            }
        }
        return null;
    }

    public static JSONObject c() {
        return b;
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            b = jSONObject;
        }
    }

    public static byte d() {
        JSONObject jSONObjectB = b();
        if (jSONObjectB == null) {
            return (byte) -1;
        }
        if (jSONObjectB.has(InMobiSdk.IM_GDPR_CONSENT_IAB)) {
            return (byte) 1;
        }
        if (!jSONObjectB.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE)) {
            return (byte) -1;
        }
        try {
            return jSONObjectB.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE) ? (byte) 1 : (byte) 0;
        } catch (JSONException unused) {
            return (byte) -1;
        }
    }

    public static void b(JSONObject jSONObject) {
        c = jSONObject;
    }

    public static JSONObject e() {
        return c;
    }

    public static boolean f() {
        return a(false);
    }

    public static void g() {
        d = (fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null);
    }

    public static boolean a(boolean z) {
        if (d == null) {
            g();
        }
        return d() == 1 || d.j() || z;
    }

    public static boolean h() {
        return f();
    }
}
