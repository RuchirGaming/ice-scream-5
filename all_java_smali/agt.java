package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class agt {
    private static final Map<String, ags> a = new HashMap<String, ags>() { // from class: com.yandex.mobile.ads.impl.agt.1
        {
            put("image", new agv());
            put("number", new agx());
            put("close_button", new agu());
            put("media", new agw());
            put("string", new agy());
        }
    };

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public static ags a(String str) {
        byte b;
        String str2 = "media";
        switch (str) {
            case "close_button":
                b = 5;
                break;
            case "favicon":
                b = 0;
                break;
            case "rating":
                b = 3;
                break;
            case "review_count":
                b = 4;
                break;
            case "icon":
                b = 1;
                break;
            case "media":
                b = 2;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            str2 = "image";
        } else if (b != 2) {
            if (b == 3 || b == 4) {
                str2 = "number";
            } else {
                str2 = b != 5 ? "string" : "close_button";
            }
        }
        return a.get(str2);
    }
}
