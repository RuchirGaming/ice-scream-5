package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcgw extends zzcgs {
    public zzcgw(zzceu zzceuVar) {
        super(zzceuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final boolean zza(String str) {
        String strZzd = zzccg.zzd(str);
        zzceu zzceuVar = this.zzc.get();
        if (zzceuVar != null && strZzd != null) {
            zzceuVar.zzu(strZzd, this);
        }
        com.google.android.gms.ads.internal.util.zze.zzi("VideoStreamNoopCache is doing nothing.");
        zzn(str, strZzd, "noop", "Noop cache is a noop.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzg() {
    }
}
