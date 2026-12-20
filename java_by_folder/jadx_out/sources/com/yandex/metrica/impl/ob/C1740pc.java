package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1740pc extends Sx<Integer, C1843tc.a> {
    C1740pc(C1843tc.a aVar) {
        super(aVar);
        a(1, C1843tc.a.WIFI);
        a(0, C1843tc.a.CELL);
        if (C1818sd.a(13)) {
            a(7, C1843tc.a.BLUETOOTH);
            a(9, C1843tc.a.ETHERNET);
        }
        a(4, C1843tc.a.MOBILE_DUN);
        a(5, C1843tc.a.MOBILE_HIPRI);
        a(2, C1843tc.a.MOBILE_MMS);
        a(3, C1843tc.a.MOBILE_SUPL);
        a(6, C1843tc.a.WIMAX);
        if (C1818sd.a(21)) {
            a(17, C1843tc.a.VPN);
        }
    }
}
