package com.yandex.mobile.ads.mediation.base;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b {
    public static Map<String, String> a(a aVar) {
        HashMap map = new HashMap();
        try {
            MediatedAdapterInfo adapterInfo = aVar.getAdapterInfo();
            a(map, "mediation_adapter_version", adapterInfo.getAdapterVersion());
            a(map, "mediation_network_name", adapterInfo.getNetworkName());
            a(map, "mediation_network_sdk_version", adapterInfo.getNetworkSdkVersion());
        } catch (Exception unused) {
        }
        return map;
    }

    private static void a(Map<String, String> map, String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        map.put(str, str2);
    }
}
