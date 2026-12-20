package com.yandex.mobile.ads.impl;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ia {
    ia() {
    }

    static <T, S> S a(Callable<S> callable, T t) {
        if (t == null) {
            return null;
        }
        try {
            return callable.call();
        } catch (Throwable unused) {
            return null;
        }
    }
}
