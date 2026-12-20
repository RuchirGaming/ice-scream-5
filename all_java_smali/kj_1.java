package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class kj {
    private final kh a = new kh();

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public static String a(Context context) {
        kg kfVar;
        if (context == null) {
            kfVar = new kf();
        } else {
            ht htVarA = hs.a().a(context);
            if (htVarA != null && htVarA.i()) {
                kfVar = new ke();
            } else {
                kfVar = new kf();
            }
        }
        return kfVar.a();
    }
}
