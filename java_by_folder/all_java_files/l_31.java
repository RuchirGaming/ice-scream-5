package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class l implements e {
    public static final l a = new l();
    private static final AtomicReference<f> b = new AtomicReference<>(null);

    private l() {
        super("INSTANCE", 0);
    }

    @Override // com.google.android.play.core.splitinstall.e
    public final f a() {
        return b.get();
    }

    public final void b(f fVar) {
        b.set(fVar);
    }
}
