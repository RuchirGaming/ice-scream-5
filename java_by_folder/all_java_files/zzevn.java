package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzevn implements zzfko<Void> {
    final /* synthetic */ zzevq zza;
    final /* synthetic */ zzevr zzb;

    zzevn(zzevr zzevrVar, zzevq zzevqVar) {
        this.zzb = zzevrVar;
        this.zza = zzevqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        synchronized (this.zzb) {
            zzevr.zzd(this.zzb, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(Void r3) {
        synchronized (this.zzb) {
            zzevr.zzd(this.zzb, null);
            this.zzb.zzd.addFirst(this.zza);
            if (this.zzb.zzf == 1) {
                this.zzb.zzh();
            }
        }
    }
}
