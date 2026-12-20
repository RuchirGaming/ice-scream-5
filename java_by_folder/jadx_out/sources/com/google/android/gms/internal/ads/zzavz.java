package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzavz extends zzfyi<zzawa, zzavz> implements zzfzv {
    private zzavz() {
        super(zzawa.zzg);
    }

    public final zzavz zza(boolean z) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzawa.zzd((zzawa) this.zza, z);
        return this;
    }

    public final zzavz zzb(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzawa.zze((zzawa) this.zza, i);
        return this;
    }

    /* synthetic */ zzavz(zzavn zzavnVar) {
        super(zzawa.zzg);
    }
}
