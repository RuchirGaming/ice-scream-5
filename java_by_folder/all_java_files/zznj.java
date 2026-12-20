package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zznj {
    private final zzmh[] zza;
    private final zzoa zzb;
    private final zzoc zzc;

    public zznj(zzmh... zzmhVarArr) {
        zzoa zzoaVar = new zzoa();
        zzoc zzocVar = new zzoc();
        zzmh[] zzmhVarArr2 = new zzmh[2];
        this.zza = zzmhVarArr2;
        System.arraycopy(zzmhVarArr, 0, zzmhVarArr2, 0, 0);
        this.zzb = zzoaVar;
        this.zzc = zzocVar;
        zzmh[] zzmhVarArr3 = this.zza;
        zzmhVarArr3[0] = zzoaVar;
        zzmhVarArr3[1] = zzocVar;
    }

    public final zzmh[] zza() {
        return this.zza;
    }

    public final zzku zzb(zzku zzkuVar) {
        this.zzc.zzi(zzkuVar.zzb);
        this.zzc.zzj(zzkuVar.zzc);
        return zzkuVar;
    }

    public final boolean zzc(boolean z) {
        this.zzb.zzo(z);
        return z;
    }

    public final long zzd(long j) {
        return this.zzc.zzk(j);
    }

    public final long zze() {
        return this.zzb.zzp();
    }
}
