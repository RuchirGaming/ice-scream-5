package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class agp {
    private final amb a;

    agp(Context context) {
        this.a = new amb(context);
    }

    final alf a(aa<String> aaVar) {
        String strS = aaVar.s();
        if (TextUtils.isEmpty(strS)) {
            return null;
        }
        return this.a.a(strS);
    }
}
