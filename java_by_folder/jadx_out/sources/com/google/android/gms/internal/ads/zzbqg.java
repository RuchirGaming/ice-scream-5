package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbqg implements zzcdg {
    final /* synthetic */ zzcde zza;
    final /* synthetic */ zzbpk zzb;

    zzbqg(zzbqi zzbqiVar, zzcde zzcdeVar, zzbpk zzbpkVar) {
        this.zza = zzcdeVar;
        this.zzb = zzbpkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdg
    public final void zza() {
        this.zza.zzd(new zzbpt("Unable to obtain a JavascriptEngine."));
        this.zzb.zza();
    }
}
