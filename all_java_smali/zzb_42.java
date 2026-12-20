package com.google.android.gms.common.util;

import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzb {
    public static boolean zza() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
