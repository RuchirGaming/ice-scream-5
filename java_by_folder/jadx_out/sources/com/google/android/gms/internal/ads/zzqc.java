package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqc implements zzqm {
    private final zzqe zza;
    private final long zzb;

    public zzqc(zzqe zzqeVar, long j) {
        this.zza = zzqeVar;
        this.zzb = j;
    }

    private final zzqn zzd(long j, long j2) {
        return new zzqn((j * 1000000) / ((long) this.zza.zze), this.zzb + j2);
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final zzqk zzb(long j) {
        zzafs.zzf(this.zza.zzk);
        zzqe zzqeVar = this.zza;
        zzqd zzqdVar = zzqeVar.zzk;
        long[] jArr = zzqdVar.zza;
        long[] jArr2 = zzqdVar.zzb;
        int iZzE = zzaht.zzE(jArr, zzqeVar.zzb(j), true, false);
        zzqn zzqnVarZzd = zzd(iZzE == -1 ? 0L : jArr[iZzE], iZzE != -1 ? jArr2[iZzE] : 0L);
        if (zzqnVarZzd.zzb == j || iZzE == jArr.length - 1) {
            return new zzqk(zzqnVarZzd, zzqnVarZzd);
        }
        int i = iZzE + 1;
        return new zzqk(zzqnVarZzd, zzd(jArr[i], jArr2[i]));
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final long zzc() {
        return this.zza.zza();
    }
}
