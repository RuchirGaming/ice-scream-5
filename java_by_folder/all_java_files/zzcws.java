package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcws extends zzdbe<zzcwl> implements zzcwl {
    public zzcws(zzcwr zzcwrVar, Set<zzdcx<zzcwl>> set, Executor executor) {
        super(set);
        zzh(zzcwrVar, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zza(final zzazm zzazmVar) {
        zzr(new zzdbd(zzazmVar) { // from class: com.google.android.gms.internal.ads.zzcwm
            private final zzazm zza;

            {
                this.zza = zzazmVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcwl) obj).zza(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzc(final zzdey zzdeyVar) {
        zzr(new zzdbd(zzdeyVar) { // from class: com.google.android.gms.internal.ads.zzcwn
            private final zzdey zza;

            {
                this.zza = zzdeyVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzcwl) obj).zzc(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzd() {
        zzr(zzcwo.zza);
    }
}
