package com.yodo1.nohttp.error;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class TimeoutError extends Exception {
    private static final long serialVersionUID = 1164986;

    public TimeoutError() {
    }

    public TimeoutError(String str) {
        super(str);
    }

    public TimeoutError(String str, Throwable th) {
        super(str, th);
    }

    public TimeoutError(Throwable th) {
        super(th);
    }
}
