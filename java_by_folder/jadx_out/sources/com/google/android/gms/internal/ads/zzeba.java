package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeba extends zzbte {
    final /* synthetic */ zzebb zza;
    private final zzdyd<zzbtl, zzdzw> zzb;

    /* synthetic */ zzeba(zzebb zzebbVar, zzdyd zzdydVar, zzeaz zzeazVar) {
        this.zza = zzebbVar;
        this.zzb = zzdydVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbtf
    public final void zze(zzbrt zzbrtVar) throws RemoteException {
        this.zza.zzc = zzbrtVar;
        ((zzdzw) this.zzb.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbtf
    public final void zzf(String str) throws RemoteException {
        ((zzdzw) this.zzb.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbtf
    public final void zzg(zzazm zzazmVar) throws RemoteException {
        ((zzdzw) this.zzb.zzc).zzx(zzazmVar);
    }
}
