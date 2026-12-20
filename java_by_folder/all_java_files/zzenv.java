package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzenv implements zzgdq<zzenu> {
    private final zzgeb<zzcjz> zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<String> zzc;
    private final zzgeb<zzeno> zzd;
    private final zzgeb<zzeoq> zze;
    private final zzgeb<zzcct> zzf;

    public zzenv(zzgeb<zzcjz> zzgebVar, zzgeb<Context> zzgebVar2, zzgeb<String> zzgebVar3, zzgeb<zzeno> zzgebVar4, zzgeb<zzeoq> zzgebVar5, zzgeb<zzcct> zzgebVar6) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzenu(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), this.zze.zzb(), ((zzckn) this.zzf).zza());
    }
}
