package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbrc extends zzhq implements zzbre {
    zzbrc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbre
    public final zzbrh zzb(String str) throws RemoteException {
        zzbrh zzbrfVar;
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzbo = zzbo(1, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbrfVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            zzbrfVar = iInterfaceQueryLocalInterface instanceof zzbrh ? (zzbrh) iInterfaceQueryLocalInterface : new zzbrf(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbrfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbre
    public final boolean zzc(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzbo = zzbo(2, parcelZza);
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbre
    public final boolean zzd(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzbo = zzbo(4, parcelZza);
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbre
    public final zzbtl zzf(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzbo = zzbo(3, parcelZza);
        zzbtl zzbtlVarZzb = zzbtk.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbtlVarZzb;
    }
}
