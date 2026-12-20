package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdwq implements zzcxt, zzcwk {
    private static final Object zza = new Object();
    private static int zzb = 0;
    private final com.google.android.gms.ads.internal.util.zzg zzc;
    private final zzdwz zzd;

    public zzdwq(zzdwz zzdwzVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zzd = zzdwzVar;
        this.zzc = zzgVar;
    }

    private final void zzb(boolean z) {
        int i;
        int iIntValue;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzer)).booleanValue() && !this.zzc.zzB()) {
            synchronized (zza) {
                i = zzb;
                iIntValue = ((Integer) zzbba.zzc().zzb(zzbfq.zzes)).intValue();
            }
            if (i >= iIntValue) {
                return;
            }
            this.zzd.zza(z);
            synchronized (zza) {
                zzb++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwk
    public final void zzbM(zzazm zzazmVar) {
        zzb(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcxt
    public final void zzbN() {
        zzb(true);
    }
}
