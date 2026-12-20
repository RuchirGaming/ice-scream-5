package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: PublisherProvidedUserInfoDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hn {
    private static int a = Integer.MIN_VALUE;
    private static String b = null;
    private static String c = null;
    private static String d = null;
    private static String e = null;
    private static String f = null;
    private static String g = null;
    private static int h = Integer.MIN_VALUE;
    private static String i;
    private static String j;
    private static String k;
    private static String l;
    private static Location m;

    public static void a() {
        a(a);
        a(b);
        b(c);
        c(d);
        d(e);
        e(f);
        f(g);
        b(h);
        g(i);
        h(j);
        i(k);
        j(l);
        a(m);
        d();
        e();
        f();
        g();
        h();
        i();
        j();
        k();
        l();
        m();
        n();
        o();
        b();
    }

    public static void a(int i2) {
        Context contextC = gu.c();
        if (i2 != Integer.MIN_VALUE) {
            a = i2;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_age", i2);
            }
        }
    }

    private static int d() {
        int i2 = a;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        Context contextC = gu.c();
        int iC = contextC != null ? gp.a(contextC, "user_info_store").c("user_age") : Integer.MIN_VALUE;
        a = iC;
        return iC;
    }

    public static void a(String str) {
        Context contextC = gu.c();
        if (str != null) {
            b = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_age_group", str);
            }
        }
    }

    private static String e() {
        String str = b;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_age_group");
        b = strB;
        return strB;
    }

    public static void b(String str) {
        Context contextC = gu.c();
        c = str;
        if (contextC == null || str == null) {
            return;
        }
        gp.a(contextC, "user_info_store").a("user_area_code", str);
    }

    private static String f() {
        String str = c;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_area_code");
        c = strB;
        return strB;
    }

    public static void c(String str) {
        Context contextC = gu.c();
        if (str != null) {
            d = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_post_code", str);
            }
        }
    }

    private static String g() {
        String str = d;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_post_code");
        d = strB;
        return strB;
    }

    public static void d(String str) {
        Context contextC = gu.c();
        if (str != null) {
            e = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_city_code", str);
            }
        }
    }

    private static String h() {
        String str = e;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_city_code");
        e = strB;
        return strB;
    }

    private static String i() {
        String str = f;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_state_code");
        f = strB;
        return strB;
    }

    public static void e(String str) {
        Context contextC = gu.c();
        if (str != null) {
            f = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_state_code", str);
            }
        }
    }

    public static void f(String str) {
        Context contextC = gu.c();
        if (str != null) {
            g = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_country_code", str);
            }
        }
    }

    private static String j() {
        String str = g;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_country_code");
        g = strB;
        return strB;
    }

    public static void b(int i2) {
        Context contextC = gu.c();
        if (i2 != Integer.MIN_VALUE) {
            h = i2;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_yob", i2);
            }
        }
    }

    private static int k() {
        int i2 = h;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        Context contextC = gu.c();
        int iC = contextC != null ? gp.a(contextC, "user_info_store").c("user_yob") : Integer.MIN_VALUE;
        h = iC;
        return iC;
    }

    public static void g(String str) {
        Context contextC = gu.c();
        if (str != null) {
            i = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_gender", str);
            }
        }
    }

    private static String l() {
        String str = i;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_gender");
        i = strB;
        return strB;
    }

    public static void h(String str) {
        Context contextC = gu.c();
        if (str != null) {
            j = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_education", str);
            }
        }
    }

    private static String m() {
        String str = j;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_education");
        j = strB;
        return strB;
    }

    private static String n() {
        String str = k;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_language");
        k = strB;
        return strB;
    }

    public static void i(String str) {
        Context contextC = gu.c();
        if (str != null) {
            k = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_language", str);
            }
        }
    }

    public static void j(String str) {
        Context contextC = gu.c();
        if (str != null) {
            l = str;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_interest", str);
            }
        }
    }

    private static String o() {
        String str = l;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "user_info_store").b("user_interest");
        l = strB;
        return strB;
    }

    public static Location b() {
        String strB;
        Location location = m;
        if (location != null) {
            return location;
        }
        Context contextC = gu.c();
        Location location2 = null;
        if (contextC == null || (strB = gp.a(contextC, "user_info_store").b("user_location")) == null) {
            return null;
        }
        Location location3 = new Location("");
        try {
            String[] strArrSplit = strB.split(",");
            location3.setLatitude(Double.parseDouble(strArrSplit[0]));
            location3.setLongitude(Double.parseDouble(strArrSplit[1]));
            location3.setAccuracy(Float.parseFloat(strArrSplit[2]));
            location3.setTime(Long.parseLong(strArrSplit[3]));
            location2 = location3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
        }
        m = location2;
        return location2;
    }

    public static void a(Location location) {
        Context contextC = gu.c();
        if (location != null) {
            m = location;
            if (contextC != null) {
                gp.a(contextC, "user_info_store").a("user_location", b(location));
            }
        }
    }

    public static HashMap<String, String> c() {
        HashMap<String, String> map = new HashMap<>();
        int iD = d();
        if (iD > 0) {
            map.put("u-age", String.valueOf(iD));
        }
        int iK = k();
        if (iK > 0) {
            map.put("u-yearofbirth", String.valueOf(iK));
        }
        String strH = h();
        String strI = i();
        String strJ = j();
        String strTrim = (strH == null || strH.trim().length() == 0) ? "" : strH.trim();
        if (strI != null && strI.trim().length() != 0) {
            strTrim = strTrim + "-" + strI.trim();
        }
        if (strJ != null && strJ.trim().length() != 0) {
            strTrim = strTrim + "-" + strJ.trim();
        }
        if (strTrim != null && strTrim.trim().length() != 0) {
            map.put("u-location", strTrim);
        }
        String strE = e();
        if (strE != null) {
            map.put("u-agegroup", strE.toLowerCase(Locale.ENGLISH));
        }
        String strF = f();
        if (strF != null) {
            map.put("u-areacode", strF);
        }
        String strG = g();
        if (strG != null) {
            map.put("u-postalcode", strG);
        }
        String strL = l();
        if (strL != null) {
            map.put("u-gender", strL);
        }
        String strM = m();
        if (strM != null) {
            map.put("u-education", strM);
        }
        String strN = n();
        if (strN != null) {
            map.put("u-language", strN);
        }
        String strO = o();
        if (strO != null) {
            map.put("u-interests", strO);
        }
        return map;
    }

    private static String b(Location location) {
        return location.getLatitude() + "," + location.getLongitude() + "," + ((int) location.getAccuracy()) + "," + location.getTime();
    }
}
