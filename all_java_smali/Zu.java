package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import com.vungle.warren.VungleApiClient;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Zu extends SparseArray<String> {
    Zu() {
        put(0, null);
        put(7, "1xRTT");
        put(4, "CDMA");
        put(2, "EDGE");
        put(14, "eHRPD");
        put(5, "EVDO rev.0");
        put(6, "EVDO rev.A");
        put(12, "EVDO rev.B");
        put(1, "GPRS");
        put(8, "HSDPA");
        put(10, "HSPA");
        put(15, "HSPA+");
        put(9, "HSUPA");
        put(11, "iDen");
        put(3, "UMTS");
        put(12, "EVDO rev.B");
        if (C1818sd.a(11)) {
            put(14, "eHRPD");
            put(13, VungleApiClient.ConnectionTypeDetail.LTE);
            if (C1818sd.a(13)) {
                put(15, "HSPA+");
            }
        }
    }
}
