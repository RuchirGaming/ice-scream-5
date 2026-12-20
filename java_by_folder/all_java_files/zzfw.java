package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfw implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzfy zzb;

    zzfw(zzfy zzfyVar, int i, boolean z) {
        this.zzb = zzfyVar;
        this.zza = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdc zzdcVarZza;
        zzfy zzfyVar = this.zzb;
        int i = this.zza;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            PackageInfo packageInfo = zzfyVar.zza.getPackageManager().getPackageInfo(zzfyVar.zza.getPackageName(), 0);
            Context context = zzfyVar.zza;
            zzdcVarZza = zzfbj.zza(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused2) {
            zzdcVarZza = null;
        }
        this.zzb.zzm = zzdcVarZza;
        if (this.zza < 4) {
            if (zzdcVarZza != null && zzdcVarZza.zza() && !zzdcVarZza.zzc().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzdcVarZza.zzg() && zzdcVarZza.zzh().zza() && zzdcVarZza.zzh().zzc() != -2) {
                return;
            }
            this.zzb.zzq(this.zza + 1, true);
        }
    }
}
