package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzdok implements zzcyy, zzcxt, zzcwk, zzcwz, zzazi, zzdbb {
    private final zzavg zza;
    private boolean zzb = false;

    public zzdok(zzavg zzavgVar, @Nullable zzeqp zzeqpVar) {
        this.zza = zzavgVar;
        zzavgVar.zzb(zzavi.AD_REQUEST);
        if (zzeqpVar != null) {
            zzavgVar.zzb(zzavi.REQUEST_IS_PREFETCH);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzazi
    public final synchronized void onAdClicked() {
        if (this.zzb) {
            this.zza.zzb(zzavi.AD_SUBSEQUENT_CLICK);
        } else {
            this.zza.zzb(zzavi.AD_FIRST_CLICK);
            this.zzb = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwk
    public final void zzbM(zzazm zzazmVar) {
        switch (zzazmVar.zza) {
            case 1:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_INVALID_REQUEST);
                break;
            case 2:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_NETWORK_ERROR);
                break;
            case 3:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_NO_FILL);
                break;
            case 4:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_TIMEOUT);
                break;
            case 5:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_CANCELLED);
                break;
            case 6:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_NO_ERROR);
                break;
            case 7:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD_NOT_FOUND);
                break;
            default:
                this.zza.zzb(zzavi.AD_FAILED_TO_LOAD);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcxt
    public final void zzbN() {
        this.zza.zzb(zzavi.AD_LOADED);
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final synchronized void zzbz() {
        this.zza.zzb(zzavi.AD_IMPRESSION);
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final void zzj(zzbxf zzbxfVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzk(final zzawd zzawdVar) {
        this.zza.zzc(new zzavf(zzawdVar) { // from class: com.google.android.gms.internal.ads.zzdoh
            private final zzawd zza;

            {
                this.zza = zzawdVar;
            }

            @Override // com.google.android.gms.internal.ads.zzavf
            public final void zza(zzawz zzawzVar) {
                zzawzVar.zzk(this.zza);
            }
        });
        this.zza.zzb(zzavi.REQUEST_LOADED_FROM_CACHE);
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzl(final zzawd zzawdVar) {
        this.zza.zzc(new zzavf(zzawdVar) { // from class: com.google.android.gms.internal.ads.zzdoi
            private final zzawd zza;

            {
                this.zza = zzawdVar;
            }

            @Override // com.google.android.gms.internal.ads.zzavf
            public final void zza(zzawz zzawzVar) {
                zzawzVar.zzk(this.zza);
            }
        });
        this.zza.zzb(zzavi.REQUEST_SAVED_TO_CACHE);
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzm(final zzawd zzawdVar) {
        this.zza.zzc(new zzavf(zzawdVar) { // from class: com.google.android.gms.internal.ads.zzdoj
            private final zzawd zza;

            {
                this.zza = zzawdVar;
            }

            @Override // com.google.android.gms.internal.ads.zzavf
            public final void zza(zzawz zzawzVar) {
                zzawzVar.zzk(this.zza);
            }
        });
        this.zza.zzb(zzavi.REQUEST_PREFETCH_INTERCEPTED);
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzn(boolean z) {
        this.zza.zzb(z ? zzavi.REQUESTED_CACHE_KEY_FROM_SERVICE_SUCCEEDED : zzavi.REQUESTED_CACHE_KEY_FROM_SERVICE_FAILED);
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzo(boolean z) {
        this.zza.zzb(z ? zzavi.NOTIFIED_CACHE_HIT_TO_SERVICE_SUCCEEDED : zzavi.NOTIFIED_CACHE_HIT_TO_SERVICE_FAILED);
    }

    @Override // com.google.android.gms.internal.ads.zzdbb
    public final void zzp() {
        this.zza.zzb(zzavi.REQUEST_FAILED_TO_LOAD_FROM_CACHE);
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final void zzq(final zzete zzeteVar) {
        this.zza.zzc(new zzavf(zzeteVar) { // from class: com.google.android.gms.internal.ads.zzdog
            private final zzete zza;

            {
                this.zza = zzeteVar;
            }

            @Override // com.google.android.gms.internal.ads.zzavf
            public final void zza(zzawz zzawzVar) {
                zzete zzeteVar2 = this.zza;
                zzavr zzavrVarZzau = zzawzVar.zzg().zzau();
                zzawl zzawlVarZzau = zzawzVar.zzg().zza().zzau();
                zzawlVarZzau.zza(zzeteVar2.zzb.zzb.zzb);
                zzavrVarZzau.zzb(zzawlVarZzau);
                zzawzVar.zzh(zzavrVarZzau);
            }
        });
    }
}
