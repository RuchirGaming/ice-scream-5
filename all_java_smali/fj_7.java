package com.yandex.mobile.ads.impl;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fj implements ThreadFactory {
    private final String a;

    public fj(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.a);
    }
}
