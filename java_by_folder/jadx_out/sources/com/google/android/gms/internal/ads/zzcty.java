package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcty implements zzgdq<zzcbt> {
    private final zzgeb<Clock> zza;
    private final zzgeb<zzccc> zzb;
    private final zzgeb<zzetk> zzc;

    public zzcty(zzgeb<Clock> zzgebVar, zzgeb<zzccc> zzgebVar2, zzgeb<zzetk> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzeup) this.zzb).zzb().zzh(this.zza.zzb(), ((zzcvy) this.zzc).zza().zzf);
    }
}
