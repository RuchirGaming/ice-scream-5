package com.yodo1.nohttp.tools;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface CacheStore<T> {
    boolean clear();

    T get(String str);

    boolean remove(String str);

    T replace(String str, T t);
}
