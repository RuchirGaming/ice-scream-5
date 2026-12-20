package com.google.android.gms.internal.common;

import android.os.Build;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzi {
    private static volatile boolean zza = !zza();

    public static boolean zza() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
