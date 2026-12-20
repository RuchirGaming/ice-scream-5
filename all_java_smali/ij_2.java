package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ij {
    private final hr a;

    public ij(hr hrVar) {
        this.a = hrVar;
    }

    final void a(ih ihVar, String str) {
        String strA = ihVar.a();
        String strB = ihVar.b();
        String strC = ihVar.c();
        if (TextUtils.isEmpty(strA)) {
            strA = "https://mobile.yandexadexchange.net";
        }
        this.a.d(strA);
        this.a.a(strB);
        this.a.b(strC);
        this.a.c(str);
    }
}
