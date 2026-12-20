package com.yodo1.nohttp.error;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class NotFoundCacheError extends Exception {
    private static final long serialVersionUID = 115481468;

    public NotFoundCacheError() {
    }

    public NotFoundCacheError(String str) {
        super(str);
    }

    public NotFoundCacheError(String str, Throwable th) {
        super(str, th);
    }

    public NotFoundCacheError(Throwable th) {
        super(th);
    }
}
