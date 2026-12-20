package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbii extends zzhq implements zzbik {
    zzbii(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbik
    public final IObjectWrapper zzb() throws RemoteException {
        Parcel parcelZzbo = zzbo(1, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbik
    public final Uri zzc() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        Uri uri = (Uri) zzhs.zzc(parcelZzbo, Uri.CREATOR);
        parcelZzbo.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbik
    public final double zzd() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        double d = parcelZzbo.readDouble();
        parcelZzbo.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbik
    public final int zze() throws RemoteException {
        Parcel parcelZzbo = zzbo(4, zza());
        int i = parcelZzbo.readInt();
        parcelZzbo.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbik
    public final int zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(5, zza());
        int i = parcelZzbo.readInt();
        parcelZzbo.recycle();
        return i;
    }
}
