package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@17.6.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzi implements DynamiteModule.VersionPolicy {
    zzi() {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final zzn zza(Context context, String str, zzm zzmVar) throws DynamiteModule.LoadingException {
        zzn zznVar = new zzn();
        zznVar.zza = zzmVar.zzb(context, str);
        int iZza = zzmVar.zza(context, str, true);
        zznVar.zzb = iZza;
        int i = zznVar.zza;
        if (i != 0) {
            if (iZza >= i) {
                zznVar.zzc = 1;
            } else {
                zznVar.zzc = -1;
            }
        } else if (iZza == 0) {
            zznVar.zzc = 0;
        } else {
            i = 0;
            if (iZza >= i) {
                zznVar.zzc = 1;
            } else {
                zznVar.zzc = -1;
            }
        }
        return zznVar;
    }
}
