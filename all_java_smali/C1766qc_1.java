package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1766qc extends Sx<Integer, C1843tc.a> {
    C1766qc(C1843tc.a aVar) {
        super(aVar);
        a(1, C1843tc.a.WIFI);
        a(0, C1843tc.a.CELL);
        a(3, C1843tc.a.ETHERNET);
        a(2, C1843tc.a.BLUETOOTH);
        a(4, C1843tc.a.VPN);
        if (C1818sd.a(27)) {
            a(6, C1843tc.a.LOWPAN);
        }
        if (C1818sd.a(26)) {
            a(5, C1843tc.a.WIFI_AWARE);
        }
    }
}
