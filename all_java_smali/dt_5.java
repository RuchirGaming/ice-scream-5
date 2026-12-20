package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class dt implements FilenameFilter {
    static final FilenameFilter a = new dt();

    private dt() {
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return du.a.matcher(str).matches();
    }
}
