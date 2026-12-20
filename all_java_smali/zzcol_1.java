package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcol implements zzfko<String> {
    final /* synthetic */ String zza;
    final /* synthetic */ zzcom zzb;

    zzcol(zzcom zzcomVar, String str) {
        this.zzb = zzcomVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        this.zzb.zzh.zza(this.zzb.zzg.zzb(this.zzb.zze, this.zzb.zzf, false, this.zza, null, this.zzb.zzf.zzd));
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(String str) {
        this.zzb.zzh.zza(this.zzb.zzg.zzb(this.zzb.zze, this.zzb.zzf, false, this.zza, str, this.zzb.zzf.zzd));
    }
}
