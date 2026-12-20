package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdqz extends zzbyu {
    final /* synthetic */ zzdrb zza;

    zzdqz(zzdrb zzdrbVar) {
        this.zza = zzdrbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zze() throws RemoteException {
        this.zza.zzc.zzk(this.zza.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzf(int i) throws RemoteException {
        this.zza.zzc.zzl(this.zza.zza, i);
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzg(zzazm zzazmVar) throws RemoteException {
        this.zza.zzc.zzl(this.zza.zza, zzazmVar.zza);
    }
}
