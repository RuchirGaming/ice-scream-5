package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdqw extends zzbbg {
    final /* synthetic */ zzdqq zza;
    final /* synthetic */ zzdqx zzb;

    zzdqw(zzdqx zzdqxVar, zzdqq zzdqqVar) {
        this.zzb = zzdqxVar;
        this.zza = zzdqqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzb() throws RemoteException {
        this.zza.zzi(this.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzc(int i) throws RemoteException {
        this.zza.zzf(this.zzb.zza, i);
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzd(zzazm zzazmVar) throws RemoteException {
        this.zza.zzf(this.zzb.zza, zzazmVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzf() throws RemoteException {
        this.zza.zze(this.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzg() throws RemoteException {
        this.zza.zzg(this.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzh() throws RemoteException {
        this.zza.zzh(this.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbbh
    public final void zzi() {
    }
}
