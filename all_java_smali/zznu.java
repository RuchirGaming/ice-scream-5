package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zznu implements zzmw {
    final /* synthetic */ zznv zza;

    /* synthetic */ zznu(zznv zznvVar, zznt zzntVar) {
        this.zza = zznvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzmw
    public final void zza() {
        if (this.zza.zzl != null) {
            this.zza.zzl.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmw
    public final void zzb(Exception exc) {
        zzagm.zzb("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.zza.zzc.zzi(exc);
    }
}
