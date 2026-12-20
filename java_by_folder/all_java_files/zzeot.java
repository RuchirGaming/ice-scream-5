package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeot implements zzgdq<zzeos> {
    private final zzgeb<Context> zza;
    private final zzgeb<Executor> zzb;
    private final zzgeb<zzcjz> zzc;
    private final zzgeb<zzeqj<zzcqc, zzcqh>> zzd;
    private final zzgeb<zzeoq> zze;
    private final zzgeb<zzetj> zzf;

    public zzeot(zzgeb<Context> zzgebVar, zzgeb<Executor> zzgebVar2, zzgeb<zzcjz> zzgebVar3, zzgeb<zzeqj<zzcqc, zzcqh>> zzgebVar4, zzgeb<zzeoq> zzgebVar5, zzgeb<zzetj> zzgebVar6) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeos(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), ((zzeqm) this.zzd).zzb(), this.zze.zzb(), new zzetj());
    }
}
