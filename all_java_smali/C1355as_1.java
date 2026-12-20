package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.as, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1355as {
    private final Qr a;

    public C1355as(Context context) {
        this(a(context));
    }

    public void a(Zr zr) {
        try {
            this.a.a(zr);
        } catch (Throwable th) {
            zr.a(th);
        }
    }

    C1355as(Qr qr) {
        this.a = qr;
    }

    private static Qr a(Context context) {
        Ur ur;
        if (_c.a("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                ur = new Ur(context);
            } catch (Throwable unused) {
                ur = null;
            }
        } else {
            ur = null;
        }
        return ur == null ? new _r() : ur;
    }
}
