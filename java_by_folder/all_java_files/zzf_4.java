package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzf implements DynamiteModule.VersionPolicy {
    zzf() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final zzn zza(Context context, String str, zzm zzmVar) throws DynamiteModule.LoadingException {
        zzn zznVar = new zzn();
        int iZza = zzmVar.zza(context, str, false);
        zznVar.zzb = iZza;
        if (iZza == 0) {
            zznVar.zzc = 0;
        } else {
            zznVar.zzc = 1;
        }
        return zznVar;
    }
}
