package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1712oa {
    private Tx a = new Tx();
    private Zy b;

    C1712oa(Zy zy) {
        this.b = zy;
    }

    void a(String str, String str2) {
        this.b.a(this.a, str, str2);
    }

    String a() {
        if (this.a.isEmpty()) {
            return null;
        }
        return new JSONObject(this.a).toString();
    }
}
