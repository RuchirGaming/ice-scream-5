package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbmo extends zzhq implements zzbmq {
    zzbmo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbmq
    public final zzbmn zze(IObjectWrapper iObjectWrapper, zzbre zzbreVar, int i, zzbmk zzbmkVar) throws RemoteException {
        zzbmn zzbmlVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzhs.zzf(parcelZza, zzbmkVar);
        Parcel parcelZzbo = zzbo(1, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbmlVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
            zzbmlVar = iInterfaceQueryLocalInterface instanceof zzbmn ? (zzbmn) iInterfaceQueryLocalInterface : new zzbml(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbmlVar;
    }
}
