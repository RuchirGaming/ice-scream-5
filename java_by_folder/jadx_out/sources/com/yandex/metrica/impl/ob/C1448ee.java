package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1448ee {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[At.b.c.values().length];
        b = iArr;
        try {
            iArr[At.b.c.ONE_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[At.b.c.FEW_AD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[At.b.a.values().length];
        a = iArr2;
        try {
            iArr2[At.b.a.MATCH_LOST.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[At.b.a.FIRST_MATCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
