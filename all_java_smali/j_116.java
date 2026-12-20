package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class j extends RuntimeException {
    public j(String str) {
        super(str);
    }

    public j(Throwable th) {
        super(th);
    }

    public abstract int getErrorCode();
}
