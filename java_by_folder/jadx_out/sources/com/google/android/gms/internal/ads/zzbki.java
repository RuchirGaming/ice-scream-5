package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbki extends zzbjj {
    final /* synthetic */ zzbkk zza;

    /* synthetic */ zzbki(zzbkk zzbkkVar, zzbkh zzbkhVar) {
        this.zza = zzbkkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjk
    public final void zze(zzbja zzbjaVar, String str) {
        if (this.zza.zzb == null) {
            return;
        }
        this.zza.zzb.onCustomClick(this.zza.zzf(zzbjaVar), str);
    }
}
