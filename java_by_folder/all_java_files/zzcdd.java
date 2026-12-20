package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcdd<T> extends zzcde<T> {
    private final T zza;

    private zzcdd(T t) {
        this.zza = t;
    }

    public static <T> zzcdd<T> zza(T t) {
        return new zzcdd<>(t);
    }

    public final void zzb() {
        zzc(this.zza);
    }
}
