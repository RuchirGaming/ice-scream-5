package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ep implements Iz<String> {
    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(String str) {
        if (str == null) {
            return Gz.a(this, "key is null");
        }
        if (str.startsWith("appmetrica")) {
            return Gz.a(this, "key starts with appmetrica");
        }
        return str.length() > 200 ? Gz.a(this, "key length more then 200 characters") : Gz.a(this);
    }
}
