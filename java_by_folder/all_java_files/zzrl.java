package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzrl implements zzpr {
    private zzpu zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private zzzj zzg;
    private zzps zzh;
    private zzro zzi;
    private zzti zzj;
    private final zzahd zza = new zzahd(6);
    private long zzf = -1;

    private final int zza(zzps zzpsVar) throws IOException {
        this.zza.zza(2);
        ((zzpo) zzpsVar).zzh(this.zza.zzi(), 0, 2, false);
        return this.zza.zzo();
    }

    private final void zzb() {
        zzc(new zzxt[0]);
        zzpu zzpuVar = this.zzb;
        if (zzpuVar == null) {
            throw null;
        }
        zzpuVar.zzbj();
        this.zzb.zzbk(new zzql(C.TIME_UNSET, 0L));
        this.zzc = 6;
    }

    private final void zzc(zzxt... zzxtVarArr) {
        zzpu zzpuVar = this.zzb;
        if (zzpuVar == null) {
            throw null;
        }
        zzqq zzqqVarZzbi = zzpuVar.zzbi(1024, 4);
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzi(new zzxu(zzxtVarArr));
        zzqqVarZzbi.zza(zzjpVar.zzD());
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        if (zza(zzpsVar) != 65496) {
            return false;
        }
        int iZza = zza(zzpsVar);
        this.zzd = iZza;
        if (iZza == 65504) {
            this.zza.zza(2);
            zzpo zzpoVar = (zzpo) zzpsVar;
            zzpoVar.zzh(this.zza.zzi(), 0, 2, false);
            zzpoVar.zzj(this.zza.zzo() - 2, false);
            iZza = zza(zzpsVar);
            this.zzd = iZza;
        }
        if (iZza == 65505) {
            zzpo zzpoVar2 = (zzpo) zzpsVar;
            zzpoVar2.zzj(2, false);
            this.zza.zza(6);
            zzpoVar2.zzh(this.zza.zzi(), 0, 6, false);
            if (this.zza.zzt() == 1165519206 && this.zza.zzo() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzb = zzpuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzti zztiVar = this.zzj;
            if (zztiVar == null) {
                throw null;
            }
            zztiVar.zzg(j, j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        String strZzG;
        zzrn zzrnVarZza;
        long j;
        int i = this.zzc;
        if (i == 0) {
            this.zza.zza(2);
            ((zzpo) zzpsVar).zzb(this.zza.zzi(), 0, 2, false);
            int iZzo = this.zza.zzo();
            this.zzd = iZzo;
            if (iZzo == 65498) {
                if (this.zzf != -1) {
                    this.zzc = 4;
                } else {
                    zzb();
                }
            } else if ((iZzo < 65488 || iZzo > 65497) && iZzo != 65281) {
                this.zzc = 1;
            }
            return 0;
        }
        if (i == 1) {
            this.zza.zza(2);
            ((zzpo) zzpsVar).zzb(this.zza.zzi(), 0, 2, false);
            this.zze = this.zza.zzo() - 2;
            this.zzc = 2;
            return 0;
        }
        zzzj zzzjVar = null;
        if (i == 2) {
            if (this.zzd == 65505) {
                zzahd zzahdVar = new zzahd(this.zze);
                ((zzpo) zzpsVar).zzb(zzahdVar.zzi(), 0, this.zze, false);
                if (this.zzg == null && "http://ns.adobe.com/xap/1.0/".equals(zzahdVar.zzG((char) 0)) && (strZzG = zzahdVar.zzG((char) 0)) != null) {
                    long jZzo = zzpsVar.zzo();
                    if (jZzo != -1 && (zzrnVarZza = zzrr.zza(strZzG)) != null && zzrnVarZza.zzb.size() >= 2) {
                        long j2 = -1;
                        long j3 = -1;
                        long j4 = -1;
                        long j5 = -1;
                        boolean zEquals = false;
                        for (int size = zzrnVarZza.zzb.size() - 1; size >= 0; size--) {
                            zzrm zzrmVar = zzrnVarZza.zzb.get(size);
                            zEquals |= MimeTypes.VIDEO_MP4.equals(zzrmVar.zza);
                            if (size == 0) {
                                jZzo -= zzrmVar.zzd;
                                j = 0;
                            } else {
                                j = jZzo - zzrmVar.zzc;
                            }
                            long j6 = jZzo;
                            jZzo = j;
                            if (zEquals && jZzo != j6) {
                                j5 = j6 - jZzo;
                                j4 = jZzo;
                                zEquals = false;
                            }
                            if (size == 0) {
                                j3 = j6;
                            }
                            if (size == 0) {
                                j2 = jZzo;
                            }
                        }
                        zzzjVar = (j4 == -1 || j5 == -1 || j2 == -1 || j3 == -1) ? null : new zzzj(j2, j3, zzrnVarZza.zza, j4, j5);
                    }
                    this.zzg = zzzjVar;
                    if (zzzjVar != null) {
                        this.zzf = zzzjVar.zzd;
                    }
                }
            } else {
                ((zzpo) zzpsVar).zze(this.zze, false);
            }
            this.zzc = 0;
            return 0;
        }
        if (i != 4) {
            if (i != 5) {
                if (i == 6) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            if (this.zzi == null || zzpsVar != this.zzh) {
                this.zzh = zzpsVar;
                this.zzi = new zzro(zzpsVar, this.zzf);
            }
            zzti zztiVar = this.zzj;
            if (zztiVar == null) {
                throw null;
            }
            int iZzf = zztiVar.zzf(this.zzi, zzqjVar);
            if (iZzf == 1) {
                zzqjVar.zza += this.zzf;
            }
            return iZzf;
        }
        long jZzn = zzpsVar.zzn();
        long j7 = this.zzf;
        if (jZzn != j7) {
            zzqjVar.zza = j7;
            return 1;
        }
        if (zzpsVar.zzh(this.zza.zzi(), 0, 1, true)) {
            zzpsVar.zzl();
            if (this.zzj == null) {
                this.zzj = new zzti(0);
            }
            zzro zzroVar = new zzro(zzpsVar, this.zzf);
            this.zzi = zzroVar;
            if (this.zzj.zzd(zzroVar)) {
                zzti zztiVar2 = this.zzj;
                long j8 = this.zzf;
                zzpu zzpuVar = this.zzb;
                if (zzpuVar == null) {
                    throw null;
                }
                zztiVar2.zze(new zzrq(j8, zzpuVar));
                zzxt[] zzxtVarArr = new zzxt[1];
                zzzj zzzjVar2 = this.zzg;
                if (zzzjVar2 == null) {
                    throw null;
                }
                zzxtVarArr[0] = zzzjVar2;
                zzc(zzxtVarArr);
                this.zzc = 5;
            } else {
                zzb();
            }
        } else {
            zzb();
        }
        return 0;
    }
}
