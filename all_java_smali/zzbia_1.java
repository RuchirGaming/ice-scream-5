package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbia extends zzhq implements zzbic {
    zzbia(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // com.google.android.gms.internal.ads.zzbic
    public final String zzb() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbic
    public final List<zzbik> zzc() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        ArrayList arrayListZzg = zzhs.zzg(parcelZzbo);
        parcelZzbo.recycle();
        return arrayListZzg;
    }
}
