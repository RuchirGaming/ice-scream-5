package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbbl extends zzhq implements zzbbn {
    zzbbl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzbbn
    public final void zze(zzazs zzazsVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzazsVar);
        zzbp(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbbn
    public final String zzf() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbbn
    public final boolean zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbbn
    public final String zzh() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbbn
    public final void zzi(zzazs zzazsVar, int i) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzazsVar);
        parcelZza.writeInt(i);
        zzbp(5, parcelZza);
    }
}
