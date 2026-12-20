package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpw extends zzfyi<zzfpx, zzfpw> implements zzfzv {
    private zzfpw() {
        super(zzfpx.zzg);
    }

    public final zzfpw zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfpx) this.zza).zzb = i;
        return this;
    }

    public final zzfpw zzb(zzfqd zzfqdVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfpx.zzi((zzfpx) this.zza, zzfqdVar);
        return this;
    }

    public final zzfpw zzc(zzfsr zzfsrVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfpx.zzj((zzfpx) this.zza, zzfsrVar);
        return this;
    }

    /* synthetic */ zzfpw(zzfpv zzfpvVar) {
        super(zzfpx.zzg);
    }
}
