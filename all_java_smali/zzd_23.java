package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzd implements DynamiteModule.VersionPolicy {
    zzd() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final zzn zza(Context context, String str, zzm zzmVar) throws DynamiteModule.LoadingException {
        zzn zznVar = new zzn();
        int iZza = zzmVar.zza(context, str, true);
        zznVar.zzb = iZza;
        if (iZza != 0) {
            zznVar.zzc = 1;
        } else {
            int iZzb = zzmVar.zzb(context, str);
            zznVar.zza = iZzb;
            if (iZzb != 0) {
                zznVar.zzc = -1;
            }
        }
        return zznVar;
    }
}
