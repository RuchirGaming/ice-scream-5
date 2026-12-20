package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1679mu {
    private final C1454ek a;

    public C1679mu() {
        this(new C1454ek());
    }

    public Bt a(JSONObject jSONObject) {
        C1702nq.b bVar = new C1702nq.b();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject != null) {
            bVar.b = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "cells_around_ttl"), TimeUnit.SECONDS, bVar.b);
            bVar.c = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "wifi_networks_ttl"), TimeUnit.SECONDS, bVar.c);
            bVar.d = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "last_known_location_ttl"), TimeUnit.SECONDS, bVar.d);
            bVar.e = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "net_interfaces_ttl"), TimeUnit.SECONDS, bVar.e);
        }
        return this.a.b(bVar);
    }

    C1679mu(C1454ek c1454ek) {
        this.a = c1454ek;
    }
}
