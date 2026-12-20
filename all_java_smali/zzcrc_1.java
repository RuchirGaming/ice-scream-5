package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcrc implements zzgdq<Set<zzdcx<zzcxt>>> {
    private final zzcqv zza;
    private final zzgeb<zzcsf> zzb;

    public zzcrc(zzcqv zzcqvVar, zzgeb<zzcsf> zzgebVar) {
        this.zza = zzcqvVar;
        this.zzb = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set<zzdcx<zzcxt>> setZzg = zzcqv.zzg(this.zzb.zzb());
        zzgdw.zzb(setZzg);
        return setZzg;
    }
}
