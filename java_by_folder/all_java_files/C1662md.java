package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1662md {
    static final Pattern a = Pattern.compile("[^0-9a-zA-Z,`’\\.\\+\\-'\\s\"]");
    static final Pattern b = Pattern.compile("\\s+");

    public static boolean a(String... strArr) {
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static String c(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static int d(String str) {
        return c(str).length;
    }

    public static String d(String str, String str2) {
        return str == null ? str2 : str;
    }

    public static byte[] e(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Input string must contain an even number of characters");
        }
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static byte[] f(String str) {
        return str == null ? new byte[0] : str.getBytes();
    }

    public static String b(String str) {
        return d(str, "");
    }

    public static byte[] c(String str) {
        if (str != null) {
            try {
                return str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        char cCharAt = str.charAt(0);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        return Character.toUpperCase(cCharAt) + str.substring(1);
    }

    public static final String b(String... strArr) {
        return TextUtils.join(",", strArr);
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            sb.append("0123456789abcdef".charAt((b2 & 240) >> 4));
            sb.append("0123456789abcdef".charAt(b2 & Ascii.SI));
        }
        return sb.toString();
    }

    public static byte[][] a(List<String> list) {
        byte[][] bArr = new byte[0][];
        if (list != null) {
            bArr = new byte[list.size()][];
            for (int i = 0; i < list.size(); i++) {
                bArr[i] = c(list.get(i));
            }
        }
        return bArr;
    }

    public static String a(byte[] bArr) {
        return b(bArr).toUpperCase(Locale.US).replaceAll("(.{2})(?=.+)", "$1:");
    }

    public static int a(String str, String str2) {
        if (str == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
