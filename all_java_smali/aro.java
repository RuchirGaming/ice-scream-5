package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aro<T> {
    public final T a;
    public final arf.a b;
    public final arz c;
    public boolean d;

    public interface a {
        void a(arz arzVar);
    }

    public interface b<T> {
        void a(T t);
    }

    public static <T> aro<T> a(T t, arf.a aVar) {
        return new aro<>(t, aVar);
    }

    public static <T> aro<T> a(arz arzVar) {
        return new aro<>(arzVar);
    }

    private aro(T t, arf.a aVar) {
        this.d = false;
        this.a = t;
        this.b = aVar;
        this.c = null;
    }

    private aro(arz arzVar) {
        this.d = false;
        this.a = null;
        this.b = null;
        this.c = arzVar;
    }
}
