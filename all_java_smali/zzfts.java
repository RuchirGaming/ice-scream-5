package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfts extends zzfyi<zzftt, zzfts> implements zzfzv {
    private zzfts() {
        super(zzftt.zzh);
    }

    public final zzfts zza(String str) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzftt.zzd((zzftt) this.zza, str);
        return this;
    }

    public final zzfts zzb(zzfte zzfteVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftt) this.zza).zze = zzfteVar.zza();
        return this;
    }

    public final zzfts zzc(int i) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftt) this.zza).zzf = i;
        return this;
    }

    public final zzfts zzd(zzfui zzfuiVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftt) this.zza).zzg = zzfuiVar.zza();
        return this;
    }

    /* synthetic */ zzfts(zzftq zzftqVar) {
        super(zzftt.zzh);
    }
}
