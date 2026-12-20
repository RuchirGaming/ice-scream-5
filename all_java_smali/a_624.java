package com.yandex.metrica.gpllibrary;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class a {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[b.EnumC0180b.values().length];
        a = iArr;
        try {
            iArr[b.EnumC0180b.PRIORITY_LOW_POWER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[b.EnumC0180b.PRIORITY_BALANCED_POWER_ACCURACY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[b.EnumC0180b.PRIORITY_HIGH_ACCURACY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
