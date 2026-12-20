package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzaua extends zzhr implements zzaub {
    public zzaua() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzauf zzaufVar = null;
        zzaui zzaugVar = null;
        switch (i) {
            case 2:
                zzbbu zzbbuVarZze = zze();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbbuVarZze);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                    zzaufVar = iInterfaceQueryLocalInterface instanceof zzauf ? (zzauf) iInterfaceQueryLocalInterface : new zzauf(strongBinder);
                }
                zzj(zzaufVar);
                parcel2.writeNoException();
                return true;
            case 4:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    zzaugVar = iInterfaceQueryLocalInterface2 instanceof zzaui ? (zzaui) iInterfaceQueryLocalInterface2 : new zzaug(strongBinder2);
                }
                zzf(iObjectWrapperAsInterface, zzaugVar);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbdg zzbdgVarZzg = zzg();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbdgVarZzg);
                return true;
            case 6:
                zzh(zzhs.zza(parcel));
                parcel2.writeNoException();
                return true;
            case 7:
                zzi(zzbdc.zzb(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
