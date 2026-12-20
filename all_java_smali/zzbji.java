package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbji extends zzhq implements zzbjk {
    zzbji(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbjk
    public final void zze(zzbja zzbjaVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbjaVar);
        parcelZza.writeString(str);
        zzbp(1, parcelZza);
    }
}
