package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfql extends zzfyi<zzfqm, zzfql> implements zzfzv {
    private zzfql() {
        super(zzfqm.zzg);
    }

    public final zzfql zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfqm) this.zza).zzb = 0;
        return this;
    }

    public final zzfql zzb(zzfqs zzfqsVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfqm.zzi((zzfqm) this.zza, zzfqsVar);
        return this;
    }

    public final zzfql zzc(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfqm) this.zza).zzf = zzfxjVar;
        return this;
    }

    /* synthetic */ zzfql(zzfqk zzfqkVar) {
        super(zzfqm.zzg);
    }
}
