package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cz implements Iz<String> {
    private final String a;

    public Cz(String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return Gz.a(this);
        }
        return Gz.a(this, this.a + " is empty.");
    }
}
