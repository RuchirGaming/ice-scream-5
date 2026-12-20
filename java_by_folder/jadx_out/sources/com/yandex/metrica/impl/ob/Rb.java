package com.yandex.metrica.impl.ob;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Rb implements FilenameFilter {
    final /* synthetic */ Sb a;

    Rb(Sb sb) {
        this.a = sb;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.endsWith(".dmp");
    }
}
