package com.google.android.gms.ads.internal.util;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcf {
    private static zzcf zzb;
    String zza;

    private zzcf() {
    }

    public static zzcf zza() {
        if (zzb == null) {
            zzb = new zzcf();
        }
        return zzb;
    }
}
