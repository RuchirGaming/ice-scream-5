package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzrb extends zzpk {
    public zzrb(zzqe zzqeVar, int i, long j, long j2) {
        long j3;
        zzph zzphVarZzb = zzqy.zzb(zzqeVar);
        zzra zzraVar = new zzra(zzqeVar, i, null);
        long jZza = zzqeVar.zza();
        long j4 = zzqeVar.zzj;
        int i2 = zzqeVar.zzd;
        if (i2 > 0) {
            j3 = ((((long) i2) + ((long) zzqeVar.zzc)) / 2) + 1;
        } else {
            int i3 = zzqeVar.zza;
            int i4 = zzqeVar.zzb;
            long j5 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            if (i3 == i4 && i3 > 0) {
                j5 = i3;
            }
            j3 = (((j5 * ((long) zzqeVar.zzg)) * ((long) zzqeVar.zzh)) / 8) + 64;
        }
        super(zzphVarZzb, zzraVar, jZza, 0L, j4, j, j2, j3, Math.max(6, zzqeVar.zzc));
    }
}
