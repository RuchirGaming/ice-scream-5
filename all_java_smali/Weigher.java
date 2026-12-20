package com.google.common.cache;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface Weigher<K, V> {
    int weigh(K k, V v);
}
