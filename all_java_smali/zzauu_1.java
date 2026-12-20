package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzauu extends zzhq implements IInterface {
    zzauu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final zzaup zze(zzaus zzausVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzausVar);
        Parcel parcelZzbo = zzbo(1, parcelZza);
        zzaup zzaupVar = (zzaup) zzhs.zzc(parcelZzbo, zzaup.CREATOR);
        parcelZzbo.recycle();
        return zzaupVar;
    }

    public final zzaup zzf(zzaus zzausVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzausVar);
        Parcel parcelZzbo = zzbo(2, parcelZza);
        zzaup zzaupVar = (zzaup) zzhs.zzc(parcelZzbo, zzaup.CREATOR);
        parcelZzbo.recycle();
        return zzaupVar;
    }

    public final long zzg(zzaus zzausVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzausVar);
        Parcel parcelZzbo = zzbo(3, parcelZza);
        long j = parcelZzbo.readLong();
        parcelZzbo.recycle();
        return j;
    }
}
