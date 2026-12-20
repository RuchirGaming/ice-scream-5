package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1921wc {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[C1377bn.a.values().length];
        b = iArr;
        try {
            iArr[C1377bn.a.VISIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[C1377bn.a.FOREGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[C1377bn.a.BACKGROUND.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[C1996z.a.EnumC0200a.values().length];
        a = iArr2;
        try {
            iArr2[C1996z.a.EnumC0200a.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[C1996z.a.EnumC0200a.USB.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[C1996z.a.EnumC0200a.AC.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[C1996z.a.EnumC0200a.WIRELESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
