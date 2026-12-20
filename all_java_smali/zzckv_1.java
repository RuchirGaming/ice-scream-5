package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzckv implements zzgdq<zzbxq> {
    private final zzgeb<Context> zza;

    public zzckv(zzgeb<Context> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbxq zzb() {
        Context contextZza = ((zzcke) this.zza).zza();
        com.google.android.gms.ads.internal.zzs.zzp().zza(contextZza, zzcct.zza()).zza("google.afma.request.getAdDictionary", zzbqb.zza, zzbqb.zza);
        return new zzbxp(contextZza, com.google.android.gms.ads.internal.zzs.zzp().zza(contextZza, zzcct.zza()).zza("google.afma.sdkConstants.getSdkConstants", zzbqb.zza, zzbqb.zza));
    }
}
