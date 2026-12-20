package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfbz extends zzfyi<zzfca, zzfbz> implements zzfzv {
    private zzfbz() {
        super(zzfca.zzj);
    }

    public final zzfbz zza(zzfby zzfbyVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfca.zzd((zzfca) this.zza, zzfbyVar);
        return this;
    }

    public final zzfbz zzb(String str) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfca.zze((zzfca) this.zza, str);
        return this;
    }

    /* synthetic */ zzfbz(zzfbv zzfbvVar) {
        super(zzfca.zzj);
    }
}
