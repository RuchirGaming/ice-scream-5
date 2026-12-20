package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzno extends AudioTrack.StreamEventCallback {
    final /* synthetic */ zznq zza;
    final /* synthetic */ zznp zzb;

    zzno(zznp zznpVar, zznq zznqVar) {
        this.zzb = zznpVar;
        this.zza = zznqVar;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i) {
        zzafs.zzd(audioTrack == this.zzb.zza.zzn);
        if (this.zzb.zza.zzk == null || !this.zzb.zza.zzK) {
            return;
        }
        this.zzb.zza.zzk.zza();
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(AudioTrack audioTrack) {
        zzafs.zzd(audioTrack == this.zzb.zza.zzn);
        if (this.zzb.zza.zzk == null || !this.zzb.zza.zzK) {
            return;
        }
        this.zzb.zza.zzk.zza();
    }
}
