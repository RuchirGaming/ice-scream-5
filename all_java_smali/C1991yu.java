package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1991yu {
    void a(Du du, Lx.a aVar) {
        C1702nq c1702nq = new C1702nq();
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("retry_policy");
        int iOptInt = c1702nq.K;
        int iOptInt2 = c1702nq.L;
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject.optInt("exponential_multiplier", c1702nq.L);
        }
        du.a(new Nt(iOptInt, iOptInt2));
    }
}
