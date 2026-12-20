package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jz implements Iz<String> {
    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(String str) {
        if (TextUtils.isEmpty(str)) {
            return Gz.a(this, "ApiKey is empty. Please, read official documentation how to obtain one: https://tech.yandex.com/metrica-mobile-sdk/doc/mobile-sdk-dg/concepts/android-initialize-docpage/");
        }
        try {
            UUID.fromString(str);
            return Gz.a(this);
        } catch (Throwable unused) {
            return Gz.a(this, "Invalid ApiKey=" + str + ". Please, read official documentation how to obtain one: https://tech.yandex.com/metrica-mobile-sdk/doc/mobile-sdk-dg/concepts/android-initialize-docpage/");
        }
    }
}
