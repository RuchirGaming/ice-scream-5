package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzexb implements zzfko {
    final /* synthetic */ zzewr zza;
    final /* synthetic */ zzexc zzb;

    zzexb(zzexc zzexcVar, zzewr zzewrVar) {
        this.zzb = zzexcVar;
        this.zza = zzewrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        this.zzb.zza.zzd.zzc(this.zza, th);
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zzb(Object obj) {
        this.zzb.zza.zzd.zzd(this.zza);
    }
}
