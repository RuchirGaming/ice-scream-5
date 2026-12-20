package com.fyber.inneractive.sdk.util;

import android.net.Uri;
import com.ironsource.sdk.constants.Constants;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class ai {
    public static String a(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        boolean z = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(z ? "?" : Constants.RequestParameters.AMPERSAND);
            sb.append(entry.getKey());
            sb.append(Constants.RequestParameters.EQUAL);
            sb.append(Uri.encode(entry.getValue()));
            z = false;
        }
        return sb.toString();
    }
}
