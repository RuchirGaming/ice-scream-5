package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzein implements zzeld<zzeio> {
    private final Context zza;
    private final zzflb zzb;

    public zzein(Context context, zzflb zzflbVar) {
        this.zza = context;
        this.zzb = zzflbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzeio> zza() {
        return this.zzb.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzeim
            private final zzein zza;

            {
                this.zza = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strZzf;
                String strZzj;
                String strZzc;
                com.google.android.gms.ads.internal.zzs.zzc();
                zzath zzathVarZzb = com.google.android.gms.ads.internal.zzs.zzg().zzl().zzb();
                Bundle bundle = null;
                if (zzathVarZzb != null && (!com.google.android.gms.ads.internal.zzs.zzg().zzl().zzd() || !com.google.android.gms.ads.internal.zzs.zzg().zzl().zzh())) {
                    if (zzathVarZzb.zzh()) {
                        zzathVarZzb.zzf();
                    }
                    zzasx zzasxVarZze = zzathVarZzb.zze();
                    if (zzasxVarZze != null) {
                        strZzf = zzasxVarZze.zzb();
                        strZzc = zzasxVarZze.zzc();
                        strZzj = zzasxVarZze.zzd();
                        if (strZzf != null) {
                            com.google.android.gms.ads.internal.zzs.zzg().zzl().zze(strZzf);
                        }
                        if (strZzj != null) {
                            com.google.android.gms.ads.internal.zzs.zzg().zzl().zzi(strZzj);
                        }
                    } else {
                        strZzf = com.google.android.gms.ads.internal.zzs.zzg().zzl().zzf();
                        strZzj = com.google.android.gms.ads.internal.zzs.zzg().zzl().zzj();
                        strZzc = null;
                    }
                    Bundle bundle2 = new Bundle(1);
                    if (!com.google.android.gms.ads.internal.zzs.zzg().zzl().zzh()) {
                        if (strZzj == null || TextUtils.isEmpty(strZzj)) {
                            bundle2.putString("v_fp_vertical", "no_hash");
                        } else {
                            bundle2.putString("v_fp_vertical", strZzj);
                        }
                    }
                    if (strZzf != null && !com.google.android.gms.ads.internal.zzs.zzg().zzl().zzd()) {
                        bundle2.putString("fingerprint", strZzf);
                        if (!strZzf.equals(strZzc)) {
                            bundle2.putString("v_fp", strZzc);
                        }
                    }
                    if (!bundle2.isEmpty()) {
                        bundle = bundle2;
                    }
                }
                return new zzeio(bundle);
            }
        });
    }
}
