package com.yodo1.nohttp.error;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class UnKnownHostError extends Exception {
    private static final long serialVersionUID = 1149646;

    public UnKnownHostError() {
    }

    public UnKnownHostError(String str) {
        super(str);
    }

    public UnKnownHostError(String str, Throwable th) {
        super(str, th);
    }

    public UnKnownHostError(Throwable th) {
        super(th);
    }
}
