package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gw {
    public static String a(String str) {
        String strTrim;
        if (str == null || str.length() == 0 || (strTrim = str.trim()) == null || strTrim.length() == 0) {
            return null;
        }
        return strTrim;
    }

    public static String b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return null;
        }
        return strTrim;
    }

    public static String a(String str, String str2, String str3) {
        if (str == null) {
            gy.a(str2, str3, "must not be null");
            return null;
        }
        if (str.length() == 0) {
            gy.a(str2, str3, "must not be empty");
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() != 0) {
            return strTrim;
        }
        gy.a(str2, str3, "must not be blank");
        return null;
    }
}
