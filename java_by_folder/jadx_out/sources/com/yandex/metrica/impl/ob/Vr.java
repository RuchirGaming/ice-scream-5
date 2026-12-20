package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Vr {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Wr.b.values().length];
        a = iArr;
        try {
            iArr[Wr.b.EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Wr.b.RECEIVER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Wr.b.WAIT_FOR_RECEIVER_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Wr.b.HAS_FROM_PLAY_SERVICES.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Wr.b.HAS_FROM_RECEIVER_ONLY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
