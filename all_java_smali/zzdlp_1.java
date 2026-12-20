package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzdlp implements com.google.android.gms.ads.internal.overlay.zzv {
    private final zzcxm zza;

    private zzdlp(zzcxm zzcxmVar) {
        this.zza = zzcxmVar;
    }

    static com.google.android.gms.ads.internal.overlay.zzv zza(zzcxm zzcxmVar) {
        return new zzdlp(zzcxmVar);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzv
    public final void zzf() {
        this.zza.zzb();
    }
}
