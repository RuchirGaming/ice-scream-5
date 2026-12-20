package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1784qu {
    private final C1722ok a;

    C1784qu() {
        this(new C1722ok());
    }

    void a(Du du, Lx.a aVar) {
        if (du.c().f) {
            C1702nq.f fVar = new C1702nq.f();
            JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("identity_light_collecting");
            if (jSONObjectOptJSONObject != null) {
                fVar.b = jSONObjectOptJSONObject.optLong("min_interval_seconds", fVar.b);
            }
            du.a(this.a.b(fVar));
        }
    }

    C1784qu(C1722ok c1722ok) {
        this.a = c1722ok;
    }
}
