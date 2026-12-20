package com.yandex.mobile.ads.impl;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ff {
    private static final AtomicLong a = new AtomicLong();

    public static long a() {
        return a.getAndIncrement();
    }
}
