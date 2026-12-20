package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdwj implements zzgdq<zzdcx<zzexm>> {
    private final zzgeb<zzdwv> zza;
    private final zzgeb<Executor> zzb;

    public zzdwj(zzgeb<zzdwv> zzgebVar, zzgeb<Executor> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdwv zzdwvVarZzb = ((zzdww) this.zza).zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzdcx(zzdwvVarZzb, zzflbVar);
    }
}
