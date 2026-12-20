package com.yandex.mobile.ads.impl;

import com.yandex.metrica.YandexMetrica;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ac {
    public static String a() {
        try {
            return YandexMetrica.getLibraryVersion();
        } catch (Exception unused) {
            return null;
        }
    }
}
