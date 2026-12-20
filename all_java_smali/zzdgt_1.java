package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdgt implements zzasi {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdgu zzb;

    zzdgt(zzdgu zzdguVar, String str) {
        this.zzb = zzdguVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzasi
    public final void zzc(zzash zzashVar) {
        if (zzashVar.zzj) {
            this.zzb.zzx.put(this.zza, true);
            zzdgu zzdguVar = this.zzb;
            zzdguVar.zzp(zzdguVar.zzn.zzbI(), this.zzb.zzn.zzj(), this.zzb.zzn.zzk(), true);
        }
    }
}
