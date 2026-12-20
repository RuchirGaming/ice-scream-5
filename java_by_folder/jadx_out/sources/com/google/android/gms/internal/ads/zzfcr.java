package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfcr extends zzhq implements IInterface {
    zzfcr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzfcp zze(zzfcn zzfcnVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzfcnVar);
        Parcel parcelZzbo = zzbo(1, parcelZza);
        zzfcp zzfcpVar = (zzfcp) zzhs.zzc(parcelZzbo, zzfcp.CREATOR);
        parcelZzbo.recycle();
        return zzfcpVar;
    }

    public final void zzf(zzfck zzfckVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzfckVar);
        zzbp(2, parcelZza);
    }

    public final zzfcy zzg(zzfcw zzfcwVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzfcwVar);
        Parcel parcelZzbo = zzbo(3, parcelZza);
        zzfcy zzfcyVar = (zzfcy) zzhs.zzc(parcelZzbo, zzfcy.CREATOR);
        parcelZzbo.recycle();
        return zzfcyVar;
    }
}
