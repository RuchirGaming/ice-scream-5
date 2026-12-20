package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.google.android.exoplayer2.C;
import java.net.URISyntaxException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: ClickUrlHandler.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gy {
    private static final String a = gy.class.getSimpleName();

    public static boolean a(Context context, String str) {
        if (str == null) {
            return false;
        }
        if (context == null) {
            return a(Uri.parse(str));
        }
        try {
            return new Intent("android.intent.action.VIEW", Uri.parse(str)).resolveActivity(context.getPackageManager()) != null;
        } catch (Exception unused) {
        }
    }

    public static void b(Context context, String str) throws ActivityNotFoundException, URISyntaxException {
        while (context != null) {
            try {
                Intent uri = Intent.parseUri(str, 0);
                uri.setFlags(268435456);
                context.startActivity(uri);
                return;
            } catch (ActivityNotFoundException e) {
                if ("intent".equals(Uri.parse(str).getScheme())) {
                    str = b(str);
                    if (!TextUtils.isEmpty(str)) {
                    }
                }
                throw e;
            }
        }
    }

    public static String a(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        try {
            Intent uri = Intent.parseUri(str, 0);
            if (uri.resolveActivity(context.getPackageManager()) != null) {
                uri.setFlags(268435456);
                context.startActivity(uri);
                return str;
            }
            if (!TextUtils.isEmpty(str2)) {
                return a(context, str2, null);
            }
            if ("intent".equals(Uri.parse(str).getScheme())) {
                String strB = b(str);
                if (!TextUtils.isEmpty(strB)) {
                    return a(context, URLDecoder.decode(strB, C.UTF8_NAME), null);
                }
            }
            return null;
        } catch (Exception unused) {
        }
    }

    private static String b(String str) {
        try {
            return Intent.parseUri(str, 1).getStringExtra("browser_fallback_url");
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    private static boolean a(Uri uri) {
        return "http".equals(uri.getScheme()) || "https".equals(uri.getScheme());
    }

    public static boolean a(String str) {
        Uri uri = Uri.parse(str);
        return (!a(uri) || "play.google.com".equals(uri.getHost()) || "market.android.com".equals(uri.getHost()) || Utils.PLAY_STORE_SCHEME.equals(uri.getScheme())) ? false : true;
    }
}
