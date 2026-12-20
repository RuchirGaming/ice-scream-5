package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cd {
    private static final Object a = new Object();
    private static volatile arn b;

    public static arn a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    arn arnVarA = ce.a(context, 1);
                    b = arnVarA;
                    arnVarA.a();
                }
            }
        }
        return b;
    }
}
