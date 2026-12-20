package com.google.common.cache;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface RemovalListener<K, V> {
    void onRemoval(RemovalNotification<K, V> removalNotification);
}
