package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class o {
    private static final AtomicReference<n> a = new AtomicReference<>(null);

    static n a() {
        return a.get();
    }

    public static void b(n nVar) {
        a.compareAndSet(null, nVar);
    }
}
