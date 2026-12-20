package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbdh extends zzhq implements zzbdj {
    zzbdh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final void zze() throws RemoteException {
        zzbp(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final void zzf() throws RemoteException {
        zzbp(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final void zzg(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzb(parcelZza, z);
        zzbp(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final boolean zzh() throws RemoteException {
        Parcel parcelZzbo = zzbo(4, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final int zzi() throws RemoteException {
        Parcel parcelZzbo = zzbo(5, zza());
        int i = parcelZzbo.readInt();
        parcelZzbo.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final float zzj() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final float zzk() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final void zzl(zzbdm zzbdmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbdmVar);
        zzbp(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final float zzm() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final boolean zzn() throws RemoteException {
        Parcel parcelZzbo = zzbo(10, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final zzbdm zzo() throws RemoteException {
        zzbdm zzbdkVar;
        Parcel parcelZzbo = zzbo(11, zza());
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbdkVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            zzbdkVar = iInterfaceQueryLocalInterface instanceof zzbdm ? (zzbdm) iInterfaceQueryLocalInterface : new zzbdk(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbdkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final boolean zzp() throws RemoteException {
        Parcel parcelZzbo = zzbo(12, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbdj
    public final void zzq() throws RemoteException {
        zzbp(13, zza());
    }
}
