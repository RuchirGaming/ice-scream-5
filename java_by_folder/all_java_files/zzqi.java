package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqi implements zzqm {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final boolean zzd;

    public zzqi(long[] jArr, long[] jArr2, long j) {
        int length = jArr.length;
        int length2 = jArr2.length;
        zzafs.zza(length == length2);
        boolean z = length2 > 0;
        this.zzd = z;
        if (!z || jArr2[0] <= 0) {
            this.zza = jArr;
            this.zzb = jArr2;
        } else {
            int i = length2 + 1;
            long[] jArr3 = new long[i];
            this.zza = jArr3;
            this.zzb = new long[i];
            System.arraycopy(jArr, 0, jArr3, 1, length2);
            System.arraycopy(jArr2, 0, this.zzb, 1, length2);
        }
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final boolean zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final zzqk zzb(long j) {
        if (!this.zzd) {
            zzqn zzqnVar = zzqn.zza;
            return new zzqk(zzqnVar, zzqnVar);
        }
        int iZzE = zzaht.zzE(this.zzb, j, true, true);
        zzqn zzqnVar2 = new zzqn(this.zzb[iZzE], this.zza[iZzE]);
        if (zzqnVar2.zzb != j) {
            long[] jArr = this.zzb;
            if (iZzE != jArr.length - 1) {
                int i = iZzE + 1;
                return new zzqk(zzqnVar2, new zzqn(jArr[i], this.zza[i]));
            }
        }
        return new zzqk(zzqnVar2, zzqnVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final long zzc() {
        return this.zzc;
    }
}
