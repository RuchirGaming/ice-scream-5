package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzni {
    public final zzjq zza;
    public final int zzb;
    public final int zzc = 0;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final zzmh[] zzi;

    public zzni(zzjq zzjqVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, zzmh[] zzmhVarArr) {
        this.zza = zzjqVar;
        this.zzb = i;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzi = zzmhVarArr;
        int minBufferSize = AudioTrack.getMinBufferSize(i4, i5, i6);
        zzafs.zzd(minBufferSize != -2);
        this.zzh = zzaht.zzy(minBufferSize * 4, ((int) zzb(250000L)) * this.zzd, Math.max(minBufferSize, ((int) zzb(750000L)) * this.zzd));
    }

    private static AudioAttributes zzd(zzmd zzmdVar, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : zzmdVar.zza();
    }

    public final long zza(long j) {
        return (j * 1000000) / ((long) this.zze);
    }

    public final long zzb(long j) {
        return (j * ((long) this.zze)) / 1000000;
    }

    public final AudioTrack zzc(boolean z, zzmd zzmdVar, int i) throws zzmv {
        AudioTrack audioTrack;
        try {
            if (zzaht.zza >= 29) {
                audioTrack = new AudioTrack.Builder().setAudioAttributes(zzd(zzmdVar, z)).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.zze).setChannelMask(this.zzf).setEncoding(this.zzg).build()).setTransferMode(1).setBufferSizeInBytes(this.zzh).setSessionId(i).setOffloadedPlayback(false).build();
            } else if (zzaht.zza >= 21) {
                audioTrack = new AudioTrack(zzd(zzmdVar, z), new AudioFormat.Builder().setSampleRate(this.zze).setChannelMask(this.zzf).setEncoding(this.zzg).build(), this.zzh, 1, i);
            } else {
                int i2 = zzmdVar.zzb;
                audioTrack = i == 0 ? new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1) : new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1, i);
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new zzmv(state, this.zze, this.zzf, this.zzh, this.zza, false, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new zzmv(0, this.zze, this.zzf, this.zzh, this.zza, false, e);
        }
    }
}
