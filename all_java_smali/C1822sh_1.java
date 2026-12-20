package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1822sh {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[C1848th.b.values().length];
        a = iArr;
        try {
            iArr[C1848th.b.FOREGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[C1848th.b.BACKGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[C1848th.b.EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
