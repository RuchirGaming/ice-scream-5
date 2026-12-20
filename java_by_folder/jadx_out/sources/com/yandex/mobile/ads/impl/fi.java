package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.DisplayMetrics;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fi {
    public static long a(File file, long j) {
        long blockCount;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCount = (((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize())) / 50;
        } catch (IllegalArgumentException unused) {
            blockCount = j;
        }
        return Math.max(Math.min(blockCount, 104857600L), j);
    }

    public static int a(Context context) {
        int iMin;
        try {
            int iMaxMemory = (int) (Runtime.getRuntime().maxMemory() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            iMin = Math.min(iMaxMemory / 8, ((int) (((displayMetrics.widthPixels * displayMetrics.heightPixels) * displayMetrics.density) / 1024.0f)) * 3);
        } catch (IllegalArgumentException unused) {
            iMin = 5120;
        }
        return Math.max(iMin, 5120);
    }
}
