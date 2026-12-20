package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzazg extends zzfyi<zzazh, zzazg> implements zzfzv {
    private zzazg() {
        super(zzazh.zzg);
    }

    public final boolean zza() {
        return ((zzazh) this.zza).zza();
    }

    public final zzazg zzb(boolean z) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzazh.zze((zzazh) this.zza, z);
        return this;
    }

    public final zzazg zzc(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzazh.zzf((zzazh) this.zza, i);
        return this;
    }

    /* synthetic */ zzazg(zzavn zzavnVar) {
        super(zzazh.zzg);
    }
}
