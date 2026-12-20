package com.yodo1.nohttp;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class UserAgent {
    private static String userAgent;

    public static String instance() {
        if (TextUtils.isEmpty(userAgent)) {
            userAgent = newInstance();
        }
        return userAgent;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    public static String newInstance() {
        String lowerCase;
        StringBuffer stringBuffer = new StringBuffer();
        String str = Build.VERSION.RELEASE;
        if (str.length() <= 0) {
            str = "1.0";
        }
        stringBuffer.append(str);
        stringBuffer.append("; ");
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        if (language != null) {
            stringBuffer.append(language.toLowerCase(locale));
            String country = locale.getCountry();
            if (!TextUtils.isEmpty(country)) {
                stringBuffer.append("-");
                lowerCase = country.toLowerCase(locale);
            }
            if ("REL".equals(Build.VERSION.CODENAME) && Build.MODEL.length() > 0) {
                stringBuffer.append("; ");
                stringBuffer.append(Build.MODEL);
            }
            if (Build.ID.length() > 0) {
                stringBuffer.append(" Build/");
                stringBuffer.append(Build.ID);
            }
            return String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/5.0 %sSafari/533.1", stringBuffer, "Mobile ");
        }
        lowerCase = "en";
        stringBuffer.append(lowerCase);
        if ("REL".equals(Build.VERSION.CODENAME)) {
            stringBuffer.append("; ");
            stringBuffer.append(Build.MODEL);
        }
        if (Build.ID.length() > 0) {
            stringBuffer.append(" Build/");
            stringBuffer.append(Build.ID);
        }
        return String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/5.0 %sSafari/533.1", stringBuffer, "Mobile ");
    }
}
