package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bu {
    private static final Map<String, Integer> a;
    private static final Map<String, Integer> b;
    private static final Map<String, Integer> c;
    private static final Map<String, Integer> d;
    private final Nk e;

    static {
        HashMap map = new HashMap(3);
        map.put("all_matches", 1);
        map.put("first_match", 2);
        map.put("match_lost", 3);
        a = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap(2);
        map2.put("aggressive", 1);
        map2.put("sticky", 2);
        b = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap(3);
        map3.put("one", 1);
        map3.put("few", 2);
        map3.put("max", 3);
        c = Collections.unmodifiableMap(map3);
        HashMap map4 = new HashMap();
        map4.put("low_power", 1);
        map4.put("balanced", 2);
        map4.put("low_latency", 3);
        d = Collections.unmodifiableMap(map4);
    }

    public Bu() {
        this(new Nk());
    }

    private C1702nq.a.C0192a.C0193a b(JSONObject jSONObject) {
        Integer numC;
        if (jSONObject == null || (numC = Lx.c(jSONObject, "id")) == null) {
            return null;
        }
        C1702nq.a.C0192a.C0193a c0193a = new C1702nq.a.C0192a.C0193a();
        c0193a.b = numC.intValue();
        c0193a.c = Lx.a(jSONObject, "data", c0193a.c);
        c0193a.d = Lx.a(jSONObject, "data_mask", c0193a.d);
        return c0193a;
    }

    private C1702nq.a.C0192a c(JSONObject jSONObject) {
        C1702nq.a.C0192a c0192a;
        boolean z = false;
        boolean z2 = true;
        if (jSONObject != null) {
            c0192a = new C1702nq.a.C0192a();
            String strOptString = jSONObject.optString("device_address", null);
            if (strOptString != null) {
                c0192a.c = strOptString;
                z2 = false;
            }
            String strOptString2 = jSONObject.optString(TapjoyConstants.TJC_DEVICE_NAME, null);
            if (strOptString2 != null) {
                c0192a.d = strOptString2;
                z2 = false;
            }
            C1702nq.a.C0192a.C0193a c0193aB = b(jSONObject.optJSONObject("manufacturer_data"));
            if (c0193aB != null) {
                c0192a.e = c0193aB;
                z2 = false;
            }
            C1702nq.a.C0192a.b bVarE = e(jSONObject.optJSONObject("service_data"));
            if (bVarE != null) {
                c0192a.f = bVarE;
                z2 = false;
            }
            C1702nq.a.C0192a.c cVarF = f(jSONObject.optJSONObject("service_uuid"));
            if (cVarF != null) {
                c0192a.g = cVarF;
            } else {
                z = z2;
            }
        } else {
            c0192a = null;
            z = true;
        }
        if (z) {
            return null;
        }
        return c0192a;
    }

    private C1702nq.a.b d(JSONObject jSONObject) {
        C1702nq.a.b bVar = new C1702nq.a.b();
        if (jSONObject != null) {
            Integer numA = a(jSONObject, "callback_type", a);
            if (numA != null) {
                bVar.b = numA.intValue();
            }
            Integer numA2 = a(jSONObject, "match_mode", b);
            if (numA2 != null) {
                bVar.c = numA2.intValue();
            }
            Integer numA3 = a(jSONObject, "num_of_matches", c);
            if (numA3 != null) {
                bVar.d = numA3.intValue();
            }
            Integer numA4 = a(jSONObject, "scan_mode", d);
            if (numA4 != null) {
                bVar.e = numA4.intValue();
            }
            bVar.f = C1549hy.a(Lx.e(jSONObject, "report_delay"), TimeUnit.SECONDS, bVar.f);
        }
        return bVar;
    }

    private C1702nq.a.C0192a.b e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("uuid", null);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        C1702nq.a.C0192a.b bVar = new C1702nq.a.C0192a.b();
        bVar.b = strOptString;
        bVar.c = Lx.a(jSONObject, "data", bVar.c);
        bVar.d = Lx.a(jSONObject, "data_mask", bVar.d);
        return bVar;
    }

    private C1702nq.a.C0192a.c f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("uuid", null);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        C1702nq.a.C0192a.c cVar = new C1702nq.a.C0192a.c();
        cVar.b = strOptString;
        cVar.c = jSONObject.optString("data_mask", cVar.c);
        return cVar;
    }

    void a(Du du, Lx.a aVar) {
        du.a(this.e.b(a(aVar)));
    }

    public Bu(Nk nk) {
        this.e = nk;
    }

    private C1702nq.a a(JSONObject jSONObject) {
        C1702nq.a aVar = new C1702nq.a();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ble_collecting");
        if (jSONObjectOptJSONObject != null) {
            aVar.b = d(jSONObjectOptJSONObject.optJSONObject("scan_settings"));
            aVar.c = a(jSONObjectOptJSONObject.optJSONArray("filters"));
            aVar.d = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "same_beacon_min_reporting_interval"), TimeUnit.SECONDS, aVar.d);
            aVar.e = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "first_delay_seconds"), TimeUnit.SECONDS, aVar.e);
        } else {
            aVar.b = new C1702nq.a.b();
        }
        return aVar;
    }

    private C1702nq.a.C0192a[] a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                C1702nq.a.C0192a c0192aC = c(jSONArray.optJSONObject(i));
                if (c0192aC != null) {
                    arrayList.add(c0192aC);
                }
            }
        }
        return (C1702nq.a.C0192a[]) arrayList.toArray(new C1702nq.a.C0192a[arrayList.size()]);
    }

    private Integer a(JSONObject jSONObject, String str, Map<String, Integer> map) {
        if (jSONObject.has(str)) {
            return map.get(jSONObject.optString(str));
        }
        return null;
    }
}
