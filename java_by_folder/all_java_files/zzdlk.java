package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdlk implements zzfko<zzcib> {
    final /* synthetic */ String zza;
    final /* synthetic */ zzblp zzb;

    zzdlk(zzdlt zzdltVar, String str, zzblp zzblpVar) {
        this.zza = str;
        this.zzb = zzblpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzcib zzcibVar) {
        zzcibVar.zzab(this.zza, this.zzb);
    }
}
