package com.yandex.metrica.impl.ob;

import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1399ci {
    boolean a(File file) {
        return file.mkdir();
    }

    public boolean b(File file) {
        if (!file.exists()) {
            return a(file);
        }
        if (file.isDirectory()) {
            return true;
        }
        if (file.delete()) {
            return a(file);
        }
        return false;
    }
}
