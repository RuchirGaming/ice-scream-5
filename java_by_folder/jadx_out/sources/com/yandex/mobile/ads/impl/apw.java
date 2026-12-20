package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apw {
    private static final Object a = new Object();
    private static volatile apw b;
    private final apv c = new apv();

    private apw() {
    }

    public static apw a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new apw();
                }
            }
        }
        return b;
    }

    public final apx a(avo avoVar) {
        return this.c.get(avoVar);
    }

    public final void a(avo avoVar, apx apxVar) {
        this.c.put(avoVar, apxVar);
    }
}
