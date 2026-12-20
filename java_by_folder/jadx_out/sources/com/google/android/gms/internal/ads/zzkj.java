package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzkj {
    private final zzln zza = new zzln();
    private final zzlp zzb = new zzlp();
    private final Handler zzc;
    private long zzd;
    private int zze;
    private boolean zzf;
    private zzkh zzg;
    private zzkh zzh;
    private zzkh zzi;
    private int zzj;
    private Object zzk;
    private long zzl;

    public zzkj(zzlr zzlrVar, Handler handler) {
        this.zzc = handler;
    }

    private static zzaaj zzr(zzlq zzlqVar, Object obj, long j, long j2, zzln zzlnVar) {
        zzlqVar.zzf(obj, zzlnVar);
        int iZzd = zzlnVar.zzd(j);
        return iZzd == -1 ? new zzaaj(obj, j2, zzlnVar.zze(j)) : new zzaaj(obj, iZzd, zzlnVar.zzc(iZzd), j2);
    }

    private final boolean zzs(zzlq zzlqVar) {
        zzkh zzkhVarZzo = this.zzg;
        if (zzkhVarZzo == null) {
            return true;
        }
        int iZzh = zzlqVar.zzh(zzkhVarZzo.zzb);
        while (true) {
            iZzh = zzlqVar.zzu(iZzh, this.zza, this.zzb, this.zze, this.zzf);
            while (zzkhVarZzo.zzo() != null && !zzkhVarZzo.zzf.zzf) {
                zzkhVarZzo = zzkhVarZzo.zzo();
            }
            zzkh zzkhVarZzo2 = zzkhVarZzo.zzo();
            if (iZzh == -1 || zzkhVarZzo2 == null || zzlqVar.zzh(zzkhVarZzo2.zzb) != iZzh) {
                break;
            }
            zzkhVarZzo = zzkhVarZzo2;
        }
        boolean zZzl = zzl(zzkhVarZzo);
        zzkhVarZzo.zzf = zzo(zzlqVar, zzkhVarZzo.zzf);
        return !zZzl;
    }

    private final zzki zzt(zzlq zzlqVar, zzkh zzkhVar, long j) {
        long j2;
        long j3;
        zzki zzkiVar = zzkhVar.zzf;
        long jZza = (zzkhVar.zza() + zzkiVar.zze) - j;
        if (!zzkiVar.zzf) {
            zzaaj zzaajVar = zzkiVar.zza;
            zzlqVar.zzf(zzaajVar.zza, this.zza);
            if (zzaajVar.zzb()) {
                this.zza.zzf(zzaajVar.zzb);
                return null;
            }
            int iZzd = this.zza.zzd(zzkiVar.zzd);
            if (iZzd != -1) {
                return zzv(zzlqVar, zzaajVar.zza, iZzd, this.zza.zzc(iZzd), zzkiVar.zze, zzaajVar.zzd);
            }
            Object obj = zzaajVar.zza;
            long j4 = zzkiVar.zze;
            return zzw(zzlqVar, obj, j4, j4, zzaajVar.zzd);
        }
        int iZzu = zzlqVar.zzu(zzlqVar.zzh(zzkiVar.zza.zza), this.zza, this.zzb, this.zze, this.zzf);
        if (iZzu == -1) {
            return null;
        }
        int i = zzlqVar.zzg(iZzu, this.zza, true).zzc;
        Object obj2 = this.zza.zzb;
        long j5 = zzkiVar.zza.zzd;
        if (zzlqVar.zze(i, this.zzb, 0L).zzo == iZzu) {
            Pair<Object, Long> pairZzw = zzlqVar.zzw(this.zzb, this.zza, i, C.TIME_UNSET, Math.max(0L, jZza));
            if (pairZzw == null) {
                return null;
            }
            obj2 = pairZzw.first;
            long jLongValue = ((Long) pairZzw.second).longValue();
            zzkh zzkhVarZzo = zzkhVar.zzo();
            if (zzkhVarZzo == null || !zzkhVarZzo.zzb.equals(obj2)) {
                j5 = this.zzd;
                this.zzd = 1 + j5;
            } else {
                j5 = zzkhVarZzo.zzf.zza.zzd;
            }
            j3 = jLongValue;
            j2 = -9223372036854775807L;
        } else {
            j2 = 0;
            j3 = 0;
        }
        return zzu(zzlqVar, zzr(zzlqVar, obj2, j3, j5, this.zza), j2, j3);
    }

    private final zzki zzu(zzlq zzlqVar, zzaaj zzaajVar, long j, long j2) {
        zzlqVar.zzf(zzaajVar.zza, this.zza);
        return zzaajVar.zzb() ? zzv(zzlqVar, zzaajVar.zza, zzaajVar.zzb, zzaajVar.zzc, j, zzaajVar.zzd) : zzw(zzlqVar, zzaajVar.zza, j2, j, zzaajVar.zzd);
    }

    private final zzki zzv(zzlq zzlqVar, Object obj, int i, int i2, long j, long j2) {
        zzaaj zzaajVar = new zzaaj(obj, i, i2, j2);
        zzlqVar.zzf(zzaajVar.zza, this.zza).zzg(zzaajVar.zzb, zzaajVar.zzc);
        if (i2 == this.zza.zzc(i)) {
            this.zza.zzh();
        }
        return new zzki(zzaajVar, 0L, j, C.TIME_UNSET, C.TIME_UNSET, false, false, false);
    }

    private final zzki zzw(zzlq zzlqVar, Object obj, long j, long j2, long j3) {
        long jMax = j;
        zzlqVar.zzf(obj, this.zza);
        int iZze = this.zza.zze(jMax);
        zzaaj zzaajVar = new zzaaj(obj, j3, iZze);
        boolean zZzz = zzz(zzaajVar);
        boolean zZzx = zzx(zzlqVar, zzaajVar);
        boolean zZzy = zzy(zzlqVar, zzaajVar, zZzz);
        long jZzb = iZze != -1 ? this.zza.zzb(iZze) : -9223372036854775807L;
        long j4 = (jZzb == C.TIME_UNSET || jZzb == Long.MIN_VALUE) ? this.zza.zzd : jZzb;
        if (j4 != C.TIME_UNSET && jMax >= j4) {
            jMax = Math.max(0L, (-1) + j4);
        }
        return new zzki(zzaajVar, jMax, j2, jZzb, j4, zZzz, zZzx, zZzy);
    }

    private final boolean zzx(zzlq zzlqVar, zzaaj zzaajVar) {
        if (zzz(zzaajVar)) {
            return zzlqVar.zze(zzlqVar.zzf(zzaajVar.zza, this.zza).zzc, this.zzb, 0L).zzp == zzlqVar.zzh(zzaajVar.zza);
        }
        return false;
    }

    private final boolean zzy(zzlq zzlqVar, zzaaj zzaajVar, boolean z) {
        int iZzh = zzlqVar.zzh(zzaajVar.zza);
        return !zzlqVar.zze(zzlqVar.zzg(iZzh, this.zza, false).zzc, this.zzb, 0L).zzi && zzlqVar.zzu(iZzh, this.zza, this.zzb, this.zze, this.zzf) == -1 && z;
    }

    private static final boolean zzz(zzaaj zzaajVar) {
        return !zzaajVar.zzb() && zzaajVar.zze == -1;
    }

    public final boolean zza(zzlq zzlqVar, int i) {
        this.zze = i;
        return zzs(zzlqVar);
    }

    public final boolean zzb(zzlq zzlqVar, boolean z) {
        this.zzf = z;
        return zzs(zzlqVar);
    }

    public final boolean zzc(zzaah zzaahVar) {
        zzkh zzkhVar = this.zzi;
        return zzkhVar != null && zzkhVar.zza == zzaahVar;
    }

    public final void zzd(long j) {
        zzkh zzkhVar = this.zzi;
        if (zzkhVar != null) {
            zzkhVar.zzh(j);
        }
    }

    public final boolean zze() {
        zzkh zzkhVar = this.zzi;
        if (zzkhVar != null) {
            return !zzkhVar.zzf.zzh && zzkhVar.zzd() && this.zzi.zzf.zze != C.TIME_UNSET && this.zzj < 100;
        }
        return true;
    }

    public final zzki zzf(long j, zzks zzksVar) {
        zzkh zzkhVar = this.zzi;
        return zzkhVar == null ? zzu(zzksVar.zza, zzksVar.zzb, zzksVar.zzc, zzksVar.zzs) : zzt(zzksVar.zza, zzkhVar, j);
    }

    public final zzkh zzg() {
        return this.zzi;
    }

    public final zzkh zzh() {
        return this.zzg;
    }

    public final zzkh zzi() {
        return this.zzh;
    }

    public final zzkh zzj() {
        zzkh zzkhVar = this.zzh;
        boolean z = false;
        if (zzkhVar != null && zzkhVar.zzo() != null) {
            z = true;
        }
        zzafs.zzd(z);
        zzkh zzkhVarZzo = this.zzh.zzo();
        this.zzh = zzkhVarZzo;
        return zzkhVarZzo;
    }

    public final zzkh zzk() {
        zzkh zzkhVar = this.zzg;
        if (zzkhVar == null) {
            return null;
        }
        if (zzkhVar == this.zzh) {
            this.zzh = zzkhVar.zzo();
        }
        this.zzg.zzm();
        int i = this.zzj - 1;
        this.zzj = i;
        if (i == 0) {
            this.zzi = null;
            zzkh zzkhVar2 = this.zzg;
            this.zzk = zzkhVar2.zzb;
            this.zzl = zzkhVar2.zzf.zza.zzd;
        }
        zzkh zzkhVarZzo = this.zzg.zzo();
        this.zzg = zzkhVarZzo;
        return zzkhVarZzo;
    }

    public final boolean zzl(zzkh zzkhVar) {
        boolean z = false;
        zzafs.zzd(zzkhVar != null);
        if (zzkhVar.equals(this.zzi)) {
            return false;
        }
        this.zzi = zzkhVar;
        while (zzkhVar.zzo() != null) {
            zzkhVar = zzkhVar.zzo();
            if (zzkhVar == this.zzh) {
                this.zzh = this.zzg;
                z = true;
            }
            zzkhVar.zzm();
            this.zzj--;
        }
        this.zzi.zzn(null);
        return z;
    }

    public final void zzm() {
        if (this.zzj == 0) {
            return;
        }
        zzkh zzkhVarZzo = this.zzg;
        zzafs.zzf(zzkhVarZzo);
        this.zzk = zzkhVarZzo.zzb;
        this.zzl = zzkhVarZzo.zzf.zza.zzd;
        while (zzkhVarZzo != null) {
            zzkhVarZzo.zzm();
            zzkhVarZzo = zzkhVarZzo.zzo();
        }
        this.zzg = null;
        this.zzi = null;
        this.zzh = null;
        this.zzj = 0;
    }

    public final boolean zzn(zzlq zzlqVar, long j, long j2) {
        zzki zzkiVarZzo;
        zzkh zzkhVarZzo = this.zzg;
        zzkh zzkhVar = null;
        while (zzkhVarZzo != null) {
            zzki zzkiVar = zzkhVarZzo.zzf;
            if (zzkhVar == null) {
                zzkiVarZzo = zzo(zzlqVar, zzkiVar);
            } else {
                zzki zzkiVarZzt = zzt(zzlqVar, zzkhVar, j);
                if (zzkiVarZzt == null) {
                    return !zzl(zzkhVar);
                }
                if (zzkiVar.zzb != zzkiVarZzt.zzb || !zzkiVar.zza.equals(zzkiVarZzt.zza)) {
                    return !zzl(zzkhVar);
                }
                zzkiVarZzo = zzkiVarZzt;
            }
            zzkhVarZzo.zzf = zzkiVarZzo.zzb(zzkiVar.zzc);
            long j3 = zzkiVar.zze;
            long j4 = zzkiVarZzo.zze;
            if (j3 != C.TIME_UNSET && j3 != j4) {
                return (zzl(zzkhVarZzo) || (zzkhVarZzo == this.zzh && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > C.TIME_UNSET ? 1 : (j4 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : zzkhVarZzo.zza() + j4) ? 1 : (j2 == ((j4 > C.TIME_UNSET ? 1 : (j4 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : zzkhVarZzo.zza() + j4) ? 0 : -1)) >= 0))) ? false : true;
            }
            zzkhVar = zzkhVarZzo;
            zzkhVarZzo = zzkhVarZzo.zzo();
        }
        return true;
    }

    public final zzki zzo(zzlq zzlqVar, zzki zzkiVar) {
        long j;
        zzaaj zzaajVar = zzkiVar.zza;
        boolean zZzz = zzz(zzaajVar);
        boolean zZzx = zzx(zzlqVar, zzaajVar);
        boolean zZzy = zzy(zzlqVar, zzaajVar, zZzz);
        zzlqVar.zzf(zzkiVar.zza.zza, this.zza);
        boolean zZzb = zzaajVar.zzb();
        long j2 = C.TIME_UNSET;
        if (!zZzb) {
            long j3 = zzkiVar.zzd;
            if (j3 == C.TIME_UNSET || j3 == Long.MIN_VALUE) {
                j2 = this.zza.zzd;
            } else {
                j = j3;
            }
            return new zzki(zzaajVar, zzkiVar.zzb, zzkiVar.zzc, zzkiVar.zzd, j, zZzz, zZzx, zZzy);
        }
        this.zza.zzg(zzaajVar.zzb, zzaajVar.zzc);
        j = j2;
        return new zzki(zzaajVar, zzkiVar.zzb, zzkiVar.zzc, zzkiVar.zzd, j, zZzz, zZzx, zZzy);
    }

    public final zzaaj zzp(zzlq zzlqVar, Object obj, long j) {
        long j2;
        int iZzh;
        int i = zzlqVar.zzf(obj, this.zza).zzc;
        Object obj2 = this.zzk;
        if (obj2 == null || (iZzh = zzlqVar.zzh(obj2)) == -1 || zzlqVar.zzg(iZzh, this.zza, false).zzc != i) {
            for (zzkh zzkhVarZzo = this.zzg; zzkhVarZzo != null; zzkhVarZzo = zzkhVarZzo.zzo()) {
                if (zzkhVarZzo.zzb.equals(obj)) {
                    j2 = zzkhVarZzo.zzf.zza.zzd;
                }
            }
            for (zzkh zzkhVarZzo2 = this.zzg; zzkhVarZzo2 != null; zzkhVarZzo2 = zzkhVarZzo2.zzo()) {
                int iZzh2 = zzlqVar.zzh(zzkhVarZzo2.zzb);
                if (iZzh2 != -1 && zzlqVar.zzg(iZzh2, this.zza, false).zzc == i) {
                    j2 = zzkhVarZzo2.zzf.zza.zzd;
                }
            }
            j2 = this.zzd;
            this.zzd = 1 + j2;
            if (this.zzg == null) {
                this.zzk = obj;
                this.zzl = j2;
            }
        } else {
            j2 = this.zzl;
        }
        return zzr(zzlqVar, obj, j, j2, this.zza);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public final zzkh zzq(zzlh[] zzlhVarArr, zzadp zzadpVar, zzaek zzaekVar, zzkq zzkqVar, zzki zzkiVar, zzadq zzadqVar) {
        long jZza;
        zzkh zzkhVar = this.zzi;
        if (zzkhVar != null) {
            jZza = (zzkhVar.zza() + this.zzi.zzf.zze) - zzkiVar.zzb;
        } else if (zzkiVar.zza.zzb()) {
            long j = zzkiVar.zzc;
            if (j != C.TIME_UNSET) {
                jZza = j;
            } else {
                jZza = 0;
            }
        } else {
            jZza = 0;
        }
        zzkh zzkhVar2 = new zzkh(zzlhVarArr, jZza, zzadpVar, zzaekVar, zzkqVar, zzkiVar, zzadqVar, null);
        zzkh zzkhVar3 = this.zzi;
        if (zzkhVar3 != null) {
            zzkhVar3.zzn(zzkhVar2);
        } else {
            this.zzg = zzkhVar2;
            this.zzh = zzkhVar2;
        }
        this.zzk = null;
        this.zzi = zzkhVar2;
        this.zzj++;
        return zzkhVar2;
    }
}
