package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbde extends zzhq implements zzbdg {
    zzbde(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    @Override // com.google.android.gms.internal.ads.zzbdg
    public final String zze() throws RemoteException {
        Parcel parcelZzbo = zzbo(1, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbdg
    public final String zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbdg
    public final List<zzbab> zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzbo.createTypedArrayList(zzbab.CREATOR);
        parcelZzbo.recycle();
        return arrayListCreateTypedArrayList;
    }
}
