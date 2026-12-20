package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class RuntimeExecutionException extends j {
    public RuntimeExecutionException(Throwable th) {
        super(th);
    }

    @Override // com.google.android.play.core.tasks.j
    public final int getErrorCode() {
        return -100;
    }
}
