package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzbgs<T> {
    private final String zza;
    private final T zzb;
    private final int zzc;

    protected zzbgs(String str, T t, int i) {
        this.zza = str;
        this.zzb = t;
        this.zzc = i;
    }

    public static zzbgs<Boolean> zza(String str, boolean z) {
        return new zzbgs<>(str, Boolean.valueOf(z), 1);
    }

    public static zzbgs<Long> zzb(String str, long j) {
        return new zzbgs<>(str, Long.valueOf(j), 2);
    }

    public static zzbgs<Double> zzc(String str, double d) {
        return new zzbgs<>(str, Double.valueOf(d), 3);
    }

    public static zzbgs<String> zzd(String str, String str2) {
        return new zzbgs<>(str, str2, 4);
    }

    public final T zze() {
        zzbhp zzbhpVarZza = zzbhq.zza();
        if (zzbhpVarZza == null) {
            throw new IllegalStateException("Flag is not initialized.");
        }
        int i = this.zzc - 1;
        if (i == 0) {
            return (T) zzbhpVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i != 1) {
            return i != 2 ? (T) zzbhpVarZza.zzd(this.zza, (String) this.zzb) : (T) zzbhpVarZza.zzc(this.zza, ((Double) this.zzb).doubleValue());
        }
        return (T) zzbhpVarZza.zzb(this.zza, ((Long) this.zzb).longValue());
    }
}
