package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdra extends zzbyq {
    final /* synthetic */ zzdrb zza;

    zzdra(zzdrb zzdrbVar) {
        this.zza = zzdrbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyr
    public final void zze() throws RemoteException {
        this.zza.zzc.zzm(this.zza.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyr
    public final void zzf() throws RemoteException {
        this.zza.zzc.zzo(this.zza.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyr
    public final void zzg(zzbyl zzbylVar) throws RemoteException {
        this.zza.zzc.zzp(this.zza.zza, zzbylVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbyr
    public final void zzh(int i) throws RemoteException {
        this.zza.zzc.zzn(this.zza.zza, i);
    }

    @Override // com.google.android.gms.internal.ads.zzbyr
    public final void zzi(zzazm zzazmVar) throws RemoteException {
        this.zza.zzc.zzn(this.zza.zza, zzazmVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyr
    public final void zzj() {
    }
}
