package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class AssetPackState {
    public static AssetPackState b(String str, int i, int i2, long j, long j2, double d, int i3) {
        return new bh(str, i, i2, j, j2, (int) Math.rint(100.0d * d), i3);
    }

    static AssetPackState c(Bundle bundle, String str, bz bzVar, az azVar) {
        int iA = azVar.a(bundle.getInt(com.google.android.play.core.internal.i.e("status", str)), str);
        int i = bundle.getInt(com.google.android.play.core.internal.i.e("error_code", str));
        long j = bundle.getLong(com.google.android.play.core.internal.i.e("bytes_downloaded", str));
        long j2 = bundle.getLong(com.google.android.play.core.internal.i.e("total_bytes_to_download", str));
        double dB = bzVar.b(str);
        long j3 = bundle.getLong(com.google.android.play.core.internal.i.e("pack_version", str));
        long j4 = bundle.getLong(com.google.android.play.core.internal.i.e("pack_base_version", str));
        return b(str, iA, i, j, j2, dB, (iA != 4 || j4 == 0 || j4 == j3) ? 1 : 2);
    }

    public abstract int a();

    public abstract long bytesDownloaded();

    public abstract int errorCode();

    public abstract String name();

    public abstract int status();

    public abstract long totalBytesToDownload();

    public abstract int transferProgressPercentage();
}
