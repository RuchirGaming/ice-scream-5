package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgch extends zzfyi<zzgcl, zzgch> implements zzfzv {
    private zzgch() {
        super(zzgcl.zzh);
    }

    public final zzgch zza(zzgck zzgckVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzgcl.zzd((zzgcl) this.zza, zzgckVar);
        return this;
    }

    public final zzgch zzb(String str) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzgcl.zze((zzgcl) this.zza, "image/png");
        return this;
    }

    public final zzgch zzc(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzgcl.zzf((zzgcl) this.zza, zzfxjVar);
        return this;
    }

    /* synthetic */ zzgch(zzgbq zzgbqVar) {
        super(zzgcl.zzh);
    }
}
