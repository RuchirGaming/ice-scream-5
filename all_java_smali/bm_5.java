package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class bm implements av {
    bm() {
    }

    @Override // com.google.android.play.core.internal.av
    public final void a(ClassLoader classLoader, Set<File> set) {
        bl.c(classLoader, set);
    }

    @Override // com.google.android.play.core.internal.av
    public final boolean b(ClassLoader classLoader, File file, File file2, boolean z) {
        return bl.d(classLoader, file, file2, z);
    }
}
