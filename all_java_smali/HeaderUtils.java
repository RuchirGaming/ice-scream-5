package com.yodo1.nohttp.tools;

import android.text.TextUtils;
import com.yodo1.nohttp.Headers;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class HeaderUtils {
    public static final String FORMAT_HTTP_DATA = "EEE, dd MMM y HH:mm:ss 'GMT'";
    public static final TimeZone GMT_TIME_ZONE = TimeZone.getTimeZone("GMT");
    private static String acceptLanguageInstance;

    public static String formatMillisToGMT(long j) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FORMAT_HTTP_DATA, Locale.US);
        simpleDateFormat.setTimeZone(GMT_TIME_ZONE);
        return simpleDateFormat.format(date);
    }

    public static long getLocalExpires(Headers headers) {
        long j;
        long j2;
        long j3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long date = headers.getDate();
        long expiration = headers.getExpiration();
        String cacheControl = headers.getCacheControl();
        if (TextUtils.isEmpty(cacheControl)) {
            j = 0;
            j2 = 0;
        } else {
            StringTokenizer stringTokenizer = new StringTokenizer(cacheControl, ",");
            j = 0;
            j2 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String lowerCase = stringTokenizer.nextToken().trim().toLowerCase(Locale.getDefault());
                if (lowerCase.equals("no-cache") || lowerCase.equals("no-store")) {
                    return 0L;
                }
                if (lowerCase.startsWith("max-age=")) {
                    j = Long.parseLong(lowerCase.substring(8));
                } else {
                    if (lowerCase.startsWith("must-revalidate")) {
                        return 0L;
                    }
                    if (lowerCase.startsWith("stale-while-revalidate=")) {
                        j2 = Long.parseLong(lowerCase.substring(23));
                    }
                }
            }
        }
        if (TextUtils.isEmpty(cacheControl)) {
            j3 = jCurrentTimeMillis;
        } else {
            j3 = (j * 1000) + jCurrentTimeMillis;
            if (j2 > 0) {
                j3 += j2 * 1000;
            }
        }
        return (j3 > jCurrentTimeMillis || expiration <= date) ? j3 : jCurrentTimeMillis + (expiration - date);
    }

    public static long getMaxExpiryMillis() {
        return System.currentTimeMillis() + 3153600000000L;
    }

    public static boolean isGzipContent(String str) {
        return str != null && str.contains("gzip");
    }

    public static long parseGMTToMillis(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FORMAT_HTTP_DATA, Locale.US);
        simpleDateFormat.setTimeZone(GMT_TIME_ZONE);
        return simpleDateFormat.parse(str).getTime();
    }

    public static String parseHeadValue(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str3;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        while (stringTokenizer.hasMoreElements()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(61);
            if (iIndexOf > 0 && str2.equalsIgnoreCase(strNextToken.substring(0, iIndexOf).trim())) {
                return strNextToken.substring(iIndexOf + 1).trim();
            }
        }
        return str3;
    }

    public static String systemAcceptLanguage() {
        if (TextUtils.isEmpty(acceptLanguageInstance)) {
            Locale locale = Locale.getDefault();
            String language = locale.getLanguage();
            String country = locale.getCountry();
            StringBuilder sb = new StringBuilder(language);
            if (!TextUtils.isEmpty(country)) {
                sb.append('-');
                sb.append(country);
                sb.append(',');
                sb.append(language);
            }
            acceptLanguageInstance = sb.toString();
        }
        return acceptLanguageInstance;
    }
}
