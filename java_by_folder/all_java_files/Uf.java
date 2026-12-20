package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class Uf {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[C1789ra.a.values().length];
        a = iArr;
        try {
            iArr[C1789ra.a.EVENT_TYPE_REFERRER_RECEIVED_FROM_BROADCAST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[C1789ra.a.EVENT_TYPE_STARTUP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[C1789ra.a.EVENT_TYPE_REFERRER_OBTAINED_FROM_SERVICES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[C1789ra.a.EVENT_TYPE_UPDATE_PRE_ACTIVATION_CONFIG.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
