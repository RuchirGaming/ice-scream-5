package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbvd extends zzhq implements zzbvf {
    zzbvd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbvf
    public final zzbvc zze(IObjectWrapper iObjectWrapper, zzbre zzbreVar, int i) throws RemoteException {
        zzbvc zzbvaVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(1, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbvaVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            zzbvaVar = iInterfaceQueryLocalInterface instanceof zzbvc ? (zzbvc) iInterfaceQueryLocalInterface : new zzbva(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbvaVar;
    }
}
