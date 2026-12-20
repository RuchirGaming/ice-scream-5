package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcaa implements zzgdq<zzbzz> {
    private final zzgeb<Clock> zza;
    private final zzgeb<zzbzx> zzb;

    public zzcaa(zzgeb<Clock> zzgebVar, zzgeb<zzbzx> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbzz zzb() {
        return new zzbzz(this.zza.zzb(), this.zzb.zzb());
    }
}
