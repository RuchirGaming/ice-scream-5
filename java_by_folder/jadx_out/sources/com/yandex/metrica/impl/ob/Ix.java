package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ix {
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C1662md.b(Ia.c(str.getBytes()));
    }

    public String a() {
        return UUID.randomUUID().toString().replace("-", "").toLowerCase(Locale.US);
    }
}
