package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzefl implements zzeft<zzddu> {
    final /* synthetic */ zzefm zza;

    zzefl(zzefm zzefmVar) {
        this.zza = zzefmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzg = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeft
    public final /* bridge */ /* synthetic */ void zzb(zzddu zzdduVar) {
        zzddu zzdduVar2 = zzdduVar;
        synchronized (this.zza) {
            this.zza.zzg = zzdduVar2;
            this.zza.zzg.zzQ();
        }
    }
}
