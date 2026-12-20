package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ca {
    public static File a(Context context, String str) {
        String externalStorageState = Environment.getExternalStorageState();
        File externalCacheDir = "mounted".equals(externalStorageState) || (!Environment.isExternalStorageRemovable() && !"mounted_ro".equals(externalStorageState)) ? context.getExternalCacheDir() : null;
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        return new File(externalCacheDir.getPath() + File.separator + str);
    }
}
