package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ip {
    private static final String[] qd = {"http://play.google.com", "https://play.google.com", "http://market.android.com", "https://market.android.com", "market://", "samsungapps://"};
    private a qe;
    private final String url;

    public interface a {
        void ac(String str);
    }

    private ip(String str) {
        this.url = str;
    }

    public static boolean an(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : qd) {
                if (str.startsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean ao(String str) {
        return str.startsWith("samsungapps://");
    }

    public static boolean ap(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("https");
    }

    public static ip aq(String str) {
        return new ip(str);
    }

    public static String decode(String str) {
        try {
            return URLDecoder.decode(str, C.UTF8_NAME);
        } catch (Throwable th) {
            ae.a("Unable to decode url " + th.getMessage());
            return str;
        }
    }

    public static String encode(String str) {
        try {
            return URLEncoder.encode(str, C.UTF8_NAME);
        } catch (Throwable th) {
            ae.a("Unable to encode url " + th.getMessage());
            return "";
        }
    }

    public ip a(a aVar) {
        this.qe = aVar;
        return this;
    }

    public void af(Context context) {
        final Context applicationContext = context.getApplicationContext();
        af.b(new Runnable() { // from class: com.my.target.ip.1
            @Override // java.lang.Runnable
            public void run() {
                final String strF = df.cL().f(ip.this.url, applicationContext);
                if (ip.this.qe == null) {
                    return;
                }
                af.c(new Runnable() { // from class: com.my.target.ip.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ip.this.qe != null) {
                            ip.this.qe.ac(strF);
                            ip.this.qe = null;
                        }
                    }
                });
            }
        });
    }
}
