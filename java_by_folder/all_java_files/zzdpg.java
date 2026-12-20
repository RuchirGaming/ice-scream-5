package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdpg implements zzgdq<zzdcx<zzexm>> {
    private final zzgeb<zzdpq> zza;
    private final zzgeb<Executor> zzb;
    private final zzgeb<zzdwf> zzc;

    public zzdpg(zzgeb<zzdpq> zzgebVar, zzgeb<Executor> zzgebVar2, zzgeb<zzdwf> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdpq zzdpqVarZzb = this.zza.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return ((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue() ? new zzdcx(this.zzc.zzb(), zzflbVar) : new zzdcx(zzdpqVarZzb, zzflbVar);
    }
}
