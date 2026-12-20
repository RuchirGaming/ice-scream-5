package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgcu extends zzfyi<zzgcv, zzgcu> implements zzfzv {
    private zzgcu() {
        super(zzgcv.zzh);
    }

    public final zzgcu zza(String str) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzgcv.zzd((zzgcv) this.zza, str);
        return this;
    }

    public final zzgcu zzb(long j) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzgcv.zze((zzgcv) this.zza, j);
        return this;
    }

    public final zzgcu zzc(boolean z) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzgcv.zzf((zzgcv) this.zza, z);
        return this;
    }

    /* synthetic */ zzgcu(zzgbq zzgbqVar) {
        super(zzgcv.zzh);
    }
}
