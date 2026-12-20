package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Lj {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Zb.a.values().length];
        a = iArr;
        try {
            iArr[Zb.a.REPORT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Zb.a.STARTUP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Zb.a.LOCATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
