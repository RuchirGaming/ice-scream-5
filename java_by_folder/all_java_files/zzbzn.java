package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbzn implements zzfko<Void> {
    final /* synthetic */ zzfla zza;

    zzbzn(zzbzo zzbzoVar, zzfla zzflaVar) {
        this.zza = zzflaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        zzbzo.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(Void r2) {
        zzbzo.zzc.remove(this.zza);
    }
}
