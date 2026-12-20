package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeqm implements zzgdq<zzeqj<zzcqc, zzcqh>> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzeur> zzb;
    private final zzgeb<zzevj> zzc;

    public zzeqm(zzgeb<Context> zzgebVar, zzgeb<zzeur> zzgebVar2, zzgeb<zzevj> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeqj<zzcqc, zzcqh> zzb() {
        return zzeql.zzb(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb());
    }
}
