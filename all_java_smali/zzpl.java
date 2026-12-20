package com.google.android.gms.internal.ads;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzpl {
    public static void zza(long j, zzahd zzahdVar, zzqq[] zzqqVarArr) {
        int iZzv;
        while (true) {
            if (zzahdVar.zzd() <= 1) {
                return;
            }
            int iZzc = zzc(zzahdVar);
            int iZzc2 = zzc(zzahdVar);
            int iZzg = zzahdVar.zzg() + iZzc2;
            if (iZzc2 == -1 || iZzc2 > zzahdVar.zzd()) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iZzg = zzahdVar.zze();
            } else if (iZzc == 4 && iZzc2 >= 8) {
                int iZzn = zzahdVar.zzn();
                int iZzo = zzahdVar.zzo();
                if (iZzo == 49) {
                    iZzv = zzahdVar.zzv();
                    iZzo = 49;
                } else {
                    iZzv = 0;
                }
                int iZzn2 = zzahdVar.zzn();
                if (iZzo == 47) {
                    zzahdVar.zzk(1);
                    iZzo = 47;
                }
                boolean z = iZzn == 181 && (iZzo == 49 || iZzo == 47) && iZzn2 == 3;
                if (iZzo == 49) {
                    z &= iZzv == 1195456820;
                }
                if (z) {
                    zzb(j, zzahdVar, zzqqVarArr);
                }
            }
            zzahdVar.zzh(iZzg);
        }
    }

    public static void zzb(long j, zzahd zzahdVar, zzqq[] zzqqVarArr) {
        int iZzn = zzahdVar.zzn();
        if ((iZzn & 64) != 0) {
            zzahdVar.zzk(1);
            int i = (iZzn & 31) * 3;
            int iZzg = zzahdVar.zzg();
            for (zzqq zzqqVar : zzqqVarArr) {
                zzahdVar.zzh(iZzg);
                zzqqVar.zzf(zzahdVar, i);
                zzqqVar.zzd(j, 1, i, 0, null);
            }
        }
    }

    private static int zzc(zzahd zzahdVar) {
        int i = 0;
        while (zzahdVar.zzd() != 0) {
            int iZzn = zzahdVar.zzn();
            i += iZzn;
            if (iZzn != 255) {
                return i;
            }
        }
        return -1;
    }
}
