package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdfb implements zzgdq<zzdfa> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzcib> zzb;
    private final zzgeb<zzess> zzc;
    private final zzgeb<zzcct> zzd;
    private final zzgeb<zzavq> zze;

    public zzdfb(zzgeb<Context> zzgebVar, zzgeb<zzcib> zzgebVar2, zzgeb<zzess> zzgebVar3, zzgeb<zzcct> zzgebVar4, zzgeb<zzavq> zzgebVar5) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdfa(((zzeuo) this.zza).zza(), ((zzdem) this.zzb).zza(), ((zzctd) this.zzc).zza(), ((zzckn) this.zzd).zza(), this.zze.zzb());
    }
}
