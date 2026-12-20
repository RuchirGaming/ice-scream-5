package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzpi {
    public static final zzpi zza = new zzpi(-3, C.TIME_UNSET, -1);
    private final int zzb;
    private final long zzc;
    private final long zzd;

    private zzpi(int i, long j, long j2) {
        this.zzb = i;
        this.zzc = j;
        this.zzd = j2;
    }

    public static zzpi zza(long j, long j2) {
        return new zzpi(-1, j, j2);
    }

    public static zzpi zzb(long j, long j2) {
        return new zzpi(-2, j, j2);
    }

    public static zzpi zzc(long j) {
        return new zzpi(0, C.TIME_UNSET, j);
    }
}
