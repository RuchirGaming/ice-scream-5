package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1350an {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[C1737p.a.values().length];
        a = iArr;
        try {
            iArr[C1737p.a.VISIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[C1737p.a.FOREGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[C1737p.a.BACKGROUND.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
