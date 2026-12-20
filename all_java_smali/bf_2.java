package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bf {
    public static be a(Context context, hg hgVar, dr drVar, bg bgVar, String str) {
        ht htVarA = hs.a().a(context);
        if (htVarA != null && htVarA.h()) {
            return new bd(context, hgVar, drVar, bgVar, str);
        }
        return new bc(context, hgVar, drVar, bgVar, str);
    }
}
