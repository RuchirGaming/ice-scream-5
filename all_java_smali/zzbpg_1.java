package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbpg implements zzcdg {
    final /* synthetic */ zzbpp zza;
    final /* synthetic */ zzbpq zzb;

    zzbpg(zzbpq zzbpqVar, zzbpp zzbppVar) {
        this.zzb = zzbpqVar;
        this.zza = zzbppVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdg
    public final void zza() {
        synchronized (this.zzb.zza) {
            this.zzb.zzh = 1;
            com.google.android.gms.ads.internal.util.zze.zza("Failed loading new engine. Marking new engine destroyable.");
            this.zza.zzc();
        }
    }
}
