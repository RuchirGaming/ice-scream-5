package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdpa implements zzgdq<zzdoz> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzetx> zzb;
    private final zzgeb<zzdpn> zzc;
    private final zzgeb<zzete> zzd;
    private final zzgeb<zzess> zze;
    private final zzgeb<zzdxo> zzf;

    public zzdpa(zzgeb<Context> zzgebVar, zzgeb<zzetx> zzgebVar2, zzgeb<zzdpn> zzgebVar3, zzgeb<zzete> zzgebVar4, zzgeb<zzess> zzgebVar5, zzgeb<zzdxo> zzgebVar6) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdoz(((zzeuo) this.zza).zza(), this.zzb.zzb(), this.zzc.zzb(), ((zzctg) this.zzd).zza(), ((zzctd) this.zze).zza(), this.zzf.zzb());
    }
}
