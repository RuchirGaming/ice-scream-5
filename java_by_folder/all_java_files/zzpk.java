package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzpk {
    protected final zzpe zza;
    protected final zzpj zzb;
    protected zzpg zzc;
    private final int zzd;

    protected zzpk(zzph zzphVar, zzpj zzpjVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.zzb = zzpjVar;
        this.zzd = i;
        this.zza = new zzpe(zzphVar, j, 0L, j3, j4, j5, j6);
    }

    protected static final int zzf(zzps zzpsVar, long j, zzqj zzqjVar) {
        if (j == zzpsVar.zzn()) {
            return 0;
        }
        zzqjVar.zza = j;
        return 1;
    }

    protected static final boolean zzg(zzps zzpsVar, long j) throws IOException {
        long jZzn = j - zzpsVar.zzn();
        if (jZzn < 0 || jZzn > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        ((zzpo) zzpsVar).zze((int) jZzn, false);
        return true;
    }

    public final zzqm zza() {
        return this.zza;
    }

    public final void zzb(long j) {
        zzpg zzpgVar = this.zzc;
        if (zzpgVar == null || zzpgVar.zza != j) {
            this.zzc = new zzpg(j, this.zza.zzd(j), 0L, this.zza.zzc, this.zza.zzd, this.zza.zze, this.zza.zzf);
        }
    }

    public final boolean zzc() {
        return this.zzc != null;
    }

    public final int zzd(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        while (true) {
            zzpg zzpgVar = this.zzc;
            zzafs.zzf(zzpgVar);
            long j = zzpgVar.zzf;
            long j2 = zzpgVar.zzg;
            long j3 = zzpgVar.zzh;
            if (j2 - j <= this.zzd) {
                zze(false, j);
                return zzf(zzpsVar, j, zzqjVar);
            }
            if (!zzg(zzpsVar, j3)) {
                return zzf(zzpsVar, j3, zzqjVar);
            }
            zzpsVar.zzl();
            zzpi zzpiVarZza = this.zzb.zza(zzpsVar, zzpgVar.zzb);
            int i = zzpiVarZza.zzb;
            if (i == -3) {
                zze(false, j3);
                return zzf(zzpsVar, j3, zzqjVar);
            }
            if (i == -2) {
                zzpg.zzh(zzpgVar, zzpiVarZza.zzc, zzpiVarZza.zzd);
            } else {
                if (i != -1) {
                    zzg(zzpsVar, zzpiVarZza.zzd);
                    zze(true, zzpiVarZza.zzd);
                    return zzf(zzpsVar, zzpiVarZza.zzd, zzqjVar);
                }
                zzpg.zzg(zzpgVar, zzpiVarZza.zzc, zzpiVarZza.zzd);
            }
        }
    }

    protected final void zze(boolean z, long j) {
        this.zzc = null;
        this.zzb.zzb();
    }
}
