package com.yandex.metrica.impl.ob;

import com.google.android.gms.ads.AdError;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ks extends HashMap<C1843tc.a, String> {
    Ks() {
        put(C1843tc.a.WIFI, "wifi");
        put(C1843tc.a.CELL, "cell");
        put(C1843tc.a.OFFLINE, "offline");
        put(C1843tc.a.UNDEFINED, AdError.UNDEFINED_DOMAIN);
    }
}
