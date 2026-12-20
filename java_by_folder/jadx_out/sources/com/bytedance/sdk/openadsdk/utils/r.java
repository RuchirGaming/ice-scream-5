package com.bytedance.sdk.openadsdk.utils;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: compiled from: MemorySize.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class r {
    public static long a() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
