package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Yb {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Zb.b.values().length];
        a = iArr;
        try {
            iArr[Zb.b.EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Zb.b.PENDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Zb.b.SHOULD_NOT_EXECUTE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Zb.b.PREPARING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Zb.b.EXECUTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[Zb.b.SUCCESS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[Zb.b.FAILED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[Zb.b.REMOVED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
