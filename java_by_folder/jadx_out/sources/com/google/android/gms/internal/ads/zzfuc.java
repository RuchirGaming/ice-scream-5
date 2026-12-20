package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfuc extends zzfyi<zzfud, zzfuc> implements zzfzv {
    private zzfuc() {
        super(zzfud.zzf);
    }

    public final zzfuc zza(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzfud) this.zza).zzb = 0;
        return this;
    }

    public final zzfuc zzb(zzfug zzfugVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfud.zzh((zzfud) this.zza, zzfugVar);
        return this;
    }

    /* synthetic */ zzfuc(zzfub zzfubVar) {
        super(zzfud.zzf);
    }
}
