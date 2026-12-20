package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzhz {
    private final long zza;
    private final long zzb;
    private long zzc = C.TIME_UNSET;
    private long zzd = C.TIME_UNSET;
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private float zzj = 0.97f;
    private float zzi = 1.03f;
    private float zzk = 1.0f;
    private long zzl = C.TIME_UNSET;
    private long zze = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;
    private long zzm = C.TIME_UNSET;
    private long zzn = C.TIME_UNSET;

    /* synthetic */ zzhz(float f, float f2, long j, float f3, long j2, long j3, float f4, zzhy zzhyVar) {
        this.zza = j2;
        this.zzb = j3;
    }

    private final void zzf() {
        long j = this.zzc;
        if (j != C.TIME_UNSET) {
            long j2 = this.zzd;
            if (j2 != C.TIME_UNSET) {
                j = j2;
            }
            long j3 = this.zzf;
            if (j3 != C.TIME_UNSET && j < j3) {
                j = j3;
            }
            long j4 = this.zzg;
            if (j4 != C.TIME_UNSET && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.zze == j) {
            return;
        }
        this.zze = j;
        this.zzh = j;
        this.zzm = C.TIME_UNSET;
        this.zzn = C.TIME_UNSET;
        this.zzl = C.TIME_UNSET;
    }

    private static long zzg(long j, long j2, float f) {
        return (long) ((j * 0.999f) + (j2 * 9.999871E-4f));
    }

    public final void zza(zzkb zzkbVar) {
        long j = zzkbVar.zzb;
        this.zzc = zzhx.zzb(C.TIME_UNSET);
        long j2 = zzkbVar.zzc;
        this.zzf = zzhx.zzb(C.TIME_UNSET);
        long j3 = zzkbVar.zzd;
        this.zzg = zzhx.zzb(C.TIME_UNSET);
        float f = zzkbVar.zze;
        this.zzj = 0.97f;
        float f2 = zzkbVar.zzf;
        this.zzi = 1.03f;
        zzf();
    }

    public final void zzb(long j) {
        this.zzd = j;
        zzf();
    }

    public final void zzc() {
        long j = this.zzh;
        if (j == C.TIME_UNSET) {
            return;
        }
        long j2 = j + this.zzb;
        this.zzh = j2;
        long j3 = this.zzg;
        if (j3 != C.TIME_UNSET && j2 > j3) {
            this.zzh = j3;
        }
        this.zzl = C.TIME_UNSET;
    }

    public final long zze() {
        return this.zzh;
    }

    public final float zzd(long j, long j2) {
        long jZzz;
        if (this.zzc == C.TIME_UNSET) {
            return 1.0f;
        }
        long j3 = j - j2;
        long j4 = this.zzm;
        if (j4 == C.TIME_UNSET) {
            this.zzm = j3;
            this.zzn = 0L;
        } else {
            long jMax = Math.max(j3, zzg(j4, j3, 0.999f));
            this.zzm = jMax;
            this.zzn = zzg(this.zzn, Math.abs(j3 - jMax), 0.999f);
        }
        if (this.zzl != C.TIME_UNSET && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j5 = this.zzm + (this.zzn * 3);
        if (this.zzh > j5) {
            float fZzb = zzhx.zzb(1000L);
            long[] jArr = {j5, this.zze, this.zzh - (((long) ((this.zzk - 1.0f) * fZzb)) + ((long) ((this.zzi - 1.0f) * fZzb)))};
            jZzz = jArr[0];
            for (int i = 1; i < 3; i++) {
                long j6 = jArr[i];
                if (j6 > jZzz) {
                    jZzz = j6;
                }
            }
            this.zzh = jZzz;
        } else {
            jZzz = zzaht.zzz(j - ((long) (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f)), this.zzh, j5);
            this.zzh = jZzz;
            long j7 = this.zzg;
            if (j7 != C.TIME_UNSET && jZzz > j7) {
                this.zzh = j7;
                jZzz = j7;
            }
        }
        long j8 = j - jZzz;
        if (Math.abs(j8) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float fZzA = zzaht.zzA((j8 * 1.0E-7f) + 1.0f, this.zzj, this.zzi);
        this.zzk = fZzA;
        return fZzA;
    }
}
