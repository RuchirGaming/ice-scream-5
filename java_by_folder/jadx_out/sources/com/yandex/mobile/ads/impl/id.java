package com.yandex.mobile.ads.impl;

import com.yandex.metrica.IIdentifierCallback;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class id {
    private static final Map<IIdentifierCallback.Reason, String> a;

    id() {
    }

    static {
        EnumMap enumMap = new EnumMap(IIdentifierCallback.Reason.class);
        a = enumMap;
        enumMap.put(IIdentifierCallback.Reason.NETWORK, "Network error");
        a.put(IIdentifierCallback.Reason.INVALID_RESPONSE, "Invalid response");
        a.put(IIdentifierCallback.Reason.UNKNOWN, "Unknown");
    }

    static String a(IIdentifierCallback.Reason reason) {
        String str = a.get(reason);
        return str != null ? str : "Unknown";
    }
}
