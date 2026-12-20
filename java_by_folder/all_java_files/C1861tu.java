package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1861tu {
    public void a(Du du, Lx.a aVar) {
        if (du.c().j) {
            du.a(new C1929wk().b(a(aVar)));
        }
    }

    private C1702nq.t a(Lx.a aVar) {
        C1702nq.t tVar = new C1702nq.t();
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("wakeup");
        if (jSONObjectOptJSONObject == null) {
            return tVar;
        }
        tVar.b = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "collection_duration_seconds"), TimeUnit.SECONDS, tVar.b);
        tVar.c = Lx.a(jSONObjectOptJSONObject, "aggressive_relaunch", tVar.c);
        tVar.d = a(jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONArray("collection_interval_ranges_seconds"), tVar.d);
        return tVar;
    }

    private C1702nq.t.a[] a(JSONArray jSONArray, C1702nq.t.a[] aVarArr) {
        if (jSONArray != null && jSONArray.length() > 0) {
            try {
                aVarArr = new C1702nq.t.a[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    aVarArr[i] = new C1702nq.t.a();
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    aVarArr[i].c = TimeUnit.SECONDS.toMillis(jSONObject.getLong("min"));
                    aVarArr[i].d = TimeUnit.SECONDS.toMillis(jSONObject.getLong("max"));
                }
            } catch (Throwable unused) {
            }
        }
        return aVarArr;
    }
}
