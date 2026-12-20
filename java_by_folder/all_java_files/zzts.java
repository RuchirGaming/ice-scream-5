package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzts implements zztz {
    private final zzty zza;
    private final long zzb;
    private final long zzc;
    private final zzue zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzts(zzue zzueVar, long j, long j2, long j3, long j4, boolean z) {
        zzafs.zza(j >= 0 && j2 > j);
        this.zzd = zzueVar;
        this.zzb = j;
        this.zzc = j2;
        if (j3 == j2 - j || z) {
            this.zzf = j4;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzty();
    }

    @Override // com.google.android.gms.internal.ads.zztz
    public final void zzb(long j) {
        this.zzh = zzaht.zzz(j, 0L, this.zzf - 1);
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zztz
    public final /* bridge */ /* synthetic */ zzqm zzc() {
        zztq zztqVar = null;
        if (this.zzf != 0) {
            return new zztr(this, zztqVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // com.google.android.gms.internal.ads.zztz
    public final long zza(zzps zzpsVar) throws IOException {
        long j;
        long jZzz;
        int i = this.zze;
        if (i == 0) {
            long jZzn = zzpsVar.zzn();
            this.zzg = jZzn;
            this.zze = 1;
            long j2 = this.zzc - 65307;
            if (j2 > jZzn) {
                return j2;
            }
        } else if (i != 1) {
            if (i == 2) {
                if (this.zzi == this.zzj) {
                    j = -1;
                    jZzz = -1;
                } else {
                    long jZzn2 = zzpsVar.zzn();
                    if (this.zza.zzb(zzpsVar, this.zzj)) {
                        this.zza.zzc(zzpsVar, false);
                        zzpsVar.zzl();
                        long j3 = this.zzh;
                        zzty zztyVar = this.zza;
                        long j4 = zztyVar.zzb;
                        long j5 = j3 - j4;
                        int i2 = zztyVar.zzd + zztyVar.zze;
                        if (j5 < 0 || j5 >= 72000) {
                            if (j5 < 0) {
                                this.zzj = jZzn2;
                                this.zzl = j4;
                            } else {
                                this.zzi = zzpsVar.zzn() + ((long) i2);
                                this.zzk = this.zza.zzb;
                            }
                            long j6 = this.zzj;
                            long j7 = this.zzi;
                            if (j6 - j7 < 100000) {
                                this.zzj = j7;
                                j = -1;
                                jZzz = j7;
                            } else {
                                long j8 = i2;
                                long j9 = j5 <= 0 ? 2L : 1L;
                                long jZzn3 = zzpsVar.zzn();
                                long j10 = this.zzj;
                                long j11 = this.zzi;
                                long j12 = (jZzn3 - (j8 * j9)) + ((j5 * (j10 - j11)) / (this.zzl - this.zzk));
                                j = -1;
                                jZzz = zzaht.zzz(j12, j11, j10 - 1);
                            }
                        } else {
                            j = -1;
                            jZzz = -1;
                        }
                    } else {
                        jZzz = this.zzi;
                        if (jZzz == jZzn2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j = -1;
                    }
                }
                if (jZzz != j) {
                    return jZzz;
                }
                this.zze = 3;
            } else {
                if (i != 3) {
                    return -1L;
                }
                j = -1;
            }
            while (true) {
                this.zza.zzb(zzpsVar, j);
                this.zza.zzc(zzpsVar, false);
                zzty zztyVar2 = this.zza;
                if (zztyVar2.zzb > this.zzh) {
                    zzpsVar.zzl();
                    this.zze = 4;
                    return -(this.zzk + 2);
                }
                ((zzpo) zzpsVar).zze(zztyVar2.zzd + zztyVar2.zze, false);
                this.zzi = zzpsVar.zzn();
                this.zzk = this.zza.zzb;
                j = -1;
            }
        }
        this.zza.zza();
        if (!this.zza.zzb(zzpsVar, -1L)) {
            throw new EOFException();
        }
        do {
            this.zza.zzc(zzpsVar, false);
            zzty zztyVar3 = this.zza;
            ((zzpo) zzpsVar).zze(zztyVar3.zzd + zztyVar3.zze, false);
            zzty zztyVar4 = this.zza;
            if ((zztyVar4.zza & 4) == 4 || !zztyVar4.zzb(zzpsVar, -1L)) {
                break;
            }
        } while (zzpsVar.zzn() < this.zzc);
        this.zzf = this.zza.zzb;
        this.zze = 4;
        return this.zzg;
    }
}
