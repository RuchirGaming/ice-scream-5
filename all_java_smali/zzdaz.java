package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdaz extends zzdbe<zzdbb> implements zzdbb {
    public zzdaz(Set<zzdcx<zzdbb>> set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzk(final zzawd zzawdVar) {
        zzr(new zzdbd(zzawdVar) { // from class: com.google.android.gms.internal.ads.zzdat
            private final zzawd zza;

            {
                this.zza = zzawdVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzdbb) obj).zzk(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzl(final zzawd zzawdVar) {
        zzr(new zzdbd(zzawdVar) { // from class: com.google.android.gms.internal.ads.zzdau
            private final zzawd zza;

            {
                this.zza = zzawdVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzdbb) obj).zzl(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzm(final zzawd zzawdVar) {
        zzr(new zzdbd(zzawdVar) { // from class: com.google.android.gms.internal.ads.zzdav
            private final zzawd zza;

            {
                this.zza = zzawdVar;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzdbb) obj).zzm(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzn(final boolean z) {
        zzr(new zzdbd(z) { // from class: com.google.android.gms.internal.ads.zzdaw
            private final boolean zza;

            {
                this.zza = z;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzdbb) obj).zzn(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzo(final boolean z) {
        zzr(new zzdbd(z) { // from class: com.google.android.gms.internal.ads.zzdax
            private final boolean zza;

            {
                this.zza = z;
            }

            @Override // com.google.android.gms.internal.ads.zzdbd
            public final void zza(Object obj) {
                ((zzdbb) obj).zzo(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzp() {
        zzr(zzday.zza);
    }
}
