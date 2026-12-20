package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdba implements zzgdq<zzdaz> {
    private final zzgeb<Set<zzdcx<zzdbb>>> zza;

    public zzdba(zzgeb<Set<zzdcx<zzdbb>>> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdaz(((zzgdz) this.zza).zzb());
    }
}
