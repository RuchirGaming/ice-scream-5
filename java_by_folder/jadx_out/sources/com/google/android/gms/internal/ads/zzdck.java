package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdck implements zzgdq<zzdcj> {
    private final zzgeb<Set<zzdcx<zzdcl>>> zza;

    public zzdck(zzgeb<Set<zzdcx<zzdcl>>> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdcj zzb() {
        return new zzdcj(((zzgdz) this.zza).zzb());
    }
}
