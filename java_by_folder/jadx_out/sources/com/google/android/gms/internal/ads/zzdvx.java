package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdvx implements zzgdq<zzdvw> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzetx> zzb;
    private final zzgeb<zzete> zzc;
    private final zzgeb<zzess> zzd;
    private final zzgeb<zzdxo> zze;
    private final zzgeb<zzexv> zzf;
    private final zzgeb<String> zzg;

    public zzdvx(zzgeb<Context> zzgebVar, zzgeb<zzetx> zzgebVar2, zzgeb<zzete> zzgebVar3, zzgeb<zzess> zzgebVar4, zzgeb<zzdxo> zzgebVar5, zzgeb<zzexv> zzgebVar6, zzgeb<String> zzgebVar7) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
        this.zzg = zzgebVar7;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdvw(((zzeuo) this.zza).zza(), this.zzb.zzb(), ((zzctg) this.zzc).zza(), ((zzctd) this.zzd).zza(), this.zze.zzb(), this.zzf.zzb(), this.zzg.zzb());
    }
}
