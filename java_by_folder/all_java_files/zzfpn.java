package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpn extends zzfyi<zzfpo, zzfpn> implements zzfzv {
    private zzfpn() {
        super(zzfpo.zzg);
    }

    public final zzfpn zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfpo) this.zza).zzb = 0;
        return this;
    }

    public final zzfpn zzb(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfpo) this.zza).zze = zzfxjVar;
        return this;
    }

    public final zzfpn zzc(zzfpu zzfpuVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfpo.zzj((zzfpo) this.zza, zzfpuVar);
        return this;
    }

    /* synthetic */ zzfpn(zzfpm zzfpmVar) {
        super(zzfpo.zzg);
    }
}
