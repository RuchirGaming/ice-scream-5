package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzh implements DynamiteModule.VersionPolicy {
    zzh() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final zzn zza(Context context, String str, zzm zzmVar) throws DynamiteModule.LoadingException {
        int iZza;
        zzn zznVar = new zzn();
        int iZzb = zzmVar.zzb(context, str);
        zznVar.zza = iZzb;
        int i = 0;
        if (iZzb != 0) {
            iZza = zzmVar.zza(context, str, false);
            zznVar.zzb = iZza;
        } else {
            iZza = zzmVar.zza(context, str, true);
            zznVar.zzb = iZza;
        }
        int i2 = zznVar.zza;
        if (i2 == 0) {
            if (iZza == 0) {
                zznVar.zzc = 0;
            }
            return zznVar;
        }
        i = i2;
        if (i >= iZza) {
            zznVar.zzc = -1;
        } else {
            zznVar.zzc = 1;
        }
        return zznVar;
    }
}
