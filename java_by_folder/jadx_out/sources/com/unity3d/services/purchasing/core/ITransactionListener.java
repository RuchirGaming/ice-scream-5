package com.unity3d.services.purchasing.core;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ITransactionListener {
    void onTransactionComplete(TransactionDetails transactionDetails);

    void onTransactionError(TransactionErrorDetails transactionErrorDetails);
}
