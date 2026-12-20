package com.yandex.mobile.ads.impl;

import com.yandex.metrica.IIdentifierCallback;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ic {
    private final id a = new id();

    public static String a() {
        return a("Connection timeout");
    }

    public static String b() {
        return a("Incorrect integration");
    }

    static String c() {
        return a("Invalid response");
    }

    static String a(IIdentifierCallback.Reason reason) {
        return a(id.a(reason));
    }

    private static String a(String str) {
        return "Internal state wasn't completely configured. " + str + ".";
    }
}
