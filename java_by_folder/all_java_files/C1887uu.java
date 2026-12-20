package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1887uu {
    void a(Du du, Lx.a aVar) {
        long jOptLong;
        long jOptLong2;
        if (du.c().c) {
            JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("permissions_collecting");
            C1702nq.i iVar = new C1702nq.i();
            if (jSONObjectOptJSONObject != null) {
                jOptLong = jSONObjectOptJSONObject.optLong("check_interval_seconds", iVar.b);
                jOptLong2 = jSONObjectOptJSONObject.optLong("force_send_interval_seconds", iVar.c);
            } else {
                jOptLong = iVar.b;
                jOptLong2 = iVar.c;
            }
            du.a(new Lt(jOptLong, jOptLong2));
        }
    }
}
