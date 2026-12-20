package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfsz extends zzfyi<zzftc, zzfsz> implements zzfzv {
    private zzfsz() {
        super(zzftc.zzg);
    }

    public final zzfsz zza(String str) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftc) this.zza).zzb = str;
        return this;
    }

    public final zzfsz zzb(zzfxj zzfxjVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftc) this.zza).zze = zzfxjVar;
        return this;
    }

    public final zzfsz zzc(zzftb zzftbVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        ((zzftc) this.zza).zzf = zzftbVar.zza();
        return this;
    }

    /* synthetic */ zzfsz(zzfsy zzfsyVar) {
        super(zzftc.zzg);
    }
}
