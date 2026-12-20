package com.inmobi.media;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ha {
    private static byte a;

    public static void a(byte b, String str, String str2) {
        if (b == 1) {
            byte b2 = a;
            if (2 == b2 || 1 == b2 || 3 == b2) {
                Log.e("[InMobi]", str2);
                return;
            }
            return;
        }
        if (b == 2) {
            byte b3 = a;
            if (2 == b3 || 3 == b3) {
                Log.d("[InMobi]", str2);
                return;
            }
            return;
        }
        if (b != 3) {
            return;
        }
        if (str2.length() <= 4000) {
            Log.d(str, str2);
            return;
        }
        while (str2.length() > 4000) {
            Log.d(str, str2.substring(0, 4000));
            str2 = str2.substring(4000);
        }
        Log.d(str, str2);
    }

    public static void a(String str, String str2) {
        a((byte) 3, str, str2);
    }

    public static void a(String str, String str2, Throwable th) {
        a((byte) 3, str, str2, th);
    }

    public static void a(byte b, String str, String str2, Throwable th) {
        if (b == 1) {
            byte b2 = a;
            if (2 == b2 || 1 == b2 || 3 == b2) {
                Log.e("[InMobi]", str2, th);
                return;
            }
            return;
        }
        if (b != 2) {
            if (b != 3) {
                return;
            }
            Log.d(str, str2, th);
        } else {
            byte b3 = a;
            if (2 == b3 || 3 == b3) {
                Log.d("[InMobi]", str2, th);
            }
        }
    }

    public static void a(byte b) {
        a = b;
    }
}
