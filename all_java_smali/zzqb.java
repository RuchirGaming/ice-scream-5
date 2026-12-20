package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqb {
    public static zzqd zzb(zzahd zzahdVar) {
        zzahdVar.zzk(1);
        int iZzr = zzahdVar.zzr();
        long jZzg = ((long) zzahdVar.zzg()) + ((long) iZzr);
        int i = iZzr / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jZzx = zzahdVar.zzx();
            if (jZzx == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jZzx;
            jArrCopyOf2[i2] = zzahdVar.zzx();
            zzahdVar.zzk(2);
        }
        zzahdVar.zzk((int) (jZzg - ((long) zzahdVar.zzg())));
        return new zzqd(jArrCopyOf, jArrCopyOf2);
    }

    public static zzxu zza(zzps zzpsVar, boolean z) throws Throwable {
        zzxu zzxuVarZza = new zzqh().zza(zzpsVar, z ? null : zzyu.zza);
        if (zzxuVarZza == null || zzxuVarZza.zza() == 0) {
            return null;
        }
        return zzxuVarZza;
    }
}
