package com.google.android.gms.tasks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(Task<TResult> task) throws Exception;
}
