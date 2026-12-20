package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1374bk {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[r.a.values().length];
        a = iArr;
        try {
            iArr[r.a.ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[r.a.WORKING_SET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[r.a.FREQUENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[r.a.RARE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
