package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbij extends zzhr implements zzbik {
    public zzbij() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    public static zzbik zzg(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof zzbik ? (zzbik) iInterfaceQueryLocalInterface : new zzbii(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            IObjectWrapper iObjectWrapperZzb = zzb();
            parcel2.writeNoException();
            zzhs.zzf(parcel2, iObjectWrapperZzb);
        } else if (i == 2) {
            Uri uriZzc = zzc();
            parcel2.writeNoException();
            zzhs.zze(parcel2, uriZzc);
        } else if (i == 3) {
            double dZzd = zzd();
            parcel2.writeNoException();
            parcel2.writeDouble(dZzd);
        } else if (i == 4) {
            int iZze = zze();
            parcel2.writeNoException();
            parcel2.writeInt(iZze);
        } else {
            if (i != 5) {
                return false;
            }
            int iZzf = zzf();
            parcel2.writeNoException();
            parcel2.writeInt(iZzf);
        }
        return true;
    }
}
