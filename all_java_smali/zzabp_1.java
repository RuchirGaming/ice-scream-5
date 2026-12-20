package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzabp {
    public final long zza;
    public final long zzb;
    public boolean zzc;
    public zzadr zzd;
    public zzabp zze;

    public zzabp(long j, int i) {
        this.zza = j;
        this.zzb = j + PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
    }

    public final int zza(long j) {
        long j2 = this.zza;
        int i = this.zzd.zzb;
        return (int) (j - j2);
    }

    public final zzabp zzb() {
        this.zzd = null;
        zzabp zzabpVar = this.zze;
        this.zze = null;
        return zzabpVar;
    }
}
