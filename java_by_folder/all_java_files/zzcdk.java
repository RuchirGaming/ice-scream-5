package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcdk implements zzfko {
    final /* synthetic */ zzcdi zza;
    final /* synthetic */ zzcdg zzb;

    zzcdk(zzcdl zzcdlVar, zzcdi zzcdiVar, zzcdg zzcdgVar) {
        this.zza = zzcdiVar;
        this.zzb = zzcdgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zzb(Object obj) {
        this.zza.zza(obj);
    }
}
