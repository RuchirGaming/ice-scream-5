package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbww extends zzhr implements zzbwx {
    public zzbww() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbxb zzbwzVar = null;
        if (i == 1) {
            parcel2.writeNoException();
            zzhs.zze(parcel2, null);
        } else if (i == 2) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                if (iInterfaceQueryLocalInterface instanceof zzbwy) {
                } else {
                    new zzbwy(strongBinder);
                }
            }
            parcel2.writeNoException();
        } else if (i == 4) {
            zzbxf zzbxfVar = (zzbxf) zzhs.zzc(parcel, zzbxf.CREATOR);
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                zzbwzVar = iInterfaceQueryLocalInterface2 instanceof zzbxb ? (zzbxb) iInterfaceQueryLocalInterface2 : new zzbwz(strongBinder2);
            }
            zze(zzbxfVar, zzbwzVar);
            parcel2.writeNoException();
        } else if (i == 5) {
            zzbxf zzbxfVar2 = (zzbxf) zzhs.zzc(parcel, zzbxf.CREATOR);
            IBinder strongBinder3 = parcel.readStrongBinder();
            if (strongBinder3 != null) {
                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                zzbwzVar = iInterfaceQueryLocalInterface3 instanceof zzbxb ? (zzbxb) iInterfaceQueryLocalInterface3 : new zzbwz(strongBinder3);
            }
            zzf(zzbxfVar2, zzbwzVar);
            parcel2.writeNoException();
        } else if (i == 6) {
            zzbxf zzbxfVar3 = (zzbxf) zzhs.zzc(parcel, zzbxf.CREATOR);
            IBinder strongBinder4 = parcel.readStrongBinder();
            if (strongBinder4 != null) {
                IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                zzbwzVar = iInterfaceQueryLocalInterface4 instanceof zzbxb ? (zzbxb) iInterfaceQueryLocalInterface4 : new zzbwz(strongBinder4);
            }
            zzg(zzbxfVar3, zzbwzVar);
            parcel2.writeNoException();
        } else {
            if (i != 7) {
                return false;
            }
            String string = parcel.readString();
            IBinder strongBinder5 = parcel.readStrongBinder();
            if (strongBinder5 != null) {
                IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                zzbwzVar = iInterfaceQueryLocalInterface5 instanceof zzbxb ? (zzbxb) iInterfaceQueryLocalInterface5 : new zzbwz(strongBinder5);
            }
            zzh(string, zzbwzVar);
            parcel2.writeNoException();
        }
        return true;
    }
}
