package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbrd extends zzhr implements zzbre {
    public zzbrd() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbre zzg(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof zzbre ? (zzbre) iInterfaceQueryLocalInterface : new zzbrc(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zzbrh zzbrhVarZzb = zzb(parcel.readString());
            parcel2.writeNoException();
            zzhs.zzf(parcel2, zzbrhVarZzb);
        } else if (i == 2) {
            boolean zZzc = zzc(parcel.readString());
            parcel2.writeNoException();
            zzhs.zzb(parcel2, zZzc);
        } else if (i == 3) {
            zzbtl zzbtlVarZzf = zzf(parcel.readString());
            parcel2.writeNoException();
            zzhs.zzf(parcel2, zzbtlVarZzf);
        } else {
            if (i != 4) {
                return false;
            }
            boolean zZzd = zzd(parcel.readString());
            parcel2.writeNoException();
            zzhs.zzb(parcel2, zZzd);
        }
        return true;
    }
}
