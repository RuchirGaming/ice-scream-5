package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzesn implements zzeft<zzdmb> {
    final /* synthetic */ zzesp zza;

    zzesn(zzesp zzespVar) {
        this.zza = zzespVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzd = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final /* bridge */ /* synthetic */ void zzb(zzdmb zzdmbVar) {
        zzdmb zzdmbVar2 = zzdmbVar;
        synchronized (this.zza) {
            this.zza.zzd = zzdmbVar2;
            this.zza.zzd.zzQ();
        }
    }
}
