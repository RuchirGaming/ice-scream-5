package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzrg implements zzpr {
    public static final zzpx zza = zzrf.zza;
    private zzpu zzg;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private boolean zzo;
    private zzre zzp;
    private zzrk zzq;
    private final zzahd zzb = new zzahd(4);
    private final zzahd zzc = new zzahd(9);
    private final zzahd zzd = new zzahd(11);
    private final zzahd zze = new zzahd();
    private final zzrh zzf = new zzrh();
    private int zzh = 1;

    private final zzahd zza(zzps zzpsVar) throws IOException {
        if (this.zzm > this.zze.zzj()) {
            zzahd zzahdVar = this.zze;
            int iZzj = zzahdVar.zzj();
            zzahdVar.zzb(new byte[Math.max(iZzj + iZzj, this.zzm)], 0);
        } else {
            this.zze.zzh(0);
        }
        this.zze.zzf(this.zzm);
        ((zzpo) zzpsVar).zzb(this.zze.zzi(), 0, this.zzm, false);
        return this.zze;
    }

    @RequiresNonNull({"extractorOutput"})
    private final void zzb() {
        if (this.zzo) {
            return;
        }
        this.zzg.zzbk(new zzql(C.TIME_UNSET, 0L));
        this.zzo = true;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzh(this.zzb.zzi(), 0, 3, false);
        this.zzb.zzh(0);
        if (this.zzb.zzr() != 4607062) {
            return false;
        }
        zzpoVar.zzh(this.zzb.zzi(), 0, 2, false);
        this.zzb.zzh(0);
        if ((this.zzb.zzo() & 250) != 0) {
            return false;
        }
        zzpoVar.zzh(this.zzb.zzi(), 0, 4, false);
        this.zzb.zzh(0);
        int iZzv = this.zzb.zzv();
        zzpsVar.zzl();
        zzpoVar.zzj(iZzv, false);
        zzpoVar.zzh(this.zzb.zzi(), 0, 4, false);
        this.zzb.zzh(0);
        return this.zzb.zzv() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzg = zzpuVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0009 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        long j;
        boolean zZzf;
        boolean z;
        long j2;
        zzafs.zzf(this.zzg);
        while (true) {
            int i = this.zzh;
            int i2 = 8;
            if (i != 1) {
                if (i == 2) {
                    ((zzpo) zzpsVar).zze(this.zzk, false);
                    this.zzk = 0;
                    this.zzh = 3;
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (this.zzi) {
                        j = this.zzj + this.zzn;
                    } else {
                        j = this.zzf.zzc() == C.TIME_UNSET ? 0L : this.zzn;
                    }
                    int i3 = this.zzl;
                    if (i3 == 8) {
                        if (this.zzp != null) {
                            zzb();
                            zZzf = this.zzp.zzf(zza(zzpsVar), j);
                        }
                        z = true;
                        if (!this.zzi && zZzf) {
                            this.zzi = true;
                            if (this.zzf.zzc() == C.TIME_UNSET) {
                                j2 = -this.zzn;
                            } else {
                                j2 = 0;
                            }
                            this.zzj = j2;
                        }
                        this.zzk = 4;
                        this.zzh = 2;
                        if (z) {
                            return 0;
                        }
                    } else {
                        i2 = i3;
                    }
                    if (i2 == 9) {
                        if (this.zzq != null) {
                            zzb();
                            zZzf = this.zzq.zzf(zza(zzpsVar), j);
                            z = true;
                        } else {
                            ((zzpo) zzpsVar).zze(this.zzm, false);
                            zZzf = false;
                            z = false;
                        }
                    } else if (i2 != 18 || this.zzo) {
                        ((zzpo) zzpsVar).zze(this.zzm, false);
                        zZzf = false;
                        z = false;
                    } else {
                        zZzf = this.zzf.zzf(zza(zzpsVar), j);
                        long jZzc = this.zzf.zzc();
                        if (jZzc != C.TIME_UNSET) {
                            this.zzg.zzbk(new zzqi(this.zzf.zze(), this.zzf.zzd(), jZzc));
                            this.zzo = true;
                        }
                        z = true;
                    }
                    if (!this.zzi) {
                        this.zzi = true;
                        if (this.zzf.zzc() == C.TIME_UNSET) {
                            j2 = -this.zzn;
                        } else {
                            j2 = 0;
                        }
                        this.zzj = j2;
                    }
                    this.zzk = 4;
                    this.zzh = 2;
                    if (z) {
                        return 0;
                    }
                } else {
                    if (!zzpsVar.zzb(this.zzd.zzi(), 0, 11, true)) {
                        return -1;
                    }
                    this.zzd.zzh(0);
                    this.zzl = this.zzd.zzn();
                    this.zzm = this.zzd.zzr();
                    this.zzn = this.zzd.zzr();
                    this.zzn = (((long) (this.zzd.zzn() << 24)) | this.zzn) * 1000;
                    this.zzd.zzk(3);
                    this.zzh = 4;
                }
            } else {
                if (!zzpsVar.zzb(this.zzc.zzi(), 0, 9, true)) {
                    return -1;
                }
                this.zzc.zzh(0);
                this.zzc.zzk(4);
                int iZzn = this.zzc.zzn();
                int i4 = iZzn & 1;
                if ((iZzn & 4) != 0 && this.zzp == null) {
                    this.zzp = new zzre(this.zzg.zzbi(8, 1));
                }
                if (i4 != 0 && this.zzq == null) {
                    this.zzq = new zzrk(this.zzg.zzbi(9, 2));
                }
                this.zzg.zzbj();
                this.zzk = this.zzc.zzv() - 5;
                this.zzh = 2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        if (j == 0) {
            this.zzh = 1;
            this.zzi = false;
        } else {
            this.zzh = 3;
        }
        this.zzk = 0;
    }
}
