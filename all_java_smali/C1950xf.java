package com.yandex.metrica.impl.ob;

import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
/* synthetic */ class C1950xf {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CounterConfiguration.a.values().length];
        a = iArr;
        try {
            iArr[CounterConfiguration.a.COMMUTATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[CounterConfiguration.a.MAIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[CounterConfiguration.a.SELF_DIAGNOSTIC_MAIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[CounterConfiguration.a.SELF_DIAGNOSTIC_MANUAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[CounterConfiguration.a.MANUAL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[CounterConfiguration.a.APPMETRICA.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
