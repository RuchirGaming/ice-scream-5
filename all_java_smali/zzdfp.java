package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdfp implements zzgdq<Set<String>> {
    private final zzgeb<zzdhk> zza;

    public zzdfp(zzgeb<zzdhk> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set<String> setZza = zzdfo.zza(((zzdfl) this.zza).zza());
        zzgdw.zzb(setZza);
        return setZza;
    }
}
