package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzzp implements zzaah, zzaag {
    public final zzaah zza;
    final long zzb;
    private zzaag zzc;
    private zzzo[] zzd = new zzzo[0];
    private long zze = 0;

    public zzzp(zzaah zzaahVar, boolean z, long j, long j2) {
        this.zza = zzaahVar;
        this.zzb = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zza(zzaag zzaagVar, long j) {
        this.zzc = zzaagVar;
        this.zza.zza(this, j);
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zzb() throws IOException {
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final zzach zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final void zzd(long j, boolean z) {
        this.zza.zzd(j, false);
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final void zze(long j) {
        this.zza.zze(j);
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzf() {
        if (zzo()) {
            long j = this.zze;
            this.zze = C.TIME_UNSET;
            long jZzf = zzf();
            return jZzf != C.TIME_UNSET ? jZzf : j;
        }
        long jZzf2 = this.zza.zzf();
        if (jZzf2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        zzafs.zzd(jZzf2 >= 0);
        long j2 = this.zzb;
        zzafs.zzd(j2 == Long.MIN_VALUE || jZzf2 <= j2);
        return jZzf2;
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final long zzg() {
        long jZzg = this.zza.zzg();
        if (jZzg != Long.MIN_VALUE) {
            long j = this.zzb;
            if (j == Long.MIN_VALUE || jZzg < j) {
                return jZzg;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzh(long j) {
        this.zze = C.TIME_UNSET;
        boolean z = false;
        for (zzzo zzzoVar : this.zzd) {
            if (zzzoVar != null) {
                zzzoVar.zza();
            }
        }
        long jZzh = this.zza.zzh(j);
        if (jZzh == j) {
            z = true;
        } else if (jZzh >= 0) {
            long j2 = this.zzb;
            if (j2 == Long.MIN_VALUE || jZzh <= j2) {
                z = true;
            }
        }
        zzafs.zzd(z);
        return jZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzi(long j, zzlj zzljVar) {
        if (j == 0) {
            return 0L;
        }
        long jZzz = zzaht.zzz(zzljVar.zzf, 0L, j);
        long j2 = zzljVar.zzg;
        long j3 = this.zzb;
        long jZzz2 = zzaht.zzz(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (jZzz != zzljVar.zzf || jZzz2 != zzljVar.zzg) {
            zzljVar = new zzlj(jZzz, jZzz2);
        }
        return this.zza.zzi(j, zzljVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaag
    public final void zzj(zzaah zzaahVar) {
        zzaag zzaagVar = this.zzc;
        if (zzaagVar == null) {
            throw null;
        }
        zzaagVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final long zzk() {
        long jZzk = this.zza.zzk();
        if (jZzk != Long.MIN_VALUE) {
            long j = this.zzb;
            if (j == Long.MIN_VALUE || jZzk < j) {
                return jZzk;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final boolean zzl(long j) {
        return this.zza.zzl(j);
    }

    @Override // com.google.android.gms.internal.ads.zzaby
    public final /* bridge */ /* synthetic */ void zzm(zzabz zzabzVar) {
        zzaag zzaagVar = this.zzc;
        if (zzaagVar == null) {
            throw null;
        }
        zzaagVar.zzm(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaah, com.google.android.gms.internal.ads.zzabz
    public final boolean zzn() {
        return this.zza.zzn();
    }

    final boolean zzo() {
        return this.zze != C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    @Override // com.google.android.gms.internal.ads.zzaah
    public final long zzp(zzacs[] zzacsVarArr, boolean[] zArr, zzabx[] zzabxVarArr, boolean[] zArr2, long j) {
        int length = zzabxVarArr.length;
        this.zzd = new zzzo[length];
        zzabx[] zzabxVarArr2 = new zzabx[length];
        int i = 0;
        while (true) {
            zzabx zzabxVar = null;
            if (i >= zzabxVarArr.length) {
                break;
            }
            zzzo[] zzzoVarArr = this.zzd;
            zzzo zzzoVar = (zzzo) zzabxVarArr[i];
            zzzoVarArr[i] = zzzoVar;
            if (zzzoVar != null) {
                zzabxVar = zzzoVar.zza;
            }
            zzabxVarArr2[i] = zzabxVar;
            i++;
        }
        long jZzp = this.zza.zzp(zzacsVarArr, zArr, zzabxVarArr2, zArr2, j);
        this.zze = C.TIME_UNSET;
        boolean z = true;
        if (jZzp != j) {
            if (jZzp >= 0) {
                long j2 = this.zzb;
                if (j2 != Long.MIN_VALUE && jZzp > j2) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        zzafs.zzd(z);
        for (int i2 = 0; i2 < zzabxVarArr.length; i2++) {
            zzabx zzabxVar2 = zzabxVarArr2[i2];
            if (zzabxVar2 == null) {
                this.zzd[i2] = null;
            } else {
                zzzo[] zzzoVarArr2 = this.zzd;
                zzzo zzzoVar2 = zzzoVarArr2[i2];
                if (zzzoVar2 == null || zzzoVar2.zza != zzabxVar2) {
                    zzzoVarArr2[i2] = new zzzo(this, zzabxVar2);
                }
            }
            zzabxVarArr[i2] = this.zzd[i2];
        }
        return jZzp;
    }
}
