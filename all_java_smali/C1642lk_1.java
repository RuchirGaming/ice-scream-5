package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1642lk {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.yandex.metrica.gpllibrary.b.EnumC0180b.values().length];
        a = iArr;
        try {
            iArr[com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_LOW_POWER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_BALANCED_POWER_ACCURACY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_HIGH_ACCURACY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
