package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaoi implements zzapi {
    private final zzapi[] zza;

    public zzaoi(zzapi[] zzapiVarArr) {
        this.zza = zzapiVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzapi
    public final long zza() {
        long jMin = Long.MAX_VALUE;
        for (zzapi zzapiVar : this.zza) {
            long jZza = zzapiVar.zza();
            if (jZza != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZza);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.zzapi
    public final boolean zzb(long j) {
        boolean zZzb;
        boolean z = false;
        do {
            long jZza = zza();
            if (jZza == Long.MIN_VALUE) {
                break;
            }
            zZzb = false;
            for (zzapi zzapiVar : this.zza) {
                if (zzapiVar.zza() == jZza) {
                    zZzb |= zzapiVar.zzb(j);
                }
            }
            z |= zZzb;
        } while (zZzb);
        return true == z;
    }
}
