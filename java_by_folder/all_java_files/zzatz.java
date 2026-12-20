package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzatz extends zzhq implements zzaub {
    zzatz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzaub
    public final zzbbu zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzaub
    public final void zzf(IObjectWrapper iObjectWrapper, zzaui zzauiVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzauiVar);
        zzbp(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzaub
    public final zzbdg zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(5, zza());
        zzbdg zzbdgVarZzb = zzbdf.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdgVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaub
    public final void zzh(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzb(parcelZza, z);
        zzbp(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzaub
    public final void zzi(zzbdd zzbddVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbddVar);
        zzbp(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzaub
    public final void zzj(zzauf zzaufVar) throws RemoteException {
        throw null;
    }
}
