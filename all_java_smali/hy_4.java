package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: UidMap.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hy {
    private fk a;

    public hy(fk fkVar) {
        this.a = fkVar;
    }

    public final HashMap<String, String> a() {
        HashMap<String, String> map = new HashMap<>();
        map.put("u-id-map", b());
        return map;
    }

    private String b() {
        return new JSONObject(c()).toString();
    }

    private Map<String, String> c() {
        hw hwVarE;
        HashMap map = new HashMap();
        String strB = null;
        try {
            if (this.a.GPID && (hwVarE = hx.a().e()) != null && (strB = hwVarE.b()) != null) {
                map.put("GPID", strB);
            }
            a(map, strB);
        } catch (Exception unused) {
            hy.class.getSimpleName();
            a(map, strB);
        }
        return map;
    }

    private void a(Map<String, String> map, String str) {
        try {
            if (this.a.UM5 && str == null) {
                hx.a();
                hx.a();
                map.put("UM5", hx.a(hx.d(), "MD5"));
            }
            if (this.a.O1 && str == null) {
                hx.a();
                hx.a();
                map.put("O1", hx.a(hx.d(), "SHA-1"));
            }
        } catch (Exception unused) {
            hy.class.getSimpleName();
        }
    }
}
