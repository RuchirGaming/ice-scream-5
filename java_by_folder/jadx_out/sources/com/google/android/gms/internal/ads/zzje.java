package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzje implements zzlf {
    final /* synthetic */ zzjl zza;

    zzje(zzjl zzjlVar) {
        this.zza = zzjlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlf
    public final void zza(long j) {
        if (j >= 2000) {
            zzjl.zzo(this.zza, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlf
    public final void zzb() {
        this.zza.zzf.zzf(2);
    }
}
