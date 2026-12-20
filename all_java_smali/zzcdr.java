package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcdr implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzcdz zzb;

    zzcdr(zzcdz zzcdzVar, MediaPlayer mediaPlayer) {
        this.zzb = zzcdzVar;
        this.zza = mediaPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdz.zzs(this.zzb, this.zza);
        if (this.zzb.zzs != null) {
            this.zzb.zzs.zzb();
        }
    }
}
