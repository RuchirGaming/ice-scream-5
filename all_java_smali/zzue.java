package com.google.android.gms.internal.ads;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzue {
    private zzqq zzb;
    private zzpu zzc;
    private zztz zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zztx zza = new zztx();
    private zzuc zzj = new zzuc();

    protected void zza(boolean z) {
        int i;
        if (z) {
            this.zzj = new zzuc();
            this.zzf = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.zzh = i;
        this.zze = -1L;
        this.zzg = 0L;
    }

    protected abstract long zzb(zzahd zzahdVar);

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected abstract boolean zzc(zzahd zzahdVar, long j, zzuc zzucVar) throws IOException;

    final void zze(zzpu zzpuVar, zzqq zzqqVar) {
        this.zzc = zzpuVar;
        this.zzb = zzqqVar;
        zza(true);
    }

    final void zzf(long j, long j2) {
        this.zza.zza();
        if (j == 0) {
            zza(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            long jZzi = zzi(j2);
            this.zze = jZzi;
            zztz zztzVar = this.zzd;
            int i = zzaht.zza;
            zztzVar.zzb(jZzi);
            this.zzh = 2;
        }
    }

    final int zzg(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        zzafs.zzf(this.zzb);
        int i = zzaht.zza;
        int i2 = this.zzh;
        if (i2 == 0) {
            while (this.zza.zzb(zzpsVar)) {
                this.zzk = zzpsVar.zzn() - this.zzf;
                if (!zzc(this.zza.zzd(), this.zzf, this.zzj)) {
                    zzjq zzjqVar = this.zzj.zza;
                    this.zzi = zzjqVar.zzz;
                    if (!this.zzm) {
                        this.zzb.zza(zzjqVar);
                        this.zzm = true;
                    }
                    zztz zztzVar = this.zzj.zzb;
                    if (zztzVar != null) {
                        this.zzd = zztzVar;
                    } else if (zzpsVar.zzo() == -1) {
                        this.zzd = new zzud(null);
                    } else {
                        zzty zztyVarZzc = this.zza.zzc();
                        this.zzd = new zzts(this, this.zzf, zzpsVar.zzo(), zztyVarZzc.zzd + zztyVarZzc.zze, zztyVarZzc.zzb, (zztyVarZzc.zza & 4) != 0);
                    }
                    this.zzh = 2;
                    this.zza.zze();
                    return 0;
                }
                this.zzf = zzpsVar.zzn();
            }
            this.zzh = 3;
            return -1;
        }
        if (i2 == 1) {
            ((zzpo) zzpsVar).zze((int) this.zzf, false);
            this.zzh = 2;
            return 0;
        }
        if (i2 != 2) {
            return -1;
        }
        long jZza = this.zzd.zza(zzpsVar);
        if (jZza >= 0) {
            zzqjVar.zza = jZza;
            return 1;
        }
        if (jZza < -1) {
            zzj(-(jZza + 2));
        }
        if (!this.zzl) {
            zzqm zzqmVarZzc = this.zzd.zzc();
            zzafs.zzf(zzqmVarZzc);
            this.zzc.zzbk(zzqmVarZzc);
            this.zzl = true;
        }
        if (this.zzk <= 0 && !this.zza.zzb(zzpsVar)) {
            this.zzh = 3;
            return -1;
        }
        this.zzk = 0L;
        zzahd zzahdVarZzd = this.zza.zzd();
        long jZzb = zzb(zzahdVarZzd);
        if (jZzb >= 0) {
            long j = this.zzg;
            if (j + jZzb >= this.zze) {
                long jZzh = zzh(j);
                zzqo.zzb(this.zzb, zzahdVarZzd, zzahdVarZzd.zze());
                this.zzb.zzd(jZzh, 1, zzahdVarZzd.zze(), 0, null);
                this.zze = -1L;
            }
        }
        this.zzg += jZzb;
        return 0;
    }

    protected final long zzh(long j) {
        return (j * 1000000) / ((long) this.zzi);
    }

    protected final long zzi(long j) {
        return (((long) this.zzi) * j) / 1000000;
    }

    protected void zzj(long j) {
        this.zzg = j;
    }
}
