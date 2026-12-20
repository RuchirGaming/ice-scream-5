package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzftr extends zzfyi<zzftu, zzftr> implements zzfzv {
    private zzftr() {
        super(zzftu.zzf);
    }

    public final zzftr zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftu) this.zza).zzb = i;
        return this;
    }

    public final zzftr zzb(zzftt zzfttVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzftu.zze((zzftu) this.zza, zzfttVar);
        return this;
    }

    /* synthetic */ zzftr(zzftq zzftqVar) {
        super(zzftu.zzf);
    }
}
