package com.yodo1.nohttp.error;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class StorageReadWriteError extends Exception {
    private static final long serialVersionUID = 178946465;

    public StorageReadWriteError() {
    }

    public StorageReadWriteError(String str) {
        super(str);
    }

    public StorageReadWriteError(String str, Throwable th) {
        super(str, th);
    }

    public StorageReadWriteError(Throwable th) {
        super(th);
    }
}
