package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Fw {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Kw.values().length];
        a = iArr;
        try {
            iArr[Kw.NULL_UI_ACCESS_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Kw.UI_PARING_FEATURE_DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Kw.NULL_UI_PARSING_CONFIG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Kw.FORBIDDEN_FOR_APP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Kw.FORBIDDEN_FOR_ACTIVITY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
