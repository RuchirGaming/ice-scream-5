package com.yandex.mobile.ads.impl;

import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fr {
    private final fq a = new fq();

    public static String a() {
        return a("%d.%d%d");
    }

    public static String b() {
        return a("%d.%d.%d");
    }

    private static String a(String str) {
        fs fsVarA = fq.a();
        return String.format(Locale.US, str, Integer.valueOf(fsVarA.a()), Integer.valueOf(fsVarA.b()), Integer.valueOf(fsVarA.c()));
    }
}
