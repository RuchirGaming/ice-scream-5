package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcwj extends zzdbe<zzcwk> implements zzcwk {
    public zzcwj(Set<zzdcx<zzcwk>> set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzcwk
    public final void zzbM(final zzazm zzazmVar) {
        zzr(new zzdbd(zzazmVar) { // from class: com.google.android.gms.internal.ads.zzcwi
            private final zzazm zza;

            {
                this.zza = zzazmVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcwk) obj).zzbM(this.zza);
            }
        });
    }
}
