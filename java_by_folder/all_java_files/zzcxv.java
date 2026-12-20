package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcxv extends zzdbe<zzcxx> implements zzcxx {
    zzcxv(Set<zzdcx<zzcxx>> set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzcxx
    public final void zza(final zzcsn zzcsnVar) {
        zzr(new zzdbd(zzcsnVar) { // from class: com.google.android.gms.internal.ads.zzcxu
            private final zzcsn zza;

            {
                this.zza = zzcsnVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcxx) obj).zza(this.zza);
            }
        });
    }
}
