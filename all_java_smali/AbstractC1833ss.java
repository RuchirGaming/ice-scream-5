package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import com.yandex.metrica.impl.ob.C1435ds;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1833ss<T extends C1435ds> implements InterfaceC1782qs<T> {
    private Ay a;

    public void a(Uri.Builder builder, T t) {
        Ay ay = this.a;
        if (ay == null || ay.a() != By.AES_RSA) {
            return;
        }
        builder.appendQueryParameter("encrypted_request", "1");
    }

    public void a(Ay ay) {
        this.a = ay;
    }

    void a(String str, String str2, Uri.Builder builder) {
        if (str == null || !str.contains("source") || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter("commit_hash", str2);
    }
}
