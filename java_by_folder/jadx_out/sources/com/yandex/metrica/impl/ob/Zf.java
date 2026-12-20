package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Zf {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[C1789ra.a.values().length];
        a = iArr;
        try {
            iArr[C1789ra.a.EVENT_TYPE_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[C1789ra.a.EVENT_TYPE_INIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[C1789ra.a.EVENT_TYPE_UPDATE_FOREGROUND_TIME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
