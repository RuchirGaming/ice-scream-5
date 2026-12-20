package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class arz extends Exception {
    public final arl a;
    private long b;

    public arz() {
        this.a = null;
    }

    public arz(arl arlVar) {
        this.a = arlVar;
    }

    public arz(String str) {
        super(str);
        this.a = null;
    }

    public arz(String str, Throwable th) {
        super(str, th);
        this.a = null;
    }

    public arz(Throwable th) {
        super(th);
        this.a = null;
    }

    public void a(long j) {
        this.b = j;
    }
}
