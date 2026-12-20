package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeal extends zzbtb {
    private final zzdyd<zzbtl, zzdzw> zza;

    /* synthetic */ zzeal(zzeam zzeamVar, zzdyd zzdydVar, zzeak zzeakVar) {
        this.zza = zzdydVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbtc
    public final void zze() throws RemoteException {
        ((zzdzw) this.zza.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbtc
    public final void zzf(String str) throws RemoteException {
        ((zzdzw) this.zza.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbtc
    public final void zzg(zzazm zzazmVar) throws RemoteException {
        ((zzdzw) this.zza.zzc).zzx(zzazmVar);
    }
}
