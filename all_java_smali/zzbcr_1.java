package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbcr extends zzhq implements zzbct {
    zzbcr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }

    @Override // com.google.android.gms.internal.ads.zzbct
    public final String zze() throws RemoteException {
        Parcel parcelZzbo = zzbo(1, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbct
    public final String zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }
}
