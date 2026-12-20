package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzsj implements zzpr {
    public static final zzpx zza = zzsh.zza;
    private static final zzys zzb = zzsi.zza;
    private final zzahd zzc;
    private final zznw zzd;
    private final zzqg zze;
    private final zzqh zzf;
    private final zzqq zzg;
    private zzpu zzh;
    private zzqq zzi;
    private zzqq zzj;
    private int zzk;
    private zzxu zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private zzsl zzq;
    private boolean zzr;

    public zzsj() {
        this(0);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x023d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0246  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private final int zzb(zzps zzpsVar) throws Throwable {
        int iZze;
        int i;
        int i2;
        int i3;
        zzsl zzslVarZzj;
        zzsg zzsgVarZzd;
        long jZzb;
        if (this.zzk == 0) {
            try {
                zzh(zzpsVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzq == null) {
            zzahd zzahdVar = new zzahd(this.zzd.zzc);
            zzpo zzpoVar = (zzpo) zzpsVar;
            zzpoVar.zzh(zzahdVar.zzi(), 0, this.zzd.zzc, false);
            zznw zznwVar = this.zzd;
            if ((zznwVar.zza & 1) != 0) {
                if (zznwVar.zze != 1) {
                    i2 = 36;
                } else {
                    i2 = 21;
                }
            } else if (zznwVar.zze != 1) {
                i2 = 21;
            } else {
                i2 = 13;
            }
            if (zzahdVar.zze() >= i2 + 4) {
                zzahdVar.zzh(i2);
                int iZzv = zzahdVar.zzv();
                if (iZzv == 1483304551) {
                    i3 = iZzv;
                } else if (iZzv == 1231971951) {
                    i3 = 1231971951;
                } else if (zzahdVar.zze() >= 40) {
                    zzahdVar.zzh(36);
                    if (zzahdVar.zzv() == 1447187017) {
                        i3 = 1447187017;
                    } else {
                        i3 = 0;
                    }
                } else {
                    i3 = 0;
                }
            } else if (zzahdVar.zze() >= 40) {
                zzahdVar.zzh(36);
                if (zzahdVar.zzv() == 1447187017) {
                    i3 = 1447187017;
                } else {
                    i3 = 0;
                }
            } else {
                i3 = 0;
            }
            if (i3 == 1483304551 || i3 == 1231971951) {
                int i4 = i3;
                zzsn zzsnVarZzd = zzsn.zzd(zzpsVar.zzo(), zzpsVar.zzn(), this.zzd, zzahdVar);
                if (zzsnVarZzd != null && !this.zze.zzb()) {
                    zzpsVar.zzl();
                    zzpoVar.zzj(i2 + 141, false);
                    zzpoVar.zzh(this.zzc.zzi(), 0, 3, false);
                    this.zzc.zzh(0);
                    zzqg zzqgVar = this.zze;
                    int iZzr = this.zzc.zzr();
                    int i5 = iZzr >> 12;
                    int i6 = iZzr & 4095;
                    if (i5 > 0 || i6 > 0) {
                        zzqgVar.zza = i5;
                        zzqgVar.zzb = i6;
                    }
                }
                zzpoVar.zze(this.zzd.zzc, false);
                zzslVarZzj = (zzsnVarZzd == null || zzsnVarZzd.zza() || i4 != 1231971951) ? zzsnVarZzd : zzj(zzpsVar);
            } else if (i3 == 1447187017) {
                zzslVarZzj = zzsm.zzd(zzpsVar.zzo(), zzpsVar.zzn(), this.zzd, zzahdVar);
                zzpoVar.zze(this.zzd.zzc, false);
            } else {
                zzpsVar.zzl();
                zzslVarZzj = null;
            }
            zzxu zzxuVar = this.zzl;
            long jZzn = zzpsVar.zzn();
            if (zzxuVar == null) {
                zzsgVarZzd = null;
                break;
            }
            int iZza = zzxuVar.zza();
            int i7 = 0;
            while (true) {
                if (i7 >= iZza) {
                    zzsgVarZzd = null;
                    break;
                }
                zzxt zzxtVarZzb = zzxuVar.zzb(i7);
                if (zzxtVarZzb instanceof zzyz) {
                    zzyz zzyzVar = (zzyz) zzxtVarZzb;
                    int iZza2 = zzxuVar.zza();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= iZza2) {
                            jZzb = C.TIME_UNSET;
                            break;
                        }
                        zzxt zzxtVarZzb2 = zzxuVar.zzb(i8);
                        if (zzxtVarZzb2 instanceof zzzd) {
                            zzzd zzzdVar = (zzzd) zzxtVarZzb2;
                            if (zzzdVar.zzf.equals("TLEN")) {
                                jZzb = zzhx.zzb(Long.parseLong(zzzdVar.zzb));
                                break;
                            }
                        }
                        i8++;
                    }
                    zzsgVarZzd = zzsg.zzd(jZzn, zzyzVar, jZzb);
                    break;
                }
                i7++;
            }
            if (this.zzr) {
                zzslVarZzj = new zzsk();
            } else {
                if (zzsgVarZzd != null) {
                    zzslVarZzj = zzsgVarZzd;
                } else if (zzslVarZzj == null) {
                    zzslVarZzj = null;
                }
                if (zzslVarZzj == null) {
                    zzslVarZzj = zzj(zzpsVar);
                }
            }
            this.zzq = zzslVarZzj;
            this.zzh.zzbk(zzslVarZzj);
            zzqq zzqqVar = this.zzj;
            zzjp zzjpVar = new zzjp();
            zzjpVar.zzj(this.zzd.zzb);
            zzjpVar.zzk(4096);
            zzjpVar.zzw(this.zzd.zze);
            zzjpVar.zzx(this.zzd.zzd);
            zzjpVar.zzz(this.zze.zza);
            zzjpVar.zzA(this.zze.zzb);
            zzjpVar.zzi(this.zzl);
            zzqqVar.zza(zzjpVar.zzD());
            this.zzo = zzpsVar.zzn();
        } else if (this.zzo != 0) {
            long jZzn2 = zzpsVar.zzn();
            long j = this.zzo;
            if (jZzn2 < j) {
                ((zzpo) zzpsVar).zze((int) (j - jZzn2), false);
            }
        }
        int i9 = this.zzp;
        if (i9 == 0) {
            zzpsVar.zzl();
            if (zzi(zzpsVar)) {
                return -1;
            }
            this.zzc.zzh(0);
            int iZzv2 = this.zzc.zzv();
            if (!zzk(iZzv2, this.zzk) || zznx.zza(iZzv2) == -1) {
                ((zzpo) zzpsVar).zze(1, false);
                this.zzk = 0;
            } else {
                this.zzd.zza(iZzv2);
                if (this.zzm == C.TIME_UNSET) {
                    this.zzm = this.zzq.zze(zzpsVar.zzn());
                }
                zznw zznwVar2 = this.zzd;
                int i10 = zznwVar2.zzc;
                this.zzp = i10;
                zzsl zzslVar = this.zzq;
                if (zzslVar instanceof zzsf) {
                    zzc(this.zzn + ((long) zznwVar2.zzg));
                    throw null;
                }
                i9 = i10;
                iZze = this.zzj.zze(zzpsVar, i9, true);
                if (iZze == -1) {
                    return -1;
                }
                i = this.zzp - iZze;
                this.zzp = i;
                if (i <= 0) {
                    this.zzj.zzd(zzc(this.zzn), 1, this.zzd.zzc, 0, null);
                    this.zzn += (long) this.zzd.zzg;
                    this.zzp = 0;
                    return 0;
                }
            }
        } else {
            iZze = this.zzj.zze(zzpsVar, i9, true);
            if (iZze == -1) {
                return -1;
            }
            i = this.zzp - iZze;
            this.zzp = i;
            if (i <= 0) {
                this.zzj.zzd(zzc(this.zzn), 1, this.zzd.zzc, 0, null);
                this.zzn += (long) this.zzd.zzg;
                this.zzp = 0;
                return 0;
            }
        }
        return 0;
    }

    private final long zzc(long j) {
        return this.zzm + ((j * 1000000) / ((long) this.zzd.zzd));
    }

    private final boolean zzh(zzps zzpsVar, boolean z) throws Throwable {
        int i;
        int iZzm;
        int iZza;
        int i2 = true != z ? 131072 : 32768;
        zzpsVar.zzl();
        if (zzpsVar.zzn() == 0) {
            zzxu zzxuVarZza = this.zzf.zza(zzpsVar, null);
            this.zzl = zzxuVarZza;
            if (zzxuVarZza != null) {
                this.zze.zza(zzxuVarZza);
            }
            iZzm = (int) zzpsVar.zzm();
            if (!z) {
                ((zzpo) zzpsVar).zze(iZzm, false);
            }
            i = 0;
        } else {
            i = 0;
            iZzm = 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (zzi(zzpsVar)) {
                if (i3 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.zzc.zzh(0);
            int iZzv = this.zzc.zzv();
            if ((i == 0 || zzk(iZzv, i)) && (iZza = zznx.zza(iZzv)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    this.zzd.zza(iZzv);
                    i = iZzv;
                }
                ((zzpo) zzpsVar).zzj(iZza - 4, false);
            } else {
                int i5 = i4 + 1;
                if (i4 == i2) {
                    if (z) {
                        return false;
                    }
                    throw new zzkr("Searched too many bytes.");
                }
                if (z) {
                    zzpsVar.zzl();
                    ((zzpo) zzpsVar).zzj(iZzm + i5, false);
                } else {
                    ((zzpo) zzpsVar).zze(1, false);
                }
                i4 = i5;
                i = 0;
                i3 = 0;
            }
        }
        if (z) {
            ((zzpo) zzpsVar).zze(iZzm + i4, false);
        } else {
            zzpsVar.zzl();
        }
        this.zzk = i;
        return true;
    }

    private final boolean zzi(zzps zzpsVar) throws IOException {
        zzsl zzslVar = this.zzq;
        if (zzslVar != null) {
            long jZzf = zzslVar.zzf();
            if (jZzf != -1 && zzpsVar.zzm() > jZzf - 4) {
                return true;
            }
        }
        try {
            return !zzpsVar.zzh(this.zzc.zzi(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final zzsl zzj(zzps zzpsVar) throws IOException {
        ((zzpo) zzpsVar).zzh(this.zzc.zzi(), 0, 4, false);
        this.zzc.zzh(0);
        this.zzd.zza(this.zzc.zzv());
        return new zzse(zzpsVar.zzo(), zzpsVar.zzn(), this.zzd);
    }

    private static boolean zzk(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    public final void zza() {
        this.zzr = true;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        return zzh(zzpsVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzh = zzpuVar;
        zzqq zzqqVarZzbi = zzpuVar.zzbi(0, 1);
        this.zzi = zzqqVarZzbi;
        this.zzj = zzqqVarZzbi;
        this.zzh.zzbj();
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws Throwable {
        zzafs.zzf(this.zzi);
        int i = zzaht.zza;
        int iZzb = zzb(zzpsVar);
        if (iZzb == -1 && (this.zzq instanceof zzsf)) {
            if (this.zzq.zzc() != zzc(this.zzn)) {
                throw null;
            }
        }
        return iZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        this.zzk = 0;
        this.zzm = C.TIME_UNSET;
        this.zzn = 0L;
        this.zzp = 0;
        zzsl zzslVar = this.zzq;
        if (zzslVar instanceof zzsf) {
            throw null;
        }
    }

    public zzsj(int i) {
        this.zzc = new zzahd(10);
        this.zzd = new zznw();
        this.zze = new zzqg();
        this.zzm = C.TIME_UNSET;
        this.zzf = new zzqh();
        zzpq zzpqVar = new zzpq();
        this.zzg = zzpqVar;
        this.zzj = zzpqVar;
    }
}
