package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdao implements zzgdq<zzdan> {
    private final zzgeb<Set<zzdcx<zzdap>>> zza;

    public zzdao(zzgeb<Set<zzdcx<zzdap>>> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdan(((zzgdz) this.zza).zzb());
    }
}
