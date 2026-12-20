package com.yandex.metrica.impl.ob;

import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ks, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1623ks {
    private final Map<String, String> a;

    public C1623ks() {
        HashMap map = new HashMap();
        this.a = map;
        map.put(TapjoyConstants.TJC_ANDROID_ID, "a");
        this.a.put("wakeup", "wu");
        this.a.put("easy_collecting", "ec");
        this.a.put("access_point", "ap");
        this.a.put("cells_around", "ca");
        this.a.put("google_aid", "g");
        this.a.put("huawei_oaid", "h");
        this.a.put("own_macs", "om");
        this.a.put("sim_imei", "sm");
        this.a.put("sim_info", "si");
        this.a.put("throttling", "tht");
        this.a.put("wifi_around", "wa");
        this.a.put("wifi_connected", "wc");
        this.a.put("features_collecting", "fc");
        this.a.put("cell_additional_info", "cai");
        this.a.put("cell_additional_info_connected_only", "caico");
        this.a.put("location_collecting", "lc");
        this.a.put("lbs_collecting", "lbs");
        this.a.put("package_info", "pi");
        this.a.put("permissions_collecting", "pc");
        this.a.put("sdk_list", "sl");
        this.a.put("socket", "s");
        this.a.put("telephony_restricted_to_location_tracking", "trtlt");
        this.a.put("identity_light_collecting", "ilc");
        this.a.put("ble_collecting", "bc");
        this.a.put("gpl_collecting", "gplc");
        this.a.put("retry_policy", "rp");
        this.a.put("ui_parsing", "up");
        this.a.put("ui_collecting_for_bridge", "ucfb");
        this.a.put("ui_event_sending", "ues");
        this.a.put("cache_control", "cc");
        this.a.put("mediascope_api_keys", "mak");
    }

    public String a(String str) {
        return this.a.containsKey(str) ? this.a.get(str) : str;
    }
}
