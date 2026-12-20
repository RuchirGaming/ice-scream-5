package com.fyber.inneractive.sdk.config;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a {
    public static String a() {
        String strA = f.a();
        if (TextUtils.isEmpty(strA)) {
            return "https://" + IAConfigManager.n.h.h;
        }
        return a(strA, "Event");
    }

    public static String b() {
        String strA = f.a();
        if (TextUtils.isEmpty(strA)) {
            return "wv.inner-active.mobi/simpleM2M/";
        }
        return strA + ".inner-active.mobi/simpleM2M/";
    }

    public static int c() {
        return IAConfigManager.n.h.d;
    }

    public static t a(String str) {
        if (IAConfigManager.n.c != null && IAConfigManager.n.c.containsKey(str)) {
            return IAConfigManager.n.c.get(str);
        }
        IAlog.c("Requested unit config doesn't exists - %s", str);
        return null;
    }

    public static s b(String str) {
        if (IAConfigManager.n.b == null || !IAConfigManager.n.b.containsKey(str)) {
            return null;
        }
        return IAConfigManager.n.b.get(str);
    }

    public static String a(String str, String str2) {
        if (Pattern.compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$").matcher(str).matches()) {
            return "https://" + str + "/simpleM2M/" + str2;
        }
        return "https://" + str + ".inner-active.mobi/simpleM2M/" + str2;
    }
}
