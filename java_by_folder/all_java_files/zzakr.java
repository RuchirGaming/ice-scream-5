package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzakr extends Thread {
    final /* synthetic */ AudioTrack zza;
    final /* synthetic */ zzakz zzb;

    zzakr(zzakz zzakzVar, AudioTrack audioTrack) {
        this.zzb = zzakzVar;
        this.zza = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            this.zza.flush();
            this.zza.release();
        } finally {
            this.zzb.zze.open();
        }
    }
}
