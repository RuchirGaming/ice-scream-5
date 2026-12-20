package com.yandex.metrica.impl.ob;

import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1870ud {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final Long e;

    public C1870ud(String str, String str2, boolean z, int i, Long l) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = l;
    }

    public JSONObject a() {
        try {
            return new JSONObject().put("mac", this.a).put("ssid", this.b).put("signal_strength", this.d).put("is_connected", this.c).put("last_visible_offset_seconds", this.e);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static JSONArray a(Collection<C1870ud> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            Iterator<C1870ud> it = collection.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = it.next().a();
                if (jSONObjectA != null) {
                    jSONArray.put(jSONObjectA);
                }
            }
        }
        return jSONArray;
    }
}
