package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdzt implements zzfko<zzcqo> {
    final /* synthetic */ zzdzu zza;

    zzdzt(zzdzu zzdzuVar) {
        this.zza = zzdzuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        zzazm zzazmVarZzg = this.zza.zza.zzb().zzg(th);
        this.zza.zzd.zzbM(zzazmVarZzg);
        zzeua.zza(zzazmVarZzg.zza, th, "DelayedBannerAd.onFailure");
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzcqo zzcqoVar) {
        zzcqoVar.zzQ();
    }
}
