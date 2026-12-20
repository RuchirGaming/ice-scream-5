package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeyp extends zzhq implements zzeyr {
    zzeyp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.omid.IOmid");
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final boolean zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        Parcel parcelZzbo = zzbo(2, parcelZza);
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final void zzf(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final void zzg(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        zzbp(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final String zzh() throws RemoteException {
        Parcel parcelZzbo = zzbo(6, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final void zzi(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final void zzj(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        zzbp(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final IObjectWrapper zzk(String str, IObjectWrapper iObjectWrapper, String str2, String str3, String str4, String str5) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeString("");
        parcelZza.writeString("javascript");
        parcelZza.writeString(str4);
        parcelZza.writeString(str5);
        Parcel parcelZzbo = zzbo(9, parcelZza);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final IObjectWrapper zzl(String str, IObjectWrapper iObjectWrapper, String str2, String str3, String str4, String str5, String str6, String str7, String str8) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeString("");
        parcelZza.writeString("javascript");
        parcelZza.writeString(str4);
        parcelZza.writeString(str5);
        parcelZza.writeString(str6);
        parcelZza.writeString(str7);
        parcelZza.writeString(str8);
        Parcel parcelZzbo = zzbo(10, parcelZza);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzeyr
    public final IObjectWrapper zzm(String str, IObjectWrapper iObjectWrapper, String str2, String str3, String str4, String str5, String str6, String str7, String str8) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeString("");
        parcelZza.writeString("javascript");
        parcelZza.writeString(str4);
        parcelZza.writeString("Google");
        parcelZza.writeString(str6);
        parcelZza.writeString(str7);
        parcelZza.writeString(str8);
        Parcel parcelZzbo = zzbo(11, parcelZza);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }
}
