package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ags<T, V> {
    private static final alb a = null;

    public abstract akx<T> a(String str, V v);

    protected static akx<T> a(String str, String str2, T t) {
        return new akx<>(str, str2, t, a, false, false);
    }
}
