package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcxe extends zzdbe<zzcxa> {
    public zzcxe(Set<zzdcx<zzcxa>> set) {
        super(set);
    }

    public final void zza(final Context context) {
        zzr(new zzdbd(context) { // from class: com.google.android.gms.internal.ads.zzcxb
            private final Context zza;

            {
                this.zza = context;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcxa) obj).zzbA(this.zza);
            }
        });
    }

    public final void zzb(final Context context) {
        zzr(new zzdbd(context) { // from class: com.google.android.gms.internal.ads.zzcxc
            private final Context zza;

            {
                this.zza = context;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcxa) obj).zzb(this.zza);
            }
        });
    }

    public final void zzc(final Context context) {
        zzr(new zzdbd(context) { // from class: com.google.android.gms.internal.ads.zzcxd
            private final Context zza;

            {
                this.zza = context;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcxa) obj).zzbx(this.zza);
            }
        });
    }
}
