package com.google.android.gms.internal.ads;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzsm implements zzsl {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;

    private zzsm(long[] jArr, long[] jArr2, long j, long j2) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j;
        this.zzd = j2;
    }

    public static zzsm zzd(long j, long j2, zznw zznwVar, zzahd zzahdVar) {
        int iZzn;
        zzahdVar.zzk(10);
        int iZzv = zzahdVar.zzv();
        if (iZzv <= 0) {
            return null;
        }
        int i = zznwVar.zzd;
        long jZzG = zzaht.zzG(iZzv, ((long) (i >= 32000 ? 1152 : 576)) * 1000000, i);
        int iZzo = zzahdVar.zzo();
        int iZzo2 = zzahdVar.zzo();
        int iZzo3 = zzahdVar.zzo();
        zzahdVar.zzk(2);
        long j3 = j2 + ((long) zznwVar.zzc);
        long[] jArr = new long[iZzo];
        long[] jArr2 = new long[iZzo];
        int i2 = 0;
        long j4 = j2;
        while (i2 < iZzo) {
            int i3 = iZzo2;
            long j5 = j3;
            jArr[i2] = (((long) i2) * jZzG) / ((long) iZzo);
            jArr2[i2] = Math.max(j4, j5);
            if (iZzo3 == 1) {
                iZzn = zzahdVar.zzn();
            } else if (iZzo3 == 2) {
                iZzn = zzahdVar.zzo();
            } else if (iZzo3 == 3) {
                iZzn = zzahdVar.zzr();
            } else {
                if (iZzo3 != 4) {
                    return null;
                }
                iZzn = zzahdVar.zzB();
            }
            j4 += (long) (iZzn * i3);
            i2++;
            j3 = j5;
            iZzo2 = i3;
        }
        if (j != -1 && j != j4) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            Log.w("VbriSeeker", sb.toString());
        }
        return new zzsm(jArr, jArr2, jZzG, j4);
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final zzqk zzb(long j) {
        int iZzE = zzaht.zzE(this.zza, j, true, true);
        zzqn zzqnVar = new zzqn(this.zza[iZzE], this.zzb[iZzE]);
        if (zzqnVar.zzb < j) {
            long[] jArr = this.zza;
            if (iZzE != jArr.length - 1) {
                int i = iZzE + 1;
                return new zzqk(zzqnVar, new zzqn(jArr[i], this.zzb[i]));
            }
        }
        return new zzqk(zzqnVar, zzqnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqm
    public final long zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzsl
    public final long zze(long j) {
        return this.zza[zzaht.zzE(this.zzb, j, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzsl
    public final long zzf() {
        return this.zzd;
    }
}
