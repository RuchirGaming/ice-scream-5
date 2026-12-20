package com.yandex.mobile.ads.core.identifiers.ad.huawei;

import com.yandex.mobile.ads.impl.im;
import com.yandex.mobile.ads.impl.in;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class c {
    private final in a = new in();

    c() {
    }

    static im a(b bVar) {
        try {
            OpenDeviceIdentifierService openDeviceIdentifierServiceA = bVar.a();
            if (openDeviceIdentifierServiceA != null) {
                return in.a(openDeviceIdentifierServiceA.getOaid(), Boolean.valueOf(openDeviceIdentifierServiceA.isOaidTrackLimited()));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
