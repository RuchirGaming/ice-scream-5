package com.yandex.mobile.ads.impl;

import com.tapjoy.TapjoyConstants;
import com.yandex.mobile.ads.AdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dv {
    private final dx a = new dx();
    private final dz b = new dz();

    public static Map<String, Object> a(AdRequest adRequest) {
        fl flVar = new fl(new HashMap());
        if (adRequest != null) {
            Map<String, String> parameters = adRequest.getParameters();
            fl flVar2 = new fl(new HashMap());
            if (parameters != null) {
                String str = parameters.get("adapter_network_name");
                String str2 = parameters.get(TapjoyConstants.TJC_ADAPTER_VERSION);
                String str3 = parameters.get("adapter_network_sdk_version");
                flVar2.b("adapter_network_name", str);
                flVar2.b(TapjoyConstants.TJC_ADAPTER_VERSION, str2);
                flVar2.b("adapter_network_sdk_version", str3);
            }
            Map<String, Object> mapA = flVar2.a();
            fl flVar3 = new fl(new HashMap());
            if (parameters != null) {
                String str4 = parameters.get("plugin_type");
                String str5 = parameters.get("plugin_version");
                flVar3.b("plugin_type", str4);
                flVar3.b("plugin_version", str5);
            }
            Map<String, Object> mapA2 = flVar3.a();
            flVar.a(mapA);
            flVar.a(mapA2);
        }
        return flVar.a();
    }
}
