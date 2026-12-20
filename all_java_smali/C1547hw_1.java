package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1547hw {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[C1916vx.a.values().length];
        a = iArr;
        try {
            iArr[C1916vx.a.EQUALS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[C1916vx.a.CONTAINS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[C1916vx.a.MATCHES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[C1916vx.a.DOES_NOT_MATCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
