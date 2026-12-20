package com.yandex.metrica.impl.ob;

import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1340ad {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CounterConfiguration.a.values().length];
        a = iArr;
        try {
            iArr[CounterConfiguration.a.MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[CounterConfiguration.a.MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
