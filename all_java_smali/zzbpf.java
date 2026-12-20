package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbpf implements zzcdi<zzbol> {
    final /* synthetic */ zzbpp zza;
    final /* synthetic */ zzbpq zzb;

    zzbpf(zzbpq zzbpqVar, zzbpp zzbppVar) {
        this.zzb = zzbpqVar;
        this.zza = zzbppVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdi
    public final /* bridge */ /* synthetic */ void zza(zzbol zzbolVar) {
        synchronized (this.zzb.zza) {
            this.zzb.zzh = 0;
            if (this.zzb.zzg != null && this.zza != this.zzb.zzg) {
                com.google.android.gms.ads.internal.util.zze.zza("New JS engine is loaded, marking previous one as destroyable.");
                this.zzb.zzg.zzc();
            }
            this.zzb.zzg = this.zza;
        }
    }
}
