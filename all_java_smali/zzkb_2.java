package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzkb {
    public static final zzkb zza = new zzkb(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f);
    public static final zzhw<zzkb> zzg = zzka.zza;
    public final long zzb = C.TIME_UNSET;
    public final long zzc = C.TIME_UNSET;
    public final long zzd = C.TIME_UNSET;
    public final float zze = -3.4028235E38f;
    public final float zzf = -3.4028235E38f;

    public zzkb(long j, long j2, long j3, float f, float f2) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzkb)) {
            return false;
        }
        zzkb zzkbVar = (zzkb) obj;
        long j = zzkbVar.zzb;
        long j2 = zzkbVar.zzc;
        long j3 = zzkbVar.zzd;
        float f = zzkbVar.zze;
        float f2 = zzkbVar.zzf;
        return true;
    }

    public final int hashCode() {
        int i = (int) (-9223372034707292159L);
        return (((((((i * 31) + i) * 31) + i) * 31) + Float.floatToIntBits(-3.4028235E38f)) * 31) + Float.floatToIntBits(-3.4028235E38f);
    }
}
