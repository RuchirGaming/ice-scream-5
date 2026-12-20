package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbyw extends zzhq implements IInterface {
    zzbyw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
    }

    public final void zze(zzbyl zzbylVar, String str, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbylVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzbp(2, parcelZza);
    }
}
