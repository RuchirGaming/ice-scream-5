package com.google.common.util.concurrent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface AsyncCallable<V> {
    ListenableFuture<V> call() throws Exception;
}
