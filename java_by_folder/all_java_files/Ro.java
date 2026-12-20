package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Ro {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Qo.values().length];
        a = iArr;
        try {
            iArr[Qo.APP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Qo.RETAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Qo.SATELLITE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
