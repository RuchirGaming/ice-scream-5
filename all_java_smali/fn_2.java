package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fn {
    public static String a(String str) {
        String strTrim = str.trim();
        return !strTrim.isEmpty() ? "yma_".concat(String.valueOf(strTrim)) : "";
    }
}
