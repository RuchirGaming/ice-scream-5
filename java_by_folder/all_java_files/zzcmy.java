package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcmy implements zzgdq<zzfbm> {
    private final zzgeb<Context> zza;

    public zzcmy(zzgeb<Context> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfbm(((zzcke) this.zza).zza(), com.google.android.gms.ads.internal.zzs.zzq().zza());
    }
}
