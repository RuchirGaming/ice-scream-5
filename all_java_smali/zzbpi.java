package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbpi implements zzcdi<zzbpr> {
    final /* synthetic */ zzbpk zza;

    zzbpi(zzbpk zzbpkVar) {
        this.zza = zzbpkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdi
    public final /* bridge */ /* synthetic */ void zza(zzbpr zzbprVar) {
        com.google.android.gms.ads.internal.util.zze.zza("Releasing engine reference.");
        this.zza.zzb.zzb();
    }
}
