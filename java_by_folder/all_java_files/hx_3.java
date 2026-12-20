package com.inmobi.media;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TapjoyConstants;
import java.security.MessageDigest;

/* JADX INFO: compiled from: UidHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hx {
    private static final String a = hx.class.getSimpleName();
    private static hw b;

    /* JADX INFO: compiled from: UidHelper.java */
    static class a {
        static final hx a = new hx(0);
    }

    /* synthetic */ hx(byte b2) {
        this();
    }

    public static hx a() {
        return a.a;
    }

    private hx() {
    }

    public void c() {
        try {
            hw hwVarE = e();
            if (hwVarE != null) {
                String strB = hwVarE.b();
                if (strB != null) {
                    ha.a((byte) 2, a, "Publisher device Id is ".concat(String.valueOf(strB)));
                    return;
                }
                return;
            }
            String strD = d();
            ha.a((byte) 2, a, "Publisher device Id is " + a(strD, "SHA-1"));
        } catch (Exception unused) {
        }
    }

    static String a(String str, String str2) {
        if (str == null) {
            return "TEST_EMULATOR";
        }
        try {
            if ("".equals(str.trim())) {
                return "TEST_EMULATOR";
            }
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toString((b2 & 255) + 256, 16).substring(1));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    static String d() {
        Context contextC = gu.c();
        if (contextC == null) {
            return "";
        }
        try {
            String string = Settings.Secure.getString(contextC.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            return string == null ? Settings.System.getString(contextC.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID) : string;
        } catch (Exception unused) {
            return "";
        }
    }

    public hw e() {
        return b;
    }

    private static boolean g() {
        try {
            AdvertisingIdClient.class.getName();
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public Boolean f() {
        hw hwVarE = a().e();
        if (hwVarE == null) {
            return null;
        }
        return hwVarE.a();
    }

    public void b() {
        try {
            Context contextC = gu.c();
            if (contextC != null) {
                hw hwVar = new hw();
                if (g()) {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(contextC);
                    hwVar.a = advertisingIdInfo.getId();
                    hwVar.a(Boolean.valueOf(advertisingIdInfo.isLimitAdTrackingEnabled()));
                    b = hwVar;
                }
            }
        } catch (Exception unused) {
        }
        try {
            c();
        } catch (Exception unused2) {
        }
    }
}
