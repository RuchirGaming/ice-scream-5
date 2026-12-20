package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdkr implements zzgdq<zzdkp> {
    private final zzgeb<Executor> zza;
    private final zzgeb<zzcph> zzb;
    private final zzgeb<zzdcz> zzc;

    public zzdkr(zzgeb<Executor> zzgebVar, zzgeb<zzcph> zzgebVar2, zzgeb<zzdcz> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkp(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb());
    }
}
