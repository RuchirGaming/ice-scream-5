package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzefn implements zzgdq<zzefm> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzazx> zzb;
    private final zzgeb<String> zzc;
    private final zzgeb<zzeqx> zzd;
    private final zzgeb<zzefe> zze;
    private final zzgeb<zzerw> zzf;

    public zzefn(zzgeb<Context> zzgebVar, zzgeb<zzazx> zzgebVar2, zzgeb<String> zzgebVar3, zzgeb<zzeqx> zzgebVar4, zzgeb<zzefe> zzgebVar5, zzgeb<zzerw> zzgebVar6) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzefm(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), this.zze.zzb(), this.zzf.zzb());
    }
}
