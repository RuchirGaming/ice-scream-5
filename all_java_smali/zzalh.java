package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzalh {
    private int zza;

    public void zza() {
        this.zza = 0;
    }

    public final boolean zzb() {
        return zzg(Integer.MIN_VALUE);
    }

    public final boolean zzc() {
        return zzg(4);
    }

    public final boolean zzd() {
        return zzg(1);
    }

    public final void zze(int i) {
        this.zza = i;
    }

    public final void zzf(int i) {
        this.zza |= Integer.MIN_VALUE;
    }

    protected final boolean zzg(int i) {
        return (this.zza & i) == i;
    }
}
