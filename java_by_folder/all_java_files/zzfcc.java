package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfcc extends zzfyi<zzfcg, zzfcc> implements zzfzv {
    private zzfcc() {
        super(zzfcg.zzi);
    }

    public final zzfcc zza(zzfcf zzfcfVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfcg.zzd((zzfcg) this.zza, zzfcfVar);
        return this;
    }

    public final zzfcc zzb(String str) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfcg.zze((zzfcg) this.zza, str);
        return this;
    }

    public final zzfcc zzc(zzfbz zzfbzVar) {
        if (this.zzb) {
            zzae();
            this.zzb = false;
        }
        zzfcg.zzf((zzfcg) this.zza, zzfbzVar.zzah());
        return this;
    }

    /* synthetic */ zzfcc(zzfcb zzfcbVar) {
        super(zzfcg.zzi);
    }
}
