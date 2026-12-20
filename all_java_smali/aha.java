package com.yandex.mobile.ads.impl;

import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aha {
    private static final Map<String, agz> a = new HashMap<String, agz>() { // from class: com.yandex.mobile.ads.impl.aha.1
        {
            put("image", new ahb());
            put("string", new ahe());
            put("media", new ahc());
        }
    };

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public static agz a(String str) {
        byte b;
        int iHashCode = str.hashCode();
        String str2 = "media";
        if (iHashCode != -1074675180) {
            if (iHashCode != 3226745) {
                if (iHashCode == 103772132 && str.equals("media")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals(InMobiNetworkValues.ICON)) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals("favicon")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0 || b == 1) {
            str2 = "image";
        } else if (b != 2) {
            str2 = "string";
        }
        return a.get(str2);
    }
}
