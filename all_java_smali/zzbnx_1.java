package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbnx extends zzhr implements zzbny {
    public zzbnx() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbob zzbnzVar;
        if (i == 3) {
            zzbdj zzbdjVarZzb = zzb();
            parcel2.writeNoException();
            zzhs.zzf(parcel2, zzbdjVarZzb);
            return true;
        }
        if (i == 4) {
            zzc();
            parcel2.writeNoException();
            return true;
        }
        if (i == 5) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbnzVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                zzbnzVar = iInterfaceQueryLocalInterface instanceof zzbob ? (zzbob) iInterfaceQueryLocalInterface : new zzbnz(strongBinder);
            }
            zzd(iObjectWrapperAsInterface, zzbnzVar);
            parcel2.writeNoException();
            return true;
        }
        if (i == 6) {
            zze(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
        if (i != 7) {
            return false;
        }
        zzbih zzbihVarZzf = zzf();
        parcel2.writeNoException();
        zzhs.zzf(parcel2, zzbihVarZzf);
        return true;
    }
}
