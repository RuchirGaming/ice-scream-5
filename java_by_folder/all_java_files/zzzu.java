package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzzu implements zzabz {
    protected final zzabz[] zza;

    public zzzu(zzabz[] zzabzVarArr) {
        this.zza = zzabzVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final void zze(long j) {
        for (zzabz zzabzVar : this.zza) {
            zzabzVar.zze(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final long zzg() {
        long jMin = Long.MAX_VALUE;
        for (zzabz zzabzVar : this.zza) {
            long jZzg = zzabzVar.zzg();
            if (jZzg != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzg);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final long zzk() {
        long jMin = Long.MAX_VALUE;
        for (zzabz zzabzVar : this.zza) {
            long jZzk = zzabzVar.zzk();
            if (jZzk != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzk);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final boolean zzl(long j) {
        boolean zZzl;
        boolean z = false;
        do {
            long jZzk = zzk();
            if (jZzk == Long.MIN_VALUE) {
                break;
            }
            zZzl = false;
            for (zzabz zzabzVar : this.zza) {
                long jZzk2 = zzabzVar.zzk();
                boolean z2 = jZzk2 != Long.MIN_VALUE && jZzk2 <= j;
                if (jZzk2 == jZzk || z2) {
                    zZzl |= zzabzVar.zzl(j);
                }
            }
            z |= zZzl;
        } while (zZzl);
        return true == z;
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final boolean zzn() {
        for (zzabz zzabzVar : this.zza) {
            if (zzabzVar.zzn()) {
                return true;
            }
        }
        return false;
    }
}
