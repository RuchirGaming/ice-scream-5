package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afm {
    private final Object a = new Object();
    private afl b = afl.INITIAL;

    public final afl a() {
        afl aflVar;
        synchronized (this.a) {
            aflVar = this.b;
        }
        return aflVar;
    }

    public final void a(afl aflVar) {
        synchronized (this.a) {
            this.b = aflVar;
        }
    }
}
