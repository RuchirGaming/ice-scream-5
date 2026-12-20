package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfsd extends zzfyi<zzfse, zzfsd> implements zzfzv {
    private zzfsd() {
        super(zzfse.zzg);
    }

    public final zzfsd zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfse) this.zza).zzb = 0;
        return this;
    }

    public final zzfsd zzb(zzfsh zzfshVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfse.zzi((zzfse) this.zza, zzfshVar);
        return this;
    }

    public final zzfsd zzc(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfse) this.zza).zzf = zzfxjVar;
        return this;
    }

    /* synthetic */ zzfsd(zzfsc zzfscVar) {
        super(zzfse.zzg);
    }
}
