package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ja implements jb {
    private static final Object a = new Object();
    private static volatile ja b;
    private final jc c;
    private final iz d = new iz();

    private ja(Context context) {
        this.c = new jc(context);
    }

    public static ja a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new ja(context);
                }
            }
        }
        return b;
    }

    @Override // com.yandex.mobile.ads.impl.jb
    public final String a() {
        String strA;
        synchronized (a) {
            strA = this.c.a();
            if (strA == null) {
                strA = UUID.randomUUID().toString().replace("-", "").toLowerCase(Locale.US);
                this.c.a(strA);
            }
        }
        return strA;
    }
}
