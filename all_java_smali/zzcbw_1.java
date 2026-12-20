package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcbw extends com.google.android.gms.ads.internal.util.zzb {
    final /* synthetic */ zzcby zza;

    zzcbw(zzcby zzcbyVar) {
        this.zza = zzcbyVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        zzbft zzbftVar = new zzbft(this.zza.zze, this.zza.zzf.zza);
        synchronized (this.zza.zza) {
            try {
                com.google.android.gms.ads.internal.zzs.zzl();
                zzbfw.zza(this.zza.zzg, zzbftVar);
            } catch (IllegalArgumentException e) {
                com.google.android.gms.ads.internal.util.zze.zzj("Cannot config CSI reporter.", e);
            }
        }
    }
}
