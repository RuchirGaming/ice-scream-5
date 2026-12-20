package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeel implements zzeft<zzcqo> {
    final /* synthetic */ zzeem zza;

    zzeel(zzeem zzeemVar) {
        this.zza = zzeemVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzg = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final /* bridge */ /* synthetic */ void zzb(zzcqo zzcqoVar) {
        zzcqo zzcqoVar2 = zzcqoVar;
        synchronized (this.zza) {
            if (this.zza.zzg != null) {
                this.zza.zzg.zzR();
            }
            this.zza.zzg = zzcqoVar2;
            this.zza.zzg.zzQ();
        }
    }
}
