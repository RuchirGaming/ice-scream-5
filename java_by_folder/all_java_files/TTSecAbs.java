package com.bytedance.sdk.openadsdk;

import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class TTSecAbs {
    public String NM_getAppKey() {
        return "911f060a-e7b9-40d3-ae95-e5fa5d32a312";
    }

    public String NM_getInstallId() {
        return null;
    }

    public abstract String NM_pullSg();

    public abstract String NM_pullVer(String str);

    public abstract void NM_reportNow(String str);

    public abstract void NM_setParams(String str);

    public String NM_getDeviceId() {
        return i.a(n.a());
    }

    public Map<String, Object> NM_getCustomInfo() {
        if (g.b().d() == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("app_id", g.b().d());
        return map;
    }
}
