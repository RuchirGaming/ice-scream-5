package com.adcolony.sdk;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class l0 {
    private static int a = 0;
    private static HashMap<String, Integer> b = new HashMap<>();
    private static HashMap<String, Integer> c = new HashMap<>();
    static final int d = 5;
    static final int e = 1;
    static final int f = 3;
    static final int g = 0;
    static final int h = 1;

    l0() {
    }

    static boolean a(int i, Bundle bundle) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i == 0) {
            if (iCurrentTimeMillis - a < 5) {
                return true;
            }
            a = iCurrentTimeMillis;
            return false;
        }
        if (i != 1 || bundle == null) {
            return false;
        }
        String string = bundle.getString("zone_id");
        if (b.get(string) == null) {
            b.put(string, Integer.valueOf(iCurrentTimeMillis));
        }
        if (c.get(string) == null) {
            c.put(string, 0);
        }
        if (iCurrentTimeMillis - b.get(string).intValue() > 1) {
            c.put(string, 1);
            b.put(string, Integer.valueOf(iCurrentTimeMillis));
            return false;
        }
        int iIntValue = c.get(string).intValue() + 1;
        c.put(string, Integer.valueOf(iIntValue));
        return iIntValue > 3;
    }
}
