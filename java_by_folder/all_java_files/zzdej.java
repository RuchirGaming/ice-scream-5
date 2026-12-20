package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdej implements zzgdq<Set<zzdcx<zzdfc>>> {
    private final zzgeb<zzdfc> zza;

    public zzdej(zzgeb<zzdfc> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = Collections.singleton(new zzdcx(this.zza.zzb(), zzccz.zzf));
        zzgdw.zzb(setSingleton);
        return setSingleton;
    }
}
