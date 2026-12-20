package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzesk implements zzgdq<zzesj> {
    private final zzgeb<String> zza;
    private final zzgeb<zzesf> zzb;
    private final zzgeb<Context> zzc;
    private final zzgeb<zzerw> zzd;
    private final zzgeb<zzetf> zze;

    public zzesk(zzgeb<String> zzgebVar, zzgeb<zzesf> zzgebVar2, zzgeb<Context> zzgebVar3, zzgeb<zzerw> zzgebVar4, zzgeb<zzetf> zzgebVar5) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzesj(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), this.zze.zzb());
    }
}
