package com.fyber.inneractive.sdk.a;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e<ResultData> {
    public ResultData a;
    public String b;
    private Exception c;

    public e(ResultData resultdata, String str) {
        this.a = resultdata;
        this.b = str;
    }

    private e(Exception exc) {
        this.c = exc;
    }

    public static <ResultData> e<ResultData> a(Exception exc) {
        return new e<>(exc);
    }
}
