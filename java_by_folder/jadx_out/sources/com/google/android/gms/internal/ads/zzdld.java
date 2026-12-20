package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdld implements zzgdq<zzdlc> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzdgz> zzb;
    private final zzgeb<zzdhy> zzc;
    private final zzgeb<zzdgu> zzd;

    public zzdld(zzgeb<Context> zzgebVar, zzgeb<zzdgz> zzgebVar2, zzgeb<zzdhy> zzgebVar3, zzgeb<zzdgu> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdlc(((zzeuo) this.zza).zza(), ((zzdhr) this.zzb).zza(), ((zzdhz) this.zzc).zzb(), this.zzd.zzb());
    }
}
