package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzddz implements zzgdq<Set<zzdcx<zzcwv>>> {
    private final zzddy zza;
    private final zzgeb<zzcvh> zzb;

    public zzddz(zzddy zzddyVar, zzgeb<zzcvh> zzgebVar) {
        this.zza = zzddyVar;
        this.zzb = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = Collections.singleton(new zzdcx(this.zzb.zzb(), zzccz.zzf));
        zzgdw.zzb(setSingleton);
        return setSingleton;
    }
}
