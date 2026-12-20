package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zznb {
    private final zzna zza;
    private int zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;

    public zznb(AudioTrack audioTrack) {
        if (zzaht.zza >= 19) {
            this.zza = new zzna(audioTrack);
            zze();
        } else {
            this.zza = null;
            zzh(3);
        }
    }

    private final void zzh(int i) {
        this.zzb = i;
        if (i == 0) {
            this.zze = 0L;
            this.zzf = -1L;
            this.zzc = System.nanoTime() / 1000;
            this.zzd = 10000L;
            return;
        }
        if (i == 1) {
            this.zzd = 10000L;
        } else if (i == 2 || i == 3) {
            this.zzd = 10000000L;
        } else {
            this.zzd = 500000L;
        }
    }

    public final boolean zza(long j) {
        zzna zznaVar = this.zza;
        if (zznaVar != null && j - this.zze >= this.zzd) {
            this.zze = j;
            boolean zZza = zznaVar.zza();
            int i = this.zzb;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && zZza) {
                            zze();
                            return true;
                        }
                    } else if (!zZza) {
                        zze();
                        return false;
                    }
                } else if (!zZza) {
                    zze();
                } else if (this.zza.zzc() > this.zzf) {
                    zzh(2);
                    return true;
                }
            } else {
                if (zZza) {
                    if (this.zza.zzb() < this.zzc) {
                        return false;
                    }
                    this.zzf = this.zza.zzc();
                    zzh(1);
                    return true;
                }
                if (j - this.zzc > 500000) {
                    zzh(3);
                }
            }
            return zZza;
        }
        return false;
    }

    public final void zzb() {
        zzh(4);
    }

    public final void zzc() {
        if (this.zzb == 4) {
            zze();
        }
    }

    public final boolean zzd() {
        return this.zzb == 2;
    }

    public final void zze() {
        if (this.zza != null) {
            zzh(0);
        }
    }

    public final long zzf() {
        zzna zznaVar = this.zza;
        return zznaVar != null ? zznaVar.zzb() : C.TIME_UNSET;
    }

    public final long zzg() {
        zzna zznaVar = this.zza;
        if (zznaVar != null) {
            return zznaVar.zzc();
        }
        return -1L;
    }
}
