package com.yodo1.nohttp.error;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class StorageSpaceNotEnoughError extends Exception {
    private static final long serialVersionUID = 11786348;

    public StorageSpaceNotEnoughError() {
    }

    public StorageSpaceNotEnoughError(String str) {
        super(str);
    }

    public StorageSpaceNotEnoughError(String str, Throwable th) {
        super(str, th);
    }

    public StorageSpaceNotEnoughError(Throwable th) {
        super(th);
    }
}
