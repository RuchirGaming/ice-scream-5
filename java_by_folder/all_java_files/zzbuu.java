package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbuu extends zzbjj {
    final /* synthetic */ zzbuw zza;

    /* synthetic */ zzbuu(zzbuw zzbuwVar, zzbut zzbutVar) {
        this.zza = zzbuwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjk
    public final void zze(zzbja zzbjaVar, String str) {
        if (this.zza.zzb == null) {
            return;
        }
        this.zza.zzb.onCustomClick(this.zza.zzf(zzbjaVar), str);
    }
}
