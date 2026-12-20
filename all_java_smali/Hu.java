package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Hu {
    Hu() {
    }

    C1702nq.s[] a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new C1702nq.s[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Integer numA = a(Lx.c(jSONObject, "type"));
                String strF = Lx.f(jSONObject, "value");
                if (numA != null && strF != null) {
                    C1702nq.s sVar = new C1702nq.s();
                    sVar.c = numA.intValue();
                    sVar.d = strF;
                    arrayList.add(sVar);
                }
            } catch (Throwable unused) {
            }
        }
        return (C1702nq.s[]) arrayList.toArray(new C1702nq.s[0]);
    }

    private Integer a(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? null : 3;
        }
        return 2;
    }
}
