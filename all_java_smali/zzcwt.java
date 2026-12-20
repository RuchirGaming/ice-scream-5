package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcwt implements zzgdq<zzcwr> {
    private final zzgeb<Set<zzdcx<zzcwv>>> zza;

    public zzcwt(zzgeb<Set<zzdcx<zzcwv>>> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcwr zzb() {
        return new zzcwr(((zzgdz) this.zza).zzb());
    }
}
