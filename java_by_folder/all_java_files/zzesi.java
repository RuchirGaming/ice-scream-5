package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzesi implements zzeft<zzdmb> {
    final /* synthetic */ zzesj zza;

    zzesi(zzesj zzesjVar) {
        this.zza = zzesjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final /* bridge */ /* synthetic */ void zzb(zzdmb zzdmbVar) {
        zzdmb zzdmbVar2 = zzdmbVar;
        synchronized (this.zza) {
            this.zza.zzf = zzdmbVar2;
            this.zza.zzf.zzQ();
        }
    }
}
