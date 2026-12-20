package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfsq extends zzfyi<zzfsr, zzfsq> implements zzfzv {
    private zzfsq() {
        super(zzfsr.zzg);
    }

    public final zzfsq zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfsr) this.zza).zzb = 0;
        return this;
    }

    public final zzfsq zzb(zzfsx zzfsxVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfsr.zzj((zzfsr) this.zza, zzfsxVar);
        return this;
    }

    public final zzfsq zzc(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfsr) this.zza).zzf = zzfxjVar;
        return this;
    }

    /* synthetic */ zzfsq(zzfsp zzfspVar) {
        super(zzfsr.zzg);
    }
}
