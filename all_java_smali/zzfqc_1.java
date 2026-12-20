package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfqc extends zzfyi<zzfqd, zzfqc> implements zzfzv {
    private zzfqc() {
        super(zzfqd.zzg);
    }

    public final zzfqc zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfqd) this.zza).zzb = 0;
        return this;
    }

    public final zzfqc zzb(zzfqj zzfqjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfqd.zzj((zzfqd) this.zza, zzfqjVar);
        return this;
    }

    public final zzfqc zzc(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfqd) this.zza).zzf = zzfxjVar;
        return this;
    }

    /* synthetic */ zzfqc(zzfqb zzfqbVar) {
        super(zzfqd.zzg);
    }
}
