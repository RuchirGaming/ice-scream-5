package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2017zu {
    private final Hk a;

    C2017zu() {
        this(new Hk());
    }

    void a(Du du, Lx.a aVar) {
        C1702nq.k kVar = new C1702nq.k();
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("sdk_list");
        if (jSONObjectOptJSONObject != null) {
            kVar.b = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "min_collecting_interval_seconds"), TimeUnit.SECONDS, kVar.b);
            kVar.c = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "min_first_collecting_delay_seconds"), TimeUnit.SECONDS, kVar.c);
            kVar.d = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "min_collecting_delay_after_launch_seconds"), TimeUnit.SECONDS, kVar.d);
            kVar.e = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "min_request_retry_interval_seconds"), TimeUnit.SECONDS, kVar.e);
        }
        du.a(this.a.b(kVar));
    }

    C2017zu(Hk hk) {
        this.a = hk;
    }
}
