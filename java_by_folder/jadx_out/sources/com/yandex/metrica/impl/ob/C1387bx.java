package com.yandex.metrica.impl.ob;

import android.app.Activity;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1387bx implements InterfaceC1941ww {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1941ww
    public JSONObject a(Activity activity, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sid", activity.getClass().getName()).put("cid", j);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
