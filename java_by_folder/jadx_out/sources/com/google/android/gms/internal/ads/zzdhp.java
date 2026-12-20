package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdhp implements zzgdq<zzcae> {
    private final zzdhl zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<zzetk> zzc;

    public zzdhp(zzdhl zzdhlVar, zzgeb<Context> zzgebVar, zzgeb<zzetk> zzgebVar2) {
        this.zza = zzdhlVar;
        this.zzb = zzgebVar;
        this.zzc = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcae zzb() {
        return new zzcae(((zzeuo) this.zzb).zza(), ((zzcvy) this.zzc).zza().zzf);
    }
}
