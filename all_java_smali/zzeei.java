package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeei implements zzgdq<zzeeh> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzbbh> zzb;
    private final zzgeb<zzetk> zzc;
    private final zzgeb<zzcqo> zzd;

    public zzeei(zzgeb<Context> zzgebVar, zzgeb<zzbbh> zzgebVar2, zzgeb<zzetk> zzgebVar3, zzgeb<zzcqo> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeeh(this.zza.zzb(), ((zzdfj) this.zzb).zza(), ((zzcvy) this.zzc).zza(), ((zzcra) this.zzd).zza());
    }
}
