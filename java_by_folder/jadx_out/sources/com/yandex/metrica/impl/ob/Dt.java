package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IParamsCallback;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Dt {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[IParamsCallback.Reason.values().length];
        a = iArr;
        try {
            iArr[IParamsCallback.Reason.NETWORK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[IParamsCallback.Reason.INVALID_RESPONSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
