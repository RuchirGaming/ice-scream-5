package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzaae extends zzzt<Void> {
    private final zzaal zza;
    private final boolean zzb;
    private final zzlp zzc;
    private final zzln zzd;
    private zzaac zze;
    private zzaab zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzaae(zzaal zzaalVar, boolean z) {
        boolean z2;
        this.zza = zzaalVar;
        if (z) {
            zzaalVar.zzs();
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzb = z2;
        this.zzc = new zzlp();
        this.zzd = new zzln();
        zzaalVar.zzr();
        this.zze = zzaac.zzj(zzaalVar.zzy());
    }

    private final Object zzC(Object obj) {
        return (this.zze.zzf == null || !obj.equals(zzaac.zzd)) ? obj : this.zze.zzf;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private final void zzD(long j) {
        zzaab zzaabVar = this.zzf;
        int iZzh = this.zze.zzh(zzaabVar.zza.zza);
        if (iZzh == -1) {
            return;
        }
        zzaac zzaacVar = this.zze;
        zzln zzlnVar = this.zzd;
        zzaacVar.zzg(iZzh, zzlnVar, false);
        long j2 = zzlnVar.zzd;
        if (j2 != C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zzaabVar.zzq(j);
    }

    @Override // com.google.android.gms.internal.ads.zzaal
    /* JADX INFO: renamed from: zzA, reason: merged with bridge method [inline-methods] */
    public final zzaab zzB(zzaaj zzaajVar, zzaek zzaekVar, long j) {
        zzaab zzaabVar = new zzaab(zzaajVar, zzaekVar, j, null);
        zzaabVar.zzs(this.zza);
        if (this.zzh) {
            zzaabVar.zzt(zzaajVar.zzc(zzC(zzaajVar.zza)));
        } else {
            this.zzf = zzaabVar;
            if (!this.zzg) {
                this.zzg = true;
                zzv(null, this.zza);
            }
        }
        return zzaabVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzt, com.google.android.gms.internal.ads.zzzm
    public final void zza(zzafp zzafpVar) {
        super.zza(zzafpVar);
        if (this.zzb) {
            return;
        }
        this.zzg = true;
        zzv(null, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzzt, com.google.android.gms.internal.ads.zzzm
    public final void zzd() {
        this.zzh = false;
        this.zzg = false;
        super.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzzt, com.google.android.gms.internal.ads.zzaal
    public final void zzt() {
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.zzzt
    protected final /* bridge */ /* synthetic */ void zzu(Void r12, zzaal zzaalVar, zzlq zzlqVar) {
        long j;
        zzaaj zzaajVarZzc;
        zzaab zzaabVar;
        if (this.zzh) {
            this.zze = this.zze.zzl(zzlqVar);
            zzaab zzaabVar2 = this.zzf;
            if (zzaabVar2 != null) {
                zzD(zzaabVar2.zzr());
            }
        } else {
            if (!zzlqVar.zzt()) {
                zzlqVar.zze(0, this.zzc, 0L);
                Object obj = this.zzc.zzb;
                zzaab zzaabVar3 = this.zzf;
                if (zzaabVar3 != null) {
                    long jZzo = zzaabVar3.zzo();
                    this.zze.zzf(this.zzf.zza.zza, this.zzd);
                    this.zze.zze(0, this.zzc, 0L);
                    if (jZzo != 0) {
                        j = jZzo;
                    } else {
                        j = 0;
                    }
                } else {
                    j = 0;
                }
                Pair<Object, Long> pairZzv = zzlqVar.zzv(this.zzc, this.zzd, 0, j);
                Object obj2 = pairZzv.first;
                long jLongValue = ((Long) pairZzv.second).longValue();
                this.zze = this.zzi ? this.zze.zzl(zzlqVar) : zzaac.zzk(zzlqVar, obj, obj2);
                zzaab zzaabVar4 = this.zzf;
                if (zzaabVar4 != null) {
                    zzD(jLongValue);
                    zzaaj zzaajVar = zzaabVar4.zza;
                    zzaajVarZzc = zzaajVar.zzc(zzC(zzaajVar.zza));
                }
                this.zzi = true;
                this.zzh = true;
                zze(this.zze);
                if (zzaajVarZzc != null) {
                    zzaabVar = this.zzf;
                    if (zzaabVar != null) {
                        throw null;
                    }
                    zzaabVar.zzt(zzaajVarZzc);
                }
            }
            this.zze = this.zzi ? this.zze.zzl(zzlqVar) : zzaac.zzk(zzlqVar, zzlp.zza, zzaac.zzd);
        }
        zzaajVarZzc = null;
        this.zzi = true;
        this.zzh = true;
        zze(this.zze);
        if (zzaajVarZzc != null) {
            zzaabVar = this.zzf;
            if (zzaabVar != null) {
                throw null;
            }
            zzaabVar.zzt(zzaajVarZzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzt
    protected final /* bridge */ /* synthetic */ zzaaj zzw(Void r2, zzaaj zzaajVar) {
        Object obj = zzaajVar.zza;
        if (this.zze.zzf != null && this.zze.zzf.equals(obj)) {
            obj = zzaac.zzd;
        }
        return zzaajVar.zzc(obj);
    }

    public final zzlq zzx() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaal
    public final zzkd zzy() {
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzaal
    public final void zzz(zzaah zzaahVar) {
        ((zzaab) zzaahVar).zzu();
        if (zzaahVar == this.zzf) {
            this.zzf = null;
        }
    }
}
