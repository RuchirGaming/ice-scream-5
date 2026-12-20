package com.tapjoy;

import android.net.Uri;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TapjoyUrlFormatter {
    public static String getDomain(String str) {
        String host = Uri.parse(str).getHost();
        if (host != null) {
            str = host;
        }
        return str.replace("www.", "");
    }
}
