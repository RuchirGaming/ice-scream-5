package com.yodo1.nohttp.able;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface Cancelable {
    void cancel();

    @Deprecated
    boolean isCanceled();

    boolean isCancelled();
}
